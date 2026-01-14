class FizzBuzz {
    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {

            switch (i % 15) {
                case 0:
                    System.out.println("FizzBuzz");
                    break;
                default:
                    switch (i % 3) {
                        case 0:
                            System.out.println("Fizz");
                            break;
                        default:
                            switch (i % 5) {
                                case 0:
                                    System.out.println("Buzz");
                                    break;
                                default:
                                    System.out.println(i);
                            }
                    }
            }
        }
    }
}
