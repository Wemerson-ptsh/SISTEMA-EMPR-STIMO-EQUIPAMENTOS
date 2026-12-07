public class EquipamentoEmprestado extends ItemEmprestado implements Renovavel {
    private String local;
    private boolean renovado;

    public EquipamentoEmprestado(int codigo, String nome, String status, String local) {
        super(codigo, nome, status);
        this.local = local;
        this.renovado = false;
    }

    public String getLocal() {
        return local;
    }

    public boolean isRenovado() {
        return renovado;
    }

    @Override
    public void renovarEmprestimo() {
        this.renovado = true;
        setStatus("Renovado");
    }

    @Override
    public String getTipo() {
        return "Equipamento de Informática";
    }

    @Override
    public String toString() {
        String textoRenovado = renovado ? "Sim" : "Não";
        return "[" + getTipo() + "] " + super.toString() + 
               " | Local: " + local + " | Renovado: " + textoRenovado;
    }
}
