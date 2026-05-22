import java.util.*;

public class ArvoreAVL {
    
    class No {
        int valor;
        No esq, dir;
        int altura;
        
        No(int v) {
            valor = v;
            altura = 1;
        }
    }
    
    No raiz;
    List<Integer> inseridos = new ArrayList<>();
    
    int altura(No n) {
        return n == null ? 0 : n.altura;
    }
    
    int fBalanciamento(No n) {
        return n == null ? 0 : altura(n.esq) - altura(n.dir);
    }
    
    No rotDir(No n) {
        No aux = n.esq;
        n.esq = aux.dir;
        aux.dir = n;
        n.altura = 1 + Math.max(altura(n.esq), altura(n.dir));
        aux.altura = 1 + Math.max(altura(aux.esq), altura(aux.dir));
        return aux;
    }
    
    No rotEsq(No n) {
        No aux = n.dir;
        n.dir = aux.esq;
        aux.esq = n;
        n.altura = 1 + Math.max(altura(n.esq), altura(n.dir));
        aux.altura = 1 + Math.max(altura(aux.esq), altura(aux.dir));
        return aux;
    }
    
    No inserir(No n, int v) {
        if (n == null)
            return new No(v);
        
        if (v < n.valor)
            n.esq = inserir(n.esq, v);
        else if (v > n.valor)
            n.dir = inserir(n.dir, v);
        else
            return n;
        
        n.altura = 1 + Math.max(altura(n.esq), altura(n.dir));
        int fb = fBalanciamento(n);
        
        if (fb > 1 && v < n.esq.valor)
            return rotDir(n);
        
        if (fb < -1 && v > n.dir.valor)
            return rotEsq(n);
        
        if (fb > 1 && v > n.esq.valor) {
            n.esq = rotEsq(n.esq);
            return rotDir(n);
        }
        
        if (fb < -1 && v < n.dir.valor) {
            n.dir = rotDir(n.dir);
            return rotEsq(n);
        }
        
        return n;
    }
    
    No remover(No n, int v) {
        if (n == null)
            return null;
        
        if (v < n.valor)
            n.esq = remover(n.esq, v);
        else if (v > n.valor)
            n.dir = remover(n.dir, v);
        else {
            if (n.esq == null)
                return n.dir;
            if (n.dir == null)
                return n.esq;
            
            No aux = n.dir;
            while (aux.esq != null)
                aux = aux.esq;
            
            n.valor = aux.valor;
            n.dir = remover(n.dir, aux.valor);
        }
        
        if (n == null)
            return null;
        
        n.altura = 1 + Math.max(altura(n.esq), altura(n.dir));
        int fb = fBalanciamento(n);
        
        if (fb > 1) {
            if (fBalanciamento(n.esq) >= 0)
                return rotDir(n);
            else {
                n.esq = rotEsq(n.esq);
                return rotDir(n);
            }
        }
        
        if (fb < -1) {
            if (fBalanciamento(n.dir) <= 0)
                return rotEsq(n);
            else {
                n.dir = rotDir(n.dir);
                return rotEsq(n);
            }
        }
        
        return n;
    }
    
    void pub(No n) {
        if (n == null)
            return;
        
        pub(n.esq);
        System.out.printf("Val: %4d | FB: %2d%n", n.valor, fBalanciamento(n));
        pub(n.dir);
    }
    
    boolean ehAVL(No n) {
        if (n == null)
            return true;
        
        if (!ehAVL(n.esq) || !ehAVL(n.dir))
            return false;
        
        return Math.abs(fBalanciamento(n)) <= 1;
    }
    
    public static void main(String[] args) {
        ArvoreAVL avl = new ArvoreAVL();
        Random r = new Random();
        Set<Integer> unicos = new HashSet<>();
        
        System.out.println("inserindo 100 numeros\n");
        
        while (unicos.size() < 100) {
            int num = r.nextInt(1001) - 500;
            if (unicos.add(num)) {
                avl.raiz = avl.inserir(avl.raiz, num);
                avl.inseridos.add(num);
            }
        }
        
        System.out.println("ja foi inserido!\n");
        System.out.println("arvore (balanciamento)\n");
        avl.pub(avl.raiz);
        
        System.out.println("\nverificacao");
        System.out.println("e valida? " + (avl.ehAVL(avl.raiz) ? "sim" : "nao"));
        
        System.out.println("\n removendo 20 numeros\n");
        
        List<Integer> aRemover = new ArrayList<>(avl.inseridos);
        Collections.shuffle(aRemover);
        
        for (int i = 0; i < 20; i++) {
            System.out.print(aRemover.get(i) + " ");
            avl.raiz = avl.remover(avl.raiz, aRemover.get(i));
        }
        
        System.out.println("\n\n avore depois da remocao\n");
        avl.pub(avl.raiz);
        
        System.out.println("\n verificacao");
        System.out.println("e valida? " + (avl.ehAVL(avl.raiz) ? "sim" : "nao"));
        
        System.out.println("\n acabou!");
    }
}