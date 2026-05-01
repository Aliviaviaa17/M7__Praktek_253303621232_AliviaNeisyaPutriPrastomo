public class StudentRegistration {

    public void register(String nama, int umur) throws InvalidNameException, InvalidAgeException {
        // Validasi Nama
        if (nama.isEmpty()) {
            // "Pemicu: User tidak mengisi string sama sekali"
            throw new InvalidNameException("Nama tidak boleh kosong!");
        }

        // Validasi Umur
        if (umur < 16 || umur > 60) {
            // "Pemicu: Umur berada di luar rentang 16-60 tahun"
            throw new InvalidAgeException("Umur tidak memenuhi syarat Universitas!");
        }

        System.out.println("Pendaftaran Mahasiswa [" + nama + "] Berhasil!");
    }
}