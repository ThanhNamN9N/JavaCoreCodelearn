package whilevadowhile;

public class continuetrongjava {
    //continue: "Bỏ qua lượt này, quay xe chạy tiếp lượt sau."
    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            if(i%2==0){
                continue;
            }
            System.out.print(i + " ");
        }
    }
}
