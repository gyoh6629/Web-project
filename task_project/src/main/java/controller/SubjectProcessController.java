package controller;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import subject.service.SubjectService;
import subject.service.SubjectServiceImpl;
import subject.vo.SubjectVO;

public class SubjectProcessController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String memberId = (String) request.getSession().getAttribute("memberId");

		String[] subjectNos = request.getParameterValues("subjectNo");
		String[] subjectNames = request.getParameterValues("subjectName");

		SubjectService subjectService = new SubjectServiceImpl();

		// 기존 과목 번호별 원래 이름(수정 여부 비교용) 및 전체 사용 중인 과목명(중복 체크용)
		List<SubjectVO> originList = subjectService.findAll(memberId);
		Map<Integer, String> originMap = new HashMap<>();
		Set<String> usedNames = new HashSet<>();
		for (SubjectVO origin : originList) {
			originMap.put(origin.getSubjectNo(), origin.getSubjectName());
			usedNames.add(origin.getSubjectName());
		}

		for (int i = 0; i < subjectNames.length; i++) {
			String noStr = subjectNos[i];
			String name = (subjectNames[i] != null) ? subjectNames[i].trim() : "";

			boolean hasNo = (noStr != null && !noStr.isEmpty());
			boolean hasName = !name.isEmpty();

			if (!hasNo && hasName) {
				// 1. 신규 등록 전 중복 이름 체크
				if (usedNames.contains(name)) {
					request.setAttribute("msg", "이미 등록된 과목명입니다: " + name);
					request.setAttribute("url", "/task/subject.do");
					return "/common/alert.jsp";
				}

				SubjectVO vo = new SubjectVO();
				vo.setMemberId(memberId);
				vo.setSubjectName(name);
				subjectService.add(vo);
				usedNames.add(name);

			} else if (hasNo && hasName) {
				// 2. 이름 수정 전 변경 여부 및 중복 이름 체크
				int subjectNo = Integer.parseInt(noStr);
				String originName = originMap.get(subjectNo);

				if (!name.equals(originName)) {
					if (usedNames.contains(name)) {
						request.setAttribute("msg", "이미 등록된 과목명입니다: " + name);
						request.setAttribute("url", "/task/subject.do");
						return "/common/alert.jsp";
					}

					SubjectVO vo = new SubjectVO();
					vo.setSubjectNo(subjectNo);
					vo.setSubjectName(name);
					if (!subjectService.update(vo)) {
						request.setAttribute("msg", "수정하려는 과목의 과제가 있는지 확인해주세요.");
						request.setAttribute("url", "/task/subject.do");
						return "/common/alert.jsp";
					}
					usedNames.remove(originName);
					usedNames.add(name);
				}

			} else if (hasNo && !hasName) {
				// 3. 삭제 시도
				int subjectNo = Integer.parseInt(noStr);
				if (!subjectService.delete(subjectNo)) {
					request.setAttribute("msg", "지우려는 과목의 과제가 있는지 확인해주세요.");
					request.setAttribute("url", "/task/subject.do");
					return "/common/alert.jsp";
				}
				usedNames.remove(originMap.get(subjectNo));
			}
		}

		return "redirect:/task/main.do";
	}
}