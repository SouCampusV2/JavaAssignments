public class Main {

    public static void main(String[] args) {
        System.out.println("=== Task 18: Challenge 18 (Generic classes) ===");
        System.out.println();

        Park[] nationalParks = new Park[]{
                new Park("Pirita joeoru MKA", "59.470554, 24.865137"),
                new Park("Maealuse MKA", "59.519737, 24.872467"),
                new Park("Krillimae MKA", "59.538170, 24.820246"),
                new Park("Leidissoo LKA", "59.129381, 23.713533")
        };

        Layer<Park> parkLayer = new Layer<>(nationalParks);
        parkLayer.renderLayer();

        System.out.println();

        River[] rivers = new River[]{
                new River("Pirita jogi",
                        "59.465427, 24.832956",
                        "59.466783, 24.873256",
                        "59.458080, 24.899915"),
                new River("Keila jogi",
                        "59.403227, 24.280680",
                        "59.384197, 24.314466",
                        "59.367600, 24.350924")
        };

        Layer<River> riverLayer = new Layer<>(rivers);
        riverLayer.addElement(new River("Parnu jogi",
                "58.387391, 24.484892",
                "58.499331, 24.866929",
                "58.581174, 25.007622"));
        riverLayer.addElement(new River("Narva jogi",
                "59.462094, 28.056027",
                "59.382011, 28.209953",
                "59.354455, 28.192309"));
        riverLayer.renderLayer();

        System.out.println();
        System.out.println("=== End ===");
    }
}
