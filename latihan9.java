import java.util.Scanner;
public class latihan9 {

    public static double LuasPersegiPanjang(double panjang, double lebar) {
        return panjang * lebar;
    }

    public static double KelilingPersegiPanjang(double panjang, double lebar) {
        return 2 * (panjang + lebar);
    }

    public static double celciusToFahrenheit(double celcius) {
        return (celcius * 9.0 / 5.0) + 32;
    }

    public static double celciustoKelvin(double celcius) {
        return celcius + 273.15;
    }

    public static double celciusToReamur(double celcius) {
        return celcius * 4.0 / 5.0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("===== Persegi Panjang=====");
        System.out.print("Masukkan panjang: ");
        double panjang = input.nextDouble();
        System.out.print("Masukkan lebar: ");
        double lebar = input.nextDouble();

        System.out.printf("Luas Persegi Panjang: %.2f\n", LuasPersegiPanjang(panjang, lebar));
        System.out.printf("Keliling Persegi Panjang: %.2f\n", KelilingPersegiPanjang(panjang, lebar));
        
        System.out.println("===== Konversi Suhu =====");
        System.out.print("Masukkan suhu dalam Celcius: ");
        double celcius = input.nextDouble();

        System.out.printf("Fahrenheit: %.2f\n", celciusToFahrenheit(celcius));
        System.out.printf("Kelvin: %.2f\n", celciustoKelvin(celcius));
        System.out.printf("Reamur: %.2f\n", celciusToReamur(celcius));
        input.close();
    }
}

        
