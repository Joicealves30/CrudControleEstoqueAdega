package adegaModel;

public class Wine {
    private int idVinho;
    private String nome;
    private String safra;
    private double precoGarrafa;
    private double estoqueGarrafas;

    public Wine() {}

    public Wine(int idVinho, String nome, String safra, double precoGarrafa, double estoqueGarrafas) {
        this.idVinho = idVinho;
        this.nome = nome;
        this.safra = safra;
        this.precoGarrafa = precoGarrafa;
        this.estoqueGarrafas = estoqueGarrafas;
    }

    public int getIdVinho() { return idVinho; }
    public void setIdVinho(int idVinho) { this.idVinho = idVinho; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getSafra() { return safra; }
    public void setSafra(String safra) { this.safra = safra; }
    public double getPrecoGarrafa() { return precoGarrafa; }
    public void setPrecoGarrafa(double precoGarrafa) { this.precoGarrafa = precoGarrafa; }
    public double getEstoqueGarrafas() { return estoqueGarrafas; }
    public void setEstoqueGarrafas(double estoqueGarrafas) { this.estoqueGarrafas = estoqueGarrafas; }

    @Override
    public String toString() {
        return "ID: " + idVinho + " | Nome: " + nome + " | Safra: " + safra + 
               " | Preço: R$" + precoGarrafa + " | Estoque: " + estoqueGarrafas;
    }
}