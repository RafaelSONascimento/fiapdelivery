package fiapdelivery;

public class Principal {

    public static void main(String[] args) {

        Veiculo caminhao = new Caminhao("ABC1234", 1000.0, 6);
        Veiculo moto = new Moto("XYZ5678", 50.0, true);

        Pacote pacote = new Pacote("BR999", 10.5);

        Rota rota1 = new Rota(pacote, caminhao);
        rota1.iniciarEntrega();

        Rota rota2 = new Rota(pacote, moto);
        rota2.iniciarEntrega();
    }
}

// ================== VEICULO (ABSTRATA) ==================
abstract class Veiculo {
    private String placa;
    private double capacidade;

    public Veiculo(String placa, double capacidade) {
        setPlaca(placa);
        setCapacidade(capacidade);
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        if (placa == null || placa.isEmpty()) {
            throw new IllegalArgumentException("Placa inválida");
        }
        this.placa = placa;
    }

    public double getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(double capacidade) {
        if (capacidade <= 0) {
            throw new IllegalArgumentException("Capacidade deve ser positiva");
        }
        this.capacidade = capacidade;
    }

    public abstract String getTipo();
}

// ================== CAMINHAO ==================
class Caminhao extends Veiculo {
    private int eixos;

    public Caminhao(String placa, double capacidade, int eixos) {
        super(placa, capacidade);
        this.eixos = eixos;
    }

    public int getEixos() {
        return eixos;
    }

    public void setEixos(int eixos) {
        this.eixos = eixos;
    }

    @Override
    public String getTipo() {
        return "Caminhão";
    }
}

// ================== MOTO ==================
class Moto extends Veiculo {
    private boolean possuiBau;

    public Moto(String placa, double capacidade, boolean possuiBau) {
        super(placa, capacidade);
        this.possuiBau = possuiBau;
    }

    public boolean isPossuiBau() {
        return possuiBau;
    }

    public void setPossuiBau(boolean possuiBau) {
        this.possuiBau = possuiBau;
    }

    @Override
    public String getTipo() {
        return "Moto";
    }
}

// ================== PACOTE ==================
class Pacote {
    private String codigo;
    private double peso;
    private String status;

    public Pacote(String codigo, double peso) {
        this.codigo = codigo;
        setPeso(peso);
        this.status = "Pendente";
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("Peso deve ser positivo");
        }
        this.peso = peso;
    }

    public String getStatus() {
        return status;
    }

    public void atualizarStatus(String novoStatus) {
        this.status = novoStatus;
    }
}

// ================== ROTA ==================
class Rota {
    private Pacote pacote;
    private Veiculo veiculo;

    public Rota(Pacote pacote, Veiculo veiculo) {
        this.pacote = pacote;
        this.veiculo = veiculo;
    }

    public void iniciarEntrega() {
        System.out.println(
            "Levando pacote " + pacote.getCodigo() +
            " no " + veiculo.getTipo() +
            " placa " + veiculo.getPlaca()
        );
    }
}