package biblio.mvcold.controller;

import biblio.metier.*;
import biblio.mvcold.model.DAO;
import biblio.mvcold.model.DAOSpecialOuvrage;
import biblio.mvcold.view.AbstractView;

import java.util.ArrayList;
import java.util.List;

public class ControllerOuvrage extends Controller<Ouvrage> implements ControllerSpecialOuvrage {
    public ControllerOuvrage(DAO<Ouvrage> model, AbstractView<Ouvrage> view) {
        super(model, view);
    }

    @Override
    public List<Exemplaire> listerExemplaireOuvrage(Ouvrage o) {
        return ((DAOSpecialOuvrage) model).listerExemplaire(o);
    }

    @Override
    public List<Exemplaire> listerExemplaireOuvrageLocation(Ouvrage o, boolean enLocation) {
        return ((DAOSpecialOuvrage) model).listerExemplaire(o, enLocation);
    }

    @Override
    public double amendeRetard(Ouvrage o, int nj) {
        return ((DAOSpecialOuvrage) model).amendeRetard(o, nj);
    }

    public List<Ouvrage> rechercherOuvrage(TypeOuvrage type, String critereUnique) {
        List<Ouvrage> ouvrages = model.getAll();
        List<Ouvrage> resultats = new ArrayList<>();

        for (Ouvrage ouvrage : ouvrages) {
            if (ouvrage.getTo() == type) {
                switch (type) {
                    case LIVRE:
                        if (((Livre) ouvrage).getIsbn().equals(critereUnique)) {
                            resultats.add(ouvrage);
                        }
                        break;
                    case CD:
                        if (((CD) ouvrage).getCode() == Integer.parseInt(critereUnique)) {
                            resultats.add(ouvrage);
                        }
                        break;
                    case DVD:
                        if (((DVD) ouvrage).getCode() == Integer.parseInt(critereUnique)) {
                            resultats.add(ouvrage);
                        }
                        break;
                }
            }
        }

        return resultats;
    }
}
