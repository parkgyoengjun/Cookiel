1. 쿠키(Cookie)
    - 쿠키 : 사용자가 웹사이트 접속시 사용자의 개인 장치에 다운로드되고 브라우저에 저장되는 작은 텍스트파일
    - 웹사이트는 이 쿠키를 이용해 사용자의 장치를 인식하고 일부 데이터를 저장하기도 함

2. 쿠키 이용 로그인
  2.1 개념
    - 쿠키를 사용하여 로그인 기능을 구현할수있음
    - 로그인 성공 시 서버가 쿠키에 사용자 정보를 넣어줌
    - 클라이언트 측에서는 다음 요청을 할때마다 이 쿠키를 서버에 같이 보내줌
    - 서버에서는 이 쿠키를 확인해 로그인 했는지와 유저정보, 권한등을 확인할 수 있음

  2.2 쿠키 생성 방법
    - new Cookie() 메서드를 통해 쿠키 생성
    - 쿠키 생성 시 Key, Value 값을 넣어줄 수 있음
        - Cookie cookie = new Cookie("userId", String.valueOf(user.getId()));
    - 방금 만든 쿠키의 유효 시간을 다음과 같이 정해줄 수 있음
        - cookie.setMaxAge(60*60); // 쿠키 유효시간 : 1시간
    - 유효 시간까지 정해준 쿠키를 HttpServletResponse 객체인 response 에 addCooke 를 통해 쿠키를 태워서 전송
        - response.addCookie(cookie)
  
  2.3 쿠키 확인 방법
    - 쿠키를 넣어줬으면 다음 요청부터는 넣어준 쿠키가 자동으로 넘어오게 됨
    - 아래와 같이 @CookeValue 어노테이션을 통해 쿠키값을 받아올 수 있음
        - @CookieValue(name= "userId", required = false)Long userId
  
  2.4 쿠키 파기 방법
    - 쿠키를 파기하는 방법은 생성한 쿠키와 똑같은 Key 값을 넣어주고 Value 값은 null을 넣어주고 다시 생성
        - Cookie cookie = new Cooke("userId", null);
    - 이 쿠키를 setMaxAge(0) 을 통해 유호시간을 0초로 설정해 줌
        - cookie.setMaxAge(0);
    - 이 쿠키를 이제 HttpServletResponse 객체인 response 에 addCookie 를 통해 다시 넣어주면 쿠키를 파기할 수 있음
        - response.addCookie(cookie);
  