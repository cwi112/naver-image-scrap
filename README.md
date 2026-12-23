# 이미지 스크래핑

검색어를 넣으면 이미지 검색 결과를 모아 파일로 저장하는 Java 연습 프로젝트입니다.

- 검색 결과 페이지에서 이미지 주소를 찾아 순서대로 내려받습니다.
- 저장소 이름과 달리 지금 코드는 Google 이미지 검색을 사용합니다.

## 사용 기술

Java 17, Spring Boot, jsoup

핵심 코드는 [HtmlSourceService.java](image-scraping/src/main/java/com/jwi/imagescraping/HtmlSourceService.java)입니다.
