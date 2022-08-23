package com.jwi.imagescraping;


import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;

@Service
public class HtmlSourceService {

    public void getHtml(String Keyword) throws IOException {  // 일할 사람의 이름은 Keyword
        String uri = "https://www.google.com/search?q=" + Keyword + "&tbm=isch";
        // Url + Interface = uri
        Connection conn = Jsoup.connect(uri); // 해당 패키지로 접속하라고 지시

        Document document = conn.get(); // 도착해서 문서를 가져와라 /conn.get 문서가 없을 떄는 어떻게 할거니?
        // 흰색.get은 잠재적 위험을 예시

        Elements elementList = document.select("div.bRMDJf > img");
        // document에 있는 문서를 elementList에 넣을건데,(수정필요)

        int index = 1; // 타입 변수를 생성하여 1을 대입함
        for (Element elementItem : elementList) { // 반복을 하면서 if해야 하기 떄문에

            String itemUri = elementItem.attr("data-src"); // data-src = 이미지를 로드하고 특정 이미지를 받고 싶은 경우
            // data-src 데이터가 있으면~ 다운로드 하겠다.
            // elementItem에 있는 문서를 itemUri에 문자열 형식으로 준다
            if (itemUri.length() > 0) {
                // 만약 itemUri에 있는 글자수의 길이가 0보다 크면,,,  length = 문자열 길이
                downloadFile(itemUri, index);
                // itemUri에 있는 데이터와 index를 이용하여 파일을 다운로드 해라.
            }
            index++; // 한 구문이 끝날때마다 값이 true면 1씩 증감하면서 소진될 때까지 반복


            // 전부 소진될 때 까지 elementList에 있는 것을 하나씩 elementItem에 넣을 건데, Element와 매칭되는 것만
            // System.out.println(elementItem.attr("data-src"));
            // System.out.println(elementItem.html()); // html 소스코드를 가져와라
        }

    }

    public void downloadFile (String uri, int index) throws IOException {  //유효하지 않는 주소일 때 하던 일을 멈추고 던지겠다.
        String filePath = "C:/workspace/java/image-scraping/image-scraping/files/";
        // 파일 다운로드 경로 지정
        URL url = new URL(uri); // uri 파일에 있는 URL을 url에 대입
        String ext = "jpg"; // 확장자는 jpg이다

        BufferedImage image = ImageIO.read(url);
        // 버퍼된 이미지 파일 조각들(image)을 어떻게 할 것인지.
        // 파일이 안 열릴 때는 어떻게 할거야
        File file = new File( filePath + index + "." + ext);
        // filePath 경로에 index값 . jpg로
        // 버퍼에 저장된 이미지 파일 조각들 어느 디렉토리에 들어갈지 지정
        ImageIO.write(image, ext, file);
    }
}
