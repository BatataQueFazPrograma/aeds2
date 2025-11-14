public class AVL {

    public static void main(String[] args) {
        Arvore arvore = new Arvore();

        arvore.insert(20);
        arvore.insert(10);
        arvore.insert(30);
        arvore.insert(5);
        arvore.insert(25);
        arvore.insert(40);
        arvore.insert(50);

        arvore.print();
    }
}

class Arvore {
    Arvore dir, esq;
    No folha;
    int nivel;
    int fb;

    public Arvore(int x) {
        No y = new No(x);
        this.folha = y;
        this.esq = this.dir = null;
        this.nivel = 1;
        this.fb = 0;
    }

    public Arvore(No folha) {
        this.folha = folha;
        this.esq = this.dir = null;
        this.nivel = 1;
        this.fb = 0;
    }

    public Arvore() {
        this.folha = null;
        this.dir = this.esq = null;
        this.nivel = 1;
        this.fb = 0;
    }

    public boolean isEmpty() {
        return this.folha == null;
    }

    public void insert(int x) {
        No nova = new No(x);

        if (isEmpty()) {
            this.folha = nova;
        } else {
            if (this.folha.elem > x) {
                Arvore novaArvore = new Arvore(x);
                if (this.esq == null) {
                    this.esq = novaArvore;
                    setNivel();
                } else {
                    this.esq.insert(x);
                    setNivel();
                }
            } else if (this.folha.elem < x) {
                Arvore novaArvore = new Arvore(x);
                if (this.dir == null) {
                    this.dir = novaArvore;
                    setNivel();
                } else {
                    this.dir.insert(x);
                    setNivel();
                }
            }


        }
    }

    public void print(){
        if(this.esq != null)
        this.esq.print();
        System.out.println(this.folha.elem + ":" + this.nivel + "(" + this.getFatorBalanceamento() + ")");
        if(this.dir != null)
        this.dir.print();
    }

    public void setNivel() {
        if(this.dir != null && this.esq == null){
            this.nivel = this.dir.nivel + 1;
        }else if(this.dir == null && this.esq != null){
            this.nivel = this.esq.nivel + 1;
        }else{
            if(this.dir.nivel > this.esq.nivel){
                this.nivel = this.dir.nivel + 1;
            }else{
                this.nivel = this.esq.nivel + 1;
            }
        }
    }

    public int getFatorBalanceamento(){
        int fator = 0;
        if(this.dir == null && this.esq != null){
            fator = 0 - this.esq.nivel;
        }else if(this.dir != null && this.esq == null){
            fator = this.dir.nivel - 0;
        }else if(this.dir == null && this.esq == null){
        }else{
            fator = this.dir.nivel - this.esq.nivel;
        }
        return fator;
    }
}

class No {
    int elem;

    public No(int x) {
        this.elem = x;
    }
}
