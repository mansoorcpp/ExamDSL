package org.example.games.scoping;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.eclipse.emf.ecore.EReference;
import org.eclipse.xtext.EcoreUtil2;
import org.eclipse.xtext.scoping.IScope;
import org.eclipse.xtext.scoping.Scopes;
import org.eclipse.xtext.scoping.impl.AbstractDeclarativeScopeProvider;
import org.example.games.games.ActionOwner;
import org.example.games.games.Game;
import org.example.games.games.IntVar;
import org.example.games.games.Model;
import org.example.games.games.Player;
import org.example.games.games.PlayerVarLValue;
import org.example.games.games.Turns;
import org.example.games.games.VarLValue;

public class GamesScopeProvider extends AbstractDeclarativeScopeProvider {

    /**
     * Scope for the 'var' reference of PlayerVarLValue:
     *   hero.baseDamage  ->  look up 'baseDamage' among hero.vars/resources/militaryResources
     */
    public IScope scope_PlayerVarLValue_var(PlayerVarLValue ctx, EReference ref) {
        Player p = ctx.getPlayer();
        if (p == null) {
            return IScope.NULLSCOPE;
        }

        List<IntVar> allVars = new ArrayList<>();
        allVars.addAll(p.getVars());
        allVars.addAll(p.getResources());
        allVars.addAll(p.getMilitaryResources());

        return Scopes.scopeFor(allVars);
    }

    /**
     * Optional: scope for unqualified VarLValue (just "baseDamage" without "hero.").
     * You can adapt this or leave it out if you don't want unqualified access.
     */
    public IScope scope_VarLValue_var(VarLValue ctx, EReference ref) {
        // Example: collect all IntVars from all Players in this model.
        var res = ctx.eResource();
        if (res == null || res.getContents().isEmpty()) {
            return IScope.NULLSCOPE;
        }

        List<IntVar> allVars = new ArrayList<>();
        // Your root is Model; adjust cast if your root type has another name
        var model = (org.example.games.games.Model) res.getContents().get(0);
        for (var elem : model.getElements()) {
            if (elem instanceof Player) {
                Player p = (Player) elem;
                allVars.addAll(p.getVars());
                allVars.addAll(p.getResources());
                allVars.addAll(p.getMilitaryResources());
            }
        }
        return Scopes.scopeFor(allVars);
    }
    
    public IScope scope_Turns_player(Turns context, EReference ref) {
    	Model model = EcoreUtil2.getContainerOfType(context, Model.class);
		Game game = model.getGame();
		if (game == null) {
			return IScope.NULLSCOPE;
		}
		return Scopes.scopeFor(Arrays.asList(game.getPlayer1(), game.getPlayer2()));
    }
    
    
    public IScope scope_ActionOwner_player(ActionOwner context, EReference ref) {
    	Model model = EcoreUtil2.getContainerOfType(context, Model.class);
		Game game = model.getGame();
		if (game == null) {
			return IScope.NULLSCOPE;
		}
		return Scopes.scopeFor(Arrays.asList(game.getPlayer1(), game.getPlayer2()));
    }
}