package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //დავალება 1
        int i = 1;
        while (i <= 10) {
            System.out.println("3 * " + i + " = " + i * 3);
            i++;
        }

        //დავალება 2
        String sentence = "Automation testing saves time and improves software quality";
        int length = sentence.length();
        if (length % 2 == 0) {
            System.out.println("ლუწი");

        } else {
            System.out.println("კენტი");
        }

        //დავალება 3

        int[] array = {1, 3, 23, 45, 3, 23, 1, 3};
        for (int i1 = 0; i1 < array.length; i1++) {
            if (i1 == 4) continue;

            System.out.println(array[i1]);

        }
        //დავალება 4

        String lastName = "odishelidze";
        char[] vowels = {'a', 'e', 'i', 'o', 'u'};
        int count = 0;
        for (int i2 = 0; i2 < lastName.length(); i2++) {
            for (int j = 0; j < vowels.length; j++) {
                if (lastName.charAt(i2) == vowels[j]) {
                    count++;
                    break;
                }
            }
        }
        System.out.println("ხმოვნების რაოდენობა = " + count);

        //დავალება 5

        String countryName = "georgia";
        int i3 = 0;
        int constantCount = 0;
        while (i3 < countryName.length()) {
            char letter = countryName.charAt(i3);
            if (letter != 'a' && letter != 'e' && letter != 'i' && letter != 'o'
                    && letter != 'u') {
                constantCount++;

            }
            i3 ++;


        }
        System.out.println("თანხმოვნების რაოდენობა =" +constantCount);


    }}


