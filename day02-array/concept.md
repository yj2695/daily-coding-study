# Day 2: 2차원 배열과 구현

## 행과 열

- row = 행 = 가로줄, column = 열 = 세로줄 (column은 "기둥")
- 항상 `grid[행][열]` 순서로 쓴다.
- 행 번호는 아래로 갈수록, 열 번호는 오른쪽으로 갈수록 커진다.

```java
int[][] a = new int[n][m];   // n행 m열, 0으로 채워짐
a.length                     // 행 개수
a[0].length                  // 열 개수
```

## 전체 순회: O(행 × 열)

```java
for (int r = 0; r < grid.length; r++) {
    int sum = 0;                                   // 행이 바뀔 때마다 0으로
    for (int c = 0; c < grid[0].length; c++) {
        sum += grid[r][c];
    }
    // 행 하나를 다 더한 뒤에 할 일은 여기
}
```

## 상하좌우 이동

`dr`은 행 번호의 변화량, `dc`는 열 번호의 변화량이다.

- 위아래로 이동: 행 번호가 바뀐다 (`dr`이 ±1)
- 좌우로 이동: 열 번호가 바뀐다 (`dc`가 ±1)

```java
int[] dr = {-1, 1, 0, 0};   // 상, 하, 좌, 우
int[] dc = {0, 0, -1, 1};

for (int k = 0; k < 4; k++) {
    int nr = r + dr[k];
    int nc = c + dc[k];
    if (nr < 0 || nr >= grid.length || nc < 0 || nc >= grid[0].length) continue;
    // 여기서 grid[nr][nc] 사용
}
```

## 깃발(flag) 패턴

"모두 조건을 만족하는가"를 확인할 때 쓴다.

```java
boolean ok = true;
for (int x : arr) {
    if (x <= 0) {
        ok = false;
        break;
    }
}
```

## 최댓값의 시작값

- 배열의 값을 비교하면 `arr[0]`
- 합처럼 계산한 값을 비교하면 `Integer.MIN_VALUE`

## 시간복잡도 셀 때

`n`에 따라 늘어나는 반복문만 센다. `k < 4`처럼 항상 같은 횟수만 도는 반복문은 상수라서 무시한다.
