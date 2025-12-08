package javainflearn;

public class Code10 {
    public static void main(String[] args) {
        // 1~100000 사이의 모든 소수들을 찾아서 출력
        // 각각의 정수 n에 대해서 이 for문을 돌면서 2보다 크거나 같은 약수가 있는지 검사한다. 하나라도 약수가 있다면 이미 소수가 아니므로 더이상 검사할 필요가 없다. 변수 isPrime이 어떤 역할을 하는지 잘 생각해보라.
        for(int n = 2; n <= 100000; n++) {
            boolean isPrime = true;
            for(int i = 2; i * i<= n && isPrime; i++) {
                if (n % i == 0) {
                    isPrime = false;
                }
            }
            if(isPrime) {
                System.out.println(n);
            }
        }
    }
}
