public class Main {
    public static void main(String[] args) {
        if (args.length != 2) {
            throw new IllegalArgumentException(
                    "informe dois arquivos de entrada. Ex.: java Main ../dados/arvore1.txt ../dados/arvore2.txt"
            );
        }

        Graph tree1 = new Graph(new In(args[0]));
        Graph tree2 = new Graph(new In(args[1]));

        StdOut.println("===== ARVORE 1 =====");
        StdOut.println(tree1);
        StdOut.println();

        StdOut.println("===== ARVORE 2 =====");
        StdOut.println(tree2);
        StdOut.println();

        TreeIsomorphism analysis1 = new TreeIsomorphism(tree1);
        TreeIsomorphism analysis2 = new TreeIsomorphism(tree2);

        // =========================
        // 1. VALIDACAO
        // =========================
        StdOut.println("===== VALIDACAO =====");
        StdOut.println("Arvore 1: " + analysis1.getValidationMessage());
        StdOut.println("Arvore 2: " + analysis2.getValidationMessage());
        StdOut.println();

        if (!analysis1.isTree() || !analysis2.isTree()) {
            StdOut.println("Comparacao interrompida: uma das entradas nao e uma arvore.");
            return;
        }

        // =========================
        // 2. CENTROS
        // =========================
        StdOut.println("===== CENTROS =====");

        int[] centers1 = analysis1.getCenters();
        int[] centers2 = analysis2.getCenters();

        StdOut.print("Arvore 1 centros: ");
        printArray(centers1);

        StdOut.print("Arvore 2 centros: ");
        printArray(centers2);

        StdOut.println();

        // =========================
        // 3. CODIFICACAO CANONICA
        // =========================
        StdOut.println("===== CODIFICACAO CANONICA =====");

        String code1 = analysis1.getCanonicalEncoding();
        String code2 = analysis2.getCanonicalEncoding();

        StdOut.println("Arvore 1: " + code1);
        StdOut.println("Arvore 2: " + code2);
        StdOut.println();

        // =========================
        // 4. VEREDITO FINAL
        // =========================
        StdOut.println("===== RESULTADO =====");

        if (code1.equals(code2)) {
            StdOut.println("As arvores sao ISOMORFAS.");
        } else {
            StdOut.println("As arvores NAO sao isomorfas.");
        }
    }

    private static void printArray(int[] arr) {
        StdOut.print("[");
        for (int i = 0; i < arr.length; i++) {
            StdOut.print(arr[i]);
            if (i < arr.length - 1) StdOut.print(", ");
        }
        StdOut.println("]");
    }
}