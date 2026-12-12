# 데이터베이스 설계서 (Database Specification & ERD)

## 문서 정보

| 항목 | 내용 |
| :--- | :--- |
| 프로젝트명 | 로그인 기반 개인용 과제 기록 웹 게시판 |
| 버전 | v1.0 |
| 작성일 | 2026-12-12 |
| 작성자 | gyoh |

---

## 1. 데이터베이스 환경 및 객체 요약

* **DBMS:** Oracle Database (`jdbc:oracle:thin:@localhost:1521:free`)
* **테이블 목록 (3개):** `P_MEMBER`, `P_SUBJECT`, `P_TASK`
* **시퀀스 목록 (2개):** `SEQ_P_SUBJECT_NO`, `SEQ_P_TASK_NO`

| 객체 구분 | 객체명 | 논리명 | 설명 |
| :--- | :--- | :--- | :--- |
| **Table** | `P_MEMBER` | 회원 | 사용자 아이디 및 패스워드 계정 정보 저장 |
| **Table** | `P_SUBJECT` | 수강 과목 | 회원별 등록된 개인 수강 과목 정보 저장 |
| **Table** | `P_TASK` | 과제 게시글 | 회원 및 과목에 종속된 과제 상세 정보 및 완료 상태 저장 |
| **Sequence** | `SEQ_P_SUBJECT_NO` | 과목 번호 시퀀스 | `P_SUBJECT.SUBJECT_NO` 자동 채번 (`START WITH 1`, `INCREMENT BY 1`, `NOCACHE`) |
| **Sequence** | `SEQ_P_TASK_NO` | 과제 번호 시퀀스 | `P_TASK.TASK_NO` 자동 채번 (`START WITH 1`, `INCREMENT BY 1`, `NOCACHE`) |

---

## 2. 개체-관계 다이어그램 (ERD)

```mermaid
erDiagram
    P_MEMBER ||--o{ P_SUBJECT : "등록한다 (1:N)"
    P_MEMBER ||--o{ P_TASK : "작성한다 (1:N)"
    P_SUBJECT ||--o{ P_TASK : "포함한다 (1:N)"

    P_MEMBER {
        VARCHAR2(50) ID PK "회원 아이디"
        VARCHAR2(100) PASSWORD "비밀번호"
    }

    P_SUBJECT {
        NUMBER SUBJECT_NO PK "과목 번호 (SEQ_P_SUBJECT_NO)"
        VARCHAR2(50) MEMBER_ID FK,UK "회원 아이디 (FK, 복합UK)"
        VARCHAR2(100) SUBJECT_NAME UK "과목명 (복합UK)"
    }

    P_TASK {
        NUMBER TASK_NO PK "과제 번호 (SEQ_P_TASK_NO)"
        VARCHAR2(50) MEMBER_ID FK "작성자 아이디 (FK)"
        NUMBER SUBJECT_NO FK "과목 번호 (FK)"
        VARCHAR2(200) TITLE "과제 제목"
        VARCHAR2(4000) CONTENT "과제 내용"
        VARCHAR2(100) DUE_DATE "마감 기한 (일반 텍스트)"
        CHAR(1) IS_COMPLETED "완료 여부 ('Y' / 'N', 기본 'N')"
        DATE REG_DATE "최초 등록일시 (기본 SYSDATE)"
    }