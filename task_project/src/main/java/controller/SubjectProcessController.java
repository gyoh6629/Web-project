package controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class SubjectProcessController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String memberId = (String) request.getSession().getAttribute("memberId");

		String[] subjectNos = request.getParameterValues("subjectNo");
		String[] subjectNames = request.getParameterValues("subjectName");

		SubjectService subjectService = new SubjectServiceImpl();

		for (int i = 0; i < subjectNames.length; i++) {
			String noStr = subjectNos[i];
			String name = (subjectNames[i] != null) ? subjectNames[i].trim() : "";

			boolean hasNo = (noStr != null && !noStr.isEmpty());
			boolean hasName = !name.isEmpty();

			if (!hasNo && hasName) {
				// 1. 기존 번호 없음 + 이름 입력됨 -> 신규 등록 (INSERT)
				SubjectVO vo = new SubjectVO();
				vo.setMemberId(memberId);
				vo.setSubjectName(name);
				subjectService.insert(vo);

			} else if (hasNo && hasName) {
				// 2. 기존 번호 있음 + 이름 있음 -> 이름 수정 (UPDATE)
				SubjectVO vo = new SubjectVO();
				vo.setSubjectNo(Integer.parseInt(noStr));
				vo.setSubjectName(name);
				subjectService.update(vo);

			} else if (hasNo && !hasName) {
				// 3. 기존 번호 있음 + 이름 비움 -> 삭제 시도 (DELETE)
				int subjectNo = Integer.parseInt(noStr);
				boolean isDeleted = subjectService.delete(subjectNo);
				if (!isDeleted) {
					request.setAttribute("msg", "과제가 등록된 과목은 삭제할 수 없습니다.");
					request.setAttribute("url", "/task/subject.do");
					return "/common/alert.jsp";
				}
			}
		}

		return "redirect:/task/main.do";
	}

}
