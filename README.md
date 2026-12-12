# 로그인 기반 개인용 과제 기록 웹 게시판 (Web-project)

사용자가 개인 계정에 로그인해 수강 과목을 등록하고, 해야 할 과제와 기한을 체계적으로 기록·관리할 수 있는 개인용 웹 게시판입니다.

## 주요 기능
- **회원 관리:** 아이디 중복 확인을 포함한 회원가입, 로그인, 로그아웃 (※ 회원탈퇴는 Service/DAO 계층까지 구현, 화면 및 URI 매핑 제외)
- **과목 관리:** 개인 계정별 수강 과목 최대 12개 일괄 등록·수정·삭제, 클라이언트·서버 이중 중복 방지, 과제가 연결된 과목의 수정·삭제 차단
- **과제 게시판:** 과목 드롭다운 선택 및 제목·내용·마감일 입력을 통한 과제 등록, 등록일시 기준 최신순 목록 조회(과목·제목·기간·등록일·상태), 상세 조회 및 수정
- **상태 및 이력 관리:** 최초 등록 시점 자동 기록, 과제 완료 상태(`완료` / `미완료`) 변경 및 목록 표시

## 설계 문서
- [요구사항 명세서 (v1.0)](./docs/요구사항_명세서.md)
- [기능명세서 (v1.0)](./docs/기능명세서.md)

## 기술 스택
- **Backend & View:** Java, Jakarta Servlet & JSP (JSTL Core), 커스텀 MVC 프론트 컨트롤러 패턴 (`DispatcherServlet`, `HandlerMapping`)
- **Database:** Oracle Database (`P_MEMBER`, `P_SUBJECT`, `P_TASK`), JDBC
- **WAS / Server:** Apache Tomcat

## 실행 방법
1. **데이터베이스 구성:** Oracle DB에 `P_MEMBER`, `P_SUBJECT`, `P_TASK` 테이블 및 시퀀스(`SEQ_P_SUBJECT_NO`, `SEQ_P_TASK_NO`)를 생성합니다.
2. **DB 연결 설정:** `task_project/src/main/java/util/ConnectionFactory.java`에서 Oracle DB 접속 URL(`jdbc:oracle:thin:@localhost:1521:free`) 및 계정 정보를 환경에 맞게 설정합니다.
3. **서버 배포 및 실행:** Apache Tomcat 서버에 프로젝트를 배포한 뒤 서버를 구동하고 브라우저에서 접속합니다.