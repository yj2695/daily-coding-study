# Day 3: 문자열과 StringBuilder

## 문자열 기본

```java
String s = "hello";

s.length()          // 5 (괄호 있음)
s.charAt(0)         // 'h'
s.substring(1, 3)   // "el", 1번부터 3번 전까지
s.equals("hello")   // true
s.indexOf('l')      // 2, 없으면 -1
```

- 문자열 내용은 `==`가 아니라 `equals`로 비교한다. `char`끼리는 `==`로 비교해도 된다.
- `"a"`는 `String`, `'a'`는 `char`이다.

## 글자와 번호 바꾸기

`'a'`는 숫자로 97이다. `'a'`를 빼면 0부터 시작하는 번호가 된다.

```java
'c' - 'a'            // 2, 글자 → 번호
(char) ('a' + 2)     // 'c', 번호 → 글자 (괄호 필수)
'7' - '0'            // 7, 숫자 문자 → 숫자
```

## 알파벳 개수 세기

```java
int[] count = new int[26];
for (int i = 0; i < s.length(); i++) {
    count[s.charAt(i) - 'a']++;
}
```

## StringBuilder

`String`은 바꿀 수 없어서 반복문에서 `+=`를 쓰면 매번 전체를 복사한다 → O(n²).
반복문 안에서 문자열을 만들 때는 `StringBuilder`를 쓴다 → O(n).

```java
StringBuilder sb = new StringBuilder();
sb.append(c);       // 뒤에 붙이기
sb.reverse();       // 뒤집기
sb.toString();      // String으로 바꾸기
```

## 조건 잇기

- `==`를 여러 개 이을 때는 `||` (이 중 하나이다)
- `!=`를 여러 개 이을 때는 `&&` (전부 아니다)
- 헷갈리면 `==`와 `||`로 찾아서 `continue`로 건너뛴다.

## 최댓값의 위치 찾기

```java
int max = 0;
int idx = 0;
for (int j = 0; j < count.length; j++) {
    if (count[j] > max) {   // >면 앞선 것, >=면 뒤의 것이 남는다
        max = count[j];
        idx = j;
    }
}
```
