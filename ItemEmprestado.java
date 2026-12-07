public abstract class ItemEmprestado {
    private int codigo;
    private String nome;
    private String status;

    public ItemEmprestado(int codigo, String nome, String status) {
        this.codigo = codigo;
        this.nome = nome;
        this.status = status;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        return "Código: " + codigo + " | Nome: " + nome + " | Status: " + status;
    }
}
