package whilevadowhile;

public class breaktrongjava {
    //do khi i = 11 thì câu lệnh break sẽ được thực thi
    //và tất cả code trong vòng lặp sẽ không được thực hiện tiếp.

    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            if(i==51){
                break;
            }
            System.out.print(i + " ");
        }
    }
}
