# Struts 1 + iBatis 프로젝트 세팅

Struts 1.3 + iBatis 2.3 + Oracle 기반 웹 프로젝트를 새로 시작할 때 쓰던 기본 세팅 모음입니다.

## 구성

| 폴더 | 내용 |
|---|---|
| `project-setup/` | 프로젝트 골격: `web.xml`, `struts-config.xml`, 공통 유틸(DB 연결, 파일 업로드, 페이징, 인코딩 필터), 공통 CSS·JS |
| `ibatis-config/` | iBatis 설정: `sqlMapConfig.xml`, `SqlMapConfig`, 공통 DAO(`CommonDAO`, `CommonDAOImpl`) |
| `board-example/` | 위 세팅으로 만든 게시판 예제: Struts Action, sqlMap, 목록 JSP |

## 필요한 라이브러리

라이선스 때문에 저장소에는 포함하지 않았습니다. `project-setup/WebContent/lib/`(또는 `WEB-INF/lib/`)에 넣어 사용합니다.

- Struts 1.3.10 (`struts-core`, `struts-taglib`, `struts-tiles`, `struts-extras`, `struts-el` 등)과 의존 라이브러리(commons-beanutils, chain, digester, fileupload, io, logging, validator, antlr, oro, bsf)
- iBatis 2.3.4 (`ibatis-2.3.4.726.jar`)
- JSTL (`jstl.jar`, `standard.jar`)
- Oracle JDBC (`ojdbc6.jar`)

## 사용법

DB 접속 정보(`CHANGE_ME`)를 본인 계정으로 바꿉니다.

- `project-setup/src/com/util/DBConn.java`
- `ibatis-config/com/util/sqlMap/sqlMapConfig.xml`
