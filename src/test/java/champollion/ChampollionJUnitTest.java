package champollion;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;
public class ChampollionJUnitTest {
	Enseignant untel;
	UE uml, java;
		
	@BeforeEach
	public void setUp() {
		untel = new Enseignant("untel", "untel@gmail.com");
		uml = new UE("UML");
		java = new UE("Programmation en java");		
	}
	

	@Test
	public void testNouvelEnseignantSansService() {
		assertEquals(0, untel.heuresPrevues(),
                        "Un nouvel enseignant doit avoir 0 heures prévues");
	}
	
	@Test
	public void testAjouteHeures() {
                // 10h TD pour UML
		untel.ajouteEnseignement(uml, 0, 10, 0);

		assertEquals(10, untel.heuresPrevuesPourUE(uml),
                        "L'enseignant doit maintenant avoir 10 heures prévues pour l'UE 'uml'");

		// 20h TD pour UML
        untel.ajouteEnseignement(uml, 0, 20, 0);
                
		assertEquals(10 + 20, untel.heuresPrevuesPourUE(uml),
                         "L'enseignant doit maintenant avoir 30 heures prévues pour l'UE 'uml'");		
		
	}
		@Test
	public void testCalculEquivalentTD() {
		// 10h CM = 15h éq. TD, 10h TD = 10h, 10h TP = 7.5h -> total 32.5, arrondi à 33
		untel.ajouteEnseignement(uml, 10, 10, 10);
		assertEquals(33, untel.heuresPrevues(), "Le calcul en équivalent TD est incorrect");
	}

	@Test
	public void testHeuresPrevuesPourUENeCompteQueCetteUE() {
		untel.ajouteEnseignement(uml, 0, 10, 0);
		untel.ajouteEnseignement(java, 0, 20, 0);
		assertEquals(10, untel.heuresPrevuesPourUE(uml), "Seules les heures de l'UE demandée doivent compter");
		assertEquals(30, untel.heuresPrevues(), "Le total doit inclure toutes les UE");
	}

	@Test
	public void testEnSousService() {
		untel.ajouteEnseignement(uml, 0, 100, 0);
		assertTrue(untel.enSousService(), "100h < 192h : l'enseignant doit être en sous-service");
		untel.ajouteEnseignement(java, 0, 100, 0);
		assertFalse(untel.enSousService(), "200h >= 192h : l'enseignant ne doit pas être en sous-service");
	}

	@Test
	public void testResteAPlanifier() {
		untel.ajouteEnseignement(uml, 10, 20, 30);
		Salle salle = new Salle("B001", 30);
		untel.ajouteIntervention(new Intervention(salle, uml, untel, TypeIntervention.CM, new Date(), 4, 8));
		untel.ajouteIntervention(new Intervention(salle, uml, untel, TypeIntervention.TD, new Date(), 5, 10));
		untel.ajouteIntervention(new Intervention(salle, uml, untel, TypeIntervention.TP, new Date(), 6, 14));
		assertEquals(6, untel.resteAPlanifier(uml, TypeIntervention.CM), "Il doit rester 10 - 4 = 6h de CM");
		assertEquals(15, untel.resteAPlanifier(uml, TypeIntervention.TD), "Il doit rester 20 - 5 = 15h de TD");
		assertEquals(24, untel.resteAPlanifier(uml, TypeIntervention.TP), "Il doit rester 30 - 6 = 24h de TP");
		assertEquals(0, untel.resteAPlanifier(java, TypeIntervention.CM), "Rien n'est prévu en java");
	}

	@Test
	public void testInterventionQuiDepasseLeServicePrevu() {
		untel.ajouteEnseignement(uml, 10, 0, 0);
		Salle salle = new Salle("B001", 30);
		Intervention tropLongue = new Intervention(salle, uml, untel, TypeIntervention.CM, new Date(), 12, 8);
		assertThrows(IllegalArgumentException.class, () -> untel.ajouteIntervention(tropLongue),
			"On ne doit pas pouvoir dépasser le service prévu");
	}

	@Test
	public void testInterventionAnnuleeNeComptePas() {
		untel.ajouteEnseignement(uml, 10, 0, 0);
		Salle salle = new Salle("B001", 30);
		Intervention inter = new Intervention(salle, uml, untel, TypeIntervention.CM, new Date(), 4, 8);
		untel.ajouteIntervention(inter);
		inter.annuler();
		assertEquals(10, untel.resteAPlanifier(uml, TypeIntervention.CM),
			"Une intervention annulée ne doit pas être comptée");
	}

	@Test
	public void testInterventionsDAutresUEOuTypesNeComptentPas() {
		untel.ajouteEnseignement(uml, 10, 10, 0);
		untel.ajouteEnseignement(java, 10, 0, 0);
		Salle salle = new Salle("B001", 30);
		untel.ajouteIntervention(new Intervention(salle, java, untel, TypeIntervention.CM, new Date(), 5, 8));
		untel.ajouteIntervention(new Intervention(salle, uml, untel, TypeIntervention.TD, new Date(), 5, 10));
		assertEquals(10, untel.resteAPlanifier(uml, TypeIntervention.CM),
			"Les interventions d'une autre UE ou d'un autre type ne doivent pas compter");
	}
	
}
