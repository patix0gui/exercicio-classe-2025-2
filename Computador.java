
public class Computador {

    private String nomeUsuario;
    private String marca;
    private String processador;
    private String memoriaRam;

    public Computador(String nomeUsuario, String marca, String processador, String memoriaRam) {
        this.nomeUsuario = nomeUsuario;
        this.marca = marca;
        this.processador = processador;
        this.memoriaRam = memoriaRam;
    }


        public String getNomeUsuario() {
            return nomeUsuario;
        }

        public void setNomeUsuario(String nomeUsuario) {
            this.nomeUsuario = nomeUsuario;
        }

        public String getMarca() {
            return marca;
        }

        public void setMarca(String marca) {
            this.marca = marca;
        }

        public String getProcessador() {
            return processador;
        }

        public void setProcessador(String processador) {
            this.processador = processador;
        }

        public String getMemoriaRam() {
            return memoriaRam;
        }

        public void setMemoriaRam(String memoriaRam) {
            this.memoriaRam = memoriaRam;
        }



    public void ligar() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Iniciando...");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Bem vindo de volta " + this.nomeUsuario);
        System.out.println(this.marca + "\n" + this.processador + "\n" + this.memoriaRam);
    }


}
