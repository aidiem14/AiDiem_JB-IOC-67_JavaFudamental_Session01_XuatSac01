package XuatSac01;
import java.util.Scanner;

public class TinhToanChiSoBMI {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        //Nhập cân nặng
        System.out.print("Cân nặng = ");
        int canNang = sc.nextInt();

        //Nhập chiều cao
        System.out.print("Chiều cao = ");
        float chieuCao = sc.nextFloat();

        //Tính BMI
        double BMI = (double) canNang / (chieuCao *chieuCao);

        //In ra kết quả
        System.out.printf("Chỉ số BMI = %.2f", BMI);

        sc.close();
    }
}
