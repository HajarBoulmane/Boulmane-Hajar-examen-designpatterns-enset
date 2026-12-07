    
    package net.hajar.logistique.app;
    
    import javafx.application.Application;
    import javafx.collections.FXCollections;
    import javafx.geometry.Insets;
    import javafx.scene.Scene;
    import javafx.scene.control.*;
    import net.hajar.logistique.securite.Role;
    import net.hajar.logistique.securite.SecurityContext;
    import javafx.scene.layout.*;
    import javafx.stage.Stage;
    
    import net.hajar.logistique.modele.*;
    import net.hajar.logistique.tarif.*;
    import net.hajar.logistique.factory.*;
    import net.hajar.logistique.facade.*;
    
    import java.util.ArrayList;
    import java.util.List;
    
    public class ExpeditionApp extends Application {
    
        private final List<Troncon> troncons = new ArrayList<>();
    
        private ExpeditionFacade facade;
        private Expedition expedition;
        private boolean expeditionCreee = false;
    
        private final TextField reference = new TextField();
        private final TextField poids = new TextField();
    
        private final TextField codeDepart = new TextField();
        private final TextField nomDepart = new TextField();
    
        private final TextField codeArrivee = new TextField();
        private final TextField nomArrivee = new TextField();
    
        private final TextField distance = new TextField();
    
        private final ComboBox<TypeSite> typeDepart = new ComboBox<>();
        private final ComboBox<TypeSite> typeArrivee = new ComboBox<>();
    
        private final ComboBox<String> tarif = new ComboBox<>();
    
        private final ListView<String> listeTroncons = new ListView<>();
    
        private final Label resultat = new Label(
                "Aucune expédition créée"
        );
    
        private final Label etat = new Label(
                "État : En attente"
        );
    
        @Override
        public void start(Stage stage) {
            SecurityContext.getInstance().setRole(Role.AGENT);
            Label titre = new Label("GESTION DES EXPÉDITIONS");
    
            titre.setStyle(
                    "-fx-font-size: 25px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-text-fill: #1F4E8C;"
            );
    
            // Informations du colis
            GridPane colisForm = new GridPane();
            colisForm.setHgap(10);
            colisForm.setVgap(10);
    
            colisForm.add(new Label("Référence :"), 0, 0);
            colisForm.add(reference, 1, 0);
    
            colisForm.add(new Label("Poids (kg) :"), 0, 1);
            colisForm.add(poids, 1, 1);
    
            // Informations du tronçon
            GridPane routeForm = new GridPane();
            routeForm.setHgap(10);
            routeForm.setVgap(10);
    
            typeDepart.setItems(
                    FXCollections.observableArrayList(TypeSite.values())
            );
    
            typeArrivee.setItems(
                    FXCollections.observableArrayList(TypeSite.values())
            );
    
            tarif.setItems(
                    FXCollections.observableArrayList(
                            "STANDARD", "EXPRESS", "LEGACY"
                    )
            );
    
            typeDepart.getSelectionModel().selectFirst();
            typeArrivee.getSelectionModel().selectFirst();
            tarif.getSelectionModel().selectFirst();
    
            routeForm.add(new Label("Code départ :"), 0, 0);
            routeForm.add(codeDepart, 1, 0);
    
            routeForm.add(new Label("Nom départ :"), 2, 0);
            routeForm.add(nomDepart, 3, 0);
    
            routeForm.add(new Label("Type départ :"), 0, 1);
            routeForm.add(typeDepart, 1, 1);
    
            routeForm.add(new Label("Code arrivée :"), 2, 1);
            routeForm.add(codeArrivee, 3, 1);
    
            routeForm.add(new Label("Nom arrivée :"), 0, 2);
            routeForm.add(nomArrivee, 1, 2);
    
            routeForm.add(new Label("Type arrivée :"), 2, 2);
            routeForm.add(typeArrivee, 3, 2);
    
            routeForm.add(new Label("Distance (km) :"), 0, 3);
            routeForm.add(distance, 1, 3);
    
            routeForm.add(new Label("Politique tarifaire :"), 2, 3);
            routeForm.add(tarif, 3, 3);
    
            Button ajouter = new Button("Ajouter le tronçon");
            Button creer = new Button("Créer l'expédition");
            Button expedier = new Button("Expédier");
            Button livrer = new Button("Confirmer livraison");
    
            ajouter.setOnAction(e -> ajouterTroncon());
            creer.setOnAction(e -> creerExpedition());
            expedier.setOnAction(e -> executerAction("expedier"));
            livrer.setOnAction(e -> executerAction("livrer"));
    
            ajouter.setStyle(
                    "-fx-background-color: #1F4E8C; -fx-text-fill: white;"
            );
    
            creer.setStyle(
                    "-fx-background-color: #198754; -fx-text-fill: white;"
            );
    
            expedier.setStyle(
                    "-fx-background-color: #D97706; -fx-text-fill: white;"
            );
    
            livrer.setStyle(
                    "-fx-background-color: #198754; -fx-text-fill: white;"
            );
    
            VBox actions = new VBox(10, ajouter, creer, expedier, livrer);
    
            VBox contenu = new VBox(
                    15,
                    titre,
                    new Separator(),
                    new Label("1. Informations du colis"),
                    colisForm,
                    new Separator(),
                    new Label("2. Construction de l'itinéraire"),
                    routeForm,
                    actions,
                    new Separator(),
                    new Label("3. Tronçons ajoutés"),
                    listeTroncons,
                    new Separator(),
                    new Label("4. Résultat"),
                    resultat,
                    etat
            );
    
            contenu.setPadding(new Insets(25));
    
            ScrollPane scroll = new ScrollPane(contenu);
            scroll.setFitToWidth(true);
    
            Scene scene = new Scene(scroll, 900, 750);
    
            stage.setTitle("Système de gestion des expéditions");
            stage.setScene(scene);
            stage.show();
        }
    
        private FabriquePolitiqueTarifaire choisirFabrique() {
    
            String choix = tarif.getValue();
    
            if (choix == null) {
                throw new IllegalArgumentException(
                        "Choisissez une politique tarifaire"
                );
            }
    
            return switch (choix) {
                case "STANDARD" -> new FabriqueTarifStandard();
                case "EXPRESS" -> new FabriqueTarifExpress();
                case "LEGACY" -> new FabriqueTarifLegacy();
    
                default -> throw new IllegalArgumentException(
                        "Politique inconnue"
                );
            };
        }
    
        private void ajouterTroncon() {
    
            try {
    
                Site depart = new Site(
                        codeDepart.getText(),
                        nomDepart.getText(),
                        typeDepart.getValue()
                );
    
                Site arrivee = new Site(
                        codeArrivee.getText(),
                        nomArrivee.getText(),
                        typeArrivee.getValue()
                );
    
                double km = Double.parseDouble(distance.getText());
    
                if (km <= 0) {
                    throw new IllegalArgumentException(
                            "La distance doit être positive"
                    );
                }
    
                PolitiqueTarifaire politique =
                        choisirFabrique().creerPolitique();
    
                Troncon troncon = new Troncon(
                        depart,
                        arrivee,
                        km,
                        politique
                );
    
                troncons.add(troncon);
    
                listeTroncons.getItems().add(
                        depart.nom() + " → " + arrivee.nom()
                                + " (" + km + " km)"
                );
    
                codeDepart.clear();
                nomDepart.clear();
                codeArrivee.clear();
                nomArrivee.clear();
                distance.clear();
    
                afficher("Tronçon ajouté avec succès.");
    
            } catch (Exception ex) {
                erreur(ex.getMessage());
            }
        }
    
        private void creerExpedition() {
    
            try {
    
                if (reference.getText().isBlank()) {
                    throw new IllegalArgumentException(
                            "Saisissez la référence du colis"
                    );
                }
    
                if (troncons.isEmpty()) {
                    throw new IllegalArgumentException(
                            "Ajoutez au moins un tronçon"
                    );
                }
    
                double poidsKg = Double.parseDouble(poids.getText());
    
                Colis colis = new Colis(
                        reference.getText(),
                        poidsKg
                );
    
                facade = new ExpeditionFacade();
    
                // Création et récupération de l'expédition
                expedition = facade.creerExpedition(colis, troncons);
    
                expeditionCreee = true;
    
                // Calcul du coût
                double cout = facade.calculerCout(expedition);
    
                afficher(
                        "Expédition créée avec succès.\n"
                                + "Référence : " + reference.getText()
                                + "\nCoût estimé : " + cout
                );
    
                // Consultation de l'état
                etat.setText(
                        "État : " + facade.consulterEtat(expedition)
                );
    
            } catch (Exception ex) {
    
                expeditionCreee = false;
                erreur(ex.getMessage());
            }
        }
    
        private void executerAction(String action) {
    
            try {
    
                if (!expeditionCreee || facade == null || expedition == null) {
                    throw new IllegalStateException(
                            "Créez d'abord une expédition."
                    );
                }
    
                if (action.equals("expedier")) {
    
                    facade.expedier(expedition);
    
                    afficher("Expédition envoyée.");
    
                } else {
    
                    facade.confirmerLivraison(expedition);
    
                    afficher("Livraison confirmée.");
                }
    
                etat.setText(
                        "État : " + facade.consulterEtat(expedition)
                );
    
            } catch (Exception ex) {
                erreur(ex.getMessage());
            }
        }
    
        private void afficher(String message) {
            resultat.setText(message);
        }
    
        private void erreur(String message) {
    
            Alert alert = new Alert(Alert.AlertType.ERROR);
    
            alert.setTitle("Erreur");
            alert.setHeaderText("Opération impossible");
            alert.setContentText(message);
    
            alert.showAndWait();
        }
    
        public static void main(String[] args) {
            launch(args);
        }
    }
