public class PasswordChecker {
    private int minLength;
    private int maxRepeats;

    public void setMinLength(int minLength) {
        if (minLength <= 0) {
            throw new IllegalArgumentException(
                "Длина пароля должна быть положительна. " +
                String.format("Передано: %d", minLength)
            );
        }
        this.minLength = minLength;
    }

    public void setMaxRepeats(int maxRepeats) {
        if (maxRepeats <= 0) {
            throw new IllegalArgumentException(
                    "Число повторений символа должно быть положительно. " +
                    String.format("Передано: %d", maxRepeats)
            );
        }
        this.maxRepeats = maxRepeats;
    }

    public boolean verify(String password) {
        if (this.minLength <= 0 || this.maxRepeats <= 0) {
            throw new IllegalStateException(
                "Недопустимые значения параметров." +
                String.format(
                    "Минимальная длина: %d\nМаксимальное число повторений: %d\n",
                    this.minLength, this.maxRepeats
                )
            );
        }

        char ch = password.charAt(0);
        int countRepeats = 1;

        for (int i = 1; i < password.length(); i++) {
            if (ch == password.charAt(i)) {
                countRepeats += 1;
                if (countRepeats > this.maxRepeats) {
                    return false;
                }
            } else {
                countRepeats = 1;
            }
            ch = password.charAt(i);
        }

        return password.length() >= this.minLength;
    }
}
