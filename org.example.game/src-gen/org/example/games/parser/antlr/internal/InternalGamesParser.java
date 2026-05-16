package org.example.games.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.common.util.Enumerator;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import org.example.games.services.GamesGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalGamesParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_INT", "RULE_STRING", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'game'", "'{'", "'rule'", "'}'", "'script'", "'Player1'", "';'", "'Player2'", "'='", "'int'", "'boolean'", "'player'", "'health'", "'energy'", "'resources'", "'military'", "'win'", "':'", "'lose'", "'condition'", "'decision'", "'('", "','", "')'", "'Energy_Cost'", "'owns'", "'actions'", "'print'", "'turn'", "'if'", "'elif'", "'else'", "'.'", "'or'", "'and'", "'=='", "'!='", "'<'", "'>'", "'+'", "'-'", "'*'", "'/'", "'true'", "'false'", "'!'", "'VAR'", "'RESOURCE'", "'MILITARY'"
    };
    public static final int T__50=50;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__59=59;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__55=55;
    public static final int T__12=12;
    public static final int T__56=56;
    public static final int T__13=13;
    public static final int T__57=57;
    public static final int T__14=14;
    public static final int T__58=58;
    public static final int T__51=51;
    public static final int T__52=52;
    public static final int T__53=53;
    public static final int T__54=54;
    public static final int RULE_ID=4;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=5;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;
    public static final int RULE_STRING=6;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__37=37;
    public static final int T__38=38;
    public static final int T__39=39;
    public static final int T__33=33;
    public static final int T__34=34;
    public static final int T__35=35;
    public static final int T__36=36;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__48=48;
    public static final int T__49=49;
    public static final int T__44=44;
    public static final int T__45=45;
    public static final int T__46=46;
    public static final int T__47=47;
    public static final int T__40=40;
    public static final int T__41=41;
    public static final int T__42=42;
    public static final int T__43=43;

    // delegates
    // delegators


        public InternalGamesParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalGamesParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalGamesParser.tokenNames; }
    public String getGrammarFileName() { return "InternalGames.g"; }



     	private GamesGrammarAccess grammarAccess;

        public InternalGamesParser(TokenStream input, GamesGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "Model";
       	}

       	@Override
       	protected GamesGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleModel"
    // InternalGames.g:65:1: entryRuleModel returns [EObject current=null] : iv_ruleModel= ruleModel EOF ;
    public final EObject entryRuleModel() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleModel = null;


        try {
            // InternalGames.g:65:46: (iv_ruleModel= ruleModel EOF )
            // InternalGames.g:66:2: iv_ruleModel= ruleModel EOF
            {
             newCompositeNode(grammarAccess.getModelRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleModel=ruleModel();

            state._fsp--;

             current =iv_ruleModel; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleModel"


    // $ANTLR start "ruleModel"
    // InternalGames.g:72:1: ruleModel returns [EObject current=null] : ( ( (lv_elements_0_0= ruleTopLevel ) )* ( (lv_actionList_1_0= ruleActionList ) )? ( (lv_game_2_0= ruleGame ) )? ( (lv_script_3_0= ruleScript ) )? ) ;
    public final EObject ruleModel() throws RecognitionException {
        EObject current = null;

        EObject lv_elements_0_0 = null;

        EObject lv_actionList_1_0 = null;

        EObject lv_game_2_0 = null;

        EObject lv_script_3_0 = null;



        	enterRule();

        try {
            // InternalGames.g:78:2: ( ( ( (lv_elements_0_0= ruleTopLevel ) )* ( (lv_actionList_1_0= ruleActionList ) )? ( (lv_game_2_0= ruleGame ) )? ( (lv_script_3_0= ruleScript ) )? ) )
            // InternalGames.g:79:2: ( ( (lv_elements_0_0= ruleTopLevel ) )* ( (lv_actionList_1_0= ruleActionList ) )? ( (lv_game_2_0= ruleGame ) )? ( (lv_script_3_0= ruleScript ) )? )
            {
            // InternalGames.g:79:2: ( ( (lv_elements_0_0= ruleTopLevel ) )* ( (lv_actionList_1_0= ruleActionList ) )? ( (lv_game_2_0= ruleGame ) )? ( (lv_script_3_0= ruleScript ) )? )
            // InternalGames.g:80:3: ( (lv_elements_0_0= ruleTopLevel ) )* ( (lv_actionList_1_0= ruleActionList ) )? ( (lv_game_2_0= ruleGame ) )? ( (lv_script_3_0= ruleScript ) )?
            {
            // InternalGames.g:80:3: ( (lv_elements_0_0= ruleTopLevel ) )*
            loop1:
            do {
                int alt1=2;
                alt1 = dfa1.predict(input);
                switch (alt1) {
            	case 1 :
            	    // InternalGames.g:81:4: (lv_elements_0_0= ruleTopLevel )
            	    {
            	    // InternalGames.g:81:4: (lv_elements_0_0= ruleTopLevel )
            	    // InternalGames.g:82:5: lv_elements_0_0= ruleTopLevel
            	    {

            	    					newCompositeNode(grammarAccess.getModelAccess().getElementsTopLevelParserRuleCall_0_0());
            	    				
            	    pushFollow(FOLLOW_3);
            	    lv_elements_0_0=ruleTopLevel();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getModelRule());
            	    					}
            	    					add(
            	    						current,
            	    						"elements",
            	    						lv_elements_0_0,
            	    						"org.example.games.Games.TopLevel");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);

            // InternalGames.g:99:3: ( (lv_actionList_1_0= ruleActionList ) )?
            int alt2=2;
            int LA2_0 = input.LA(1);

            if ( (LA2_0==37) ) {
                alt2=1;
            }
            switch (alt2) {
                case 1 :
                    // InternalGames.g:100:4: (lv_actionList_1_0= ruleActionList )
                    {
                    // InternalGames.g:100:4: (lv_actionList_1_0= ruleActionList )
                    // InternalGames.g:101:5: lv_actionList_1_0= ruleActionList
                    {

                    					newCompositeNode(grammarAccess.getModelAccess().getActionListActionListParserRuleCall_1_0());
                    				
                    pushFollow(FOLLOW_4);
                    lv_actionList_1_0=ruleActionList();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getModelRule());
                    					}
                    					set(
                    						current,
                    						"actionList",
                    						lv_actionList_1_0,
                    						"org.example.games.Games.ActionList");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }

            // InternalGames.g:118:3: ( (lv_game_2_0= ruleGame ) )?
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0==11) ) {
                alt3=1;
            }
            switch (alt3) {
                case 1 :
                    // InternalGames.g:119:4: (lv_game_2_0= ruleGame )
                    {
                    // InternalGames.g:119:4: (lv_game_2_0= ruleGame )
                    // InternalGames.g:120:5: lv_game_2_0= ruleGame
                    {

                    					newCompositeNode(grammarAccess.getModelAccess().getGameGameParserRuleCall_2_0());
                    				
                    pushFollow(FOLLOW_5);
                    lv_game_2_0=ruleGame();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getModelRule());
                    					}
                    					set(
                    						current,
                    						"game",
                    						lv_game_2_0,
                    						"org.example.games.Games.Game");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }

            // InternalGames.g:137:3: ( (lv_script_3_0= ruleScript ) )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==15) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalGames.g:138:4: (lv_script_3_0= ruleScript )
                    {
                    // InternalGames.g:138:4: (lv_script_3_0= ruleScript )
                    // InternalGames.g:139:5: lv_script_3_0= ruleScript
                    {

                    					newCompositeNode(grammarAccess.getModelAccess().getScriptScriptParserRuleCall_3_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_script_3_0=ruleScript();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getModelRule());
                    					}
                    					set(
                    						current,
                    						"script",
                    						lv_script_3_0,
                    						"org.example.games.Games.Script");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleModel"


    // $ANTLR start "entryRuleTopLevel"
    // InternalGames.g:160:1: entryRuleTopLevel returns [EObject current=null] : iv_ruleTopLevel= ruleTopLevel EOF ;
    public final EObject entryRuleTopLevel() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTopLevel = null;


        try {
            // InternalGames.g:160:49: (iv_ruleTopLevel= ruleTopLevel EOF )
            // InternalGames.g:161:2: iv_ruleTopLevel= ruleTopLevel EOF
            {
             newCompositeNode(grammarAccess.getTopLevelRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTopLevel=ruleTopLevel();

            state._fsp--;

             current =iv_ruleTopLevel; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleTopLevel"


    // $ANTLR start "ruleTopLevel"
    // InternalGames.g:167:1: ruleTopLevel returns [EObject current=null] : (this_Game_0= ruleGame | this_Rule_1= ruleRule | this_Player_2= rulePlayer | this_IntVar_3= ruleIntVar | this_Condition_4= ruleCondition | this_Decision_5= ruleDecision ) ;
    public final EObject ruleTopLevel() throws RecognitionException {
        EObject current = null;

        EObject this_Game_0 = null;

        EObject this_Rule_1 = null;

        EObject this_Player_2 = null;

        EObject this_IntVar_3 = null;

        EObject this_Condition_4 = null;

        EObject this_Decision_5 = null;



        	enterRule();

        try {
            // InternalGames.g:173:2: ( (this_Game_0= ruleGame | this_Rule_1= ruleRule | this_Player_2= rulePlayer | this_IntVar_3= ruleIntVar | this_Condition_4= ruleCondition | this_Decision_5= ruleDecision ) )
            // InternalGames.g:174:2: (this_Game_0= ruleGame | this_Rule_1= ruleRule | this_Player_2= rulePlayer | this_IntVar_3= ruleIntVar | this_Condition_4= ruleCondition | this_Decision_5= ruleDecision )
            {
            // InternalGames.g:174:2: (this_Game_0= ruleGame | this_Rule_1= ruleRule | this_Player_2= rulePlayer | this_IntVar_3= ruleIntVar | this_Condition_4= ruleCondition | this_Decision_5= ruleDecision )
            int alt5=6;
            switch ( input.LA(1) ) {
            case 11:
                {
                alt5=1;
                }
                break;
            case 13:
                {
                alt5=2;
                }
                break;
            case 22:
                {
                alt5=3;
                }
                break;
            case 57:
            case 58:
            case 59:
                {
                alt5=4;
                }
                break;
            case 30:
                {
                alt5=5;
                }
                break;
            case 31:
                {
                alt5=6;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 5, 0, input);

                throw nvae;
            }

            switch (alt5) {
                case 1 :
                    // InternalGames.g:175:3: this_Game_0= ruleGame
                    {

                    			newCompositeNode(grammarAccess.getTopLevelAccess().getGameParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_Game_0=ruleGame();

                    state._fsp--;


                    			current = this_Game_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalGames.g:184:3: this_Rule_1= ruleRule
                    {

                    			newCompositeNode(grammarAccess.getTopLevelAccess().getRuleParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_Rule_1=ruleRule();

                    state._fsp--;


                    			current = this_Rule_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalGames.g:193:3: this_Player_2= rulePlayer
                    {

                    			newCompositeNode(grammarAccess.getTopLevelAccess().getPlayerParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_Player_2=rulePlayer();

                    state._fsp--;


                    			current = this_Player_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 4 :
                    // InternalGames.g:202:3: this_IntVar_3= ruleIntVar
                    {

                    			newCompositeNode(grammarAccess.getTopLevelAccess().getIntVarParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_IntVar_3=ruleIntVar();

                    state._fsp--;


                    			current = this_IntVar_3;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 5 :
                    // InternalGames.g:211:3: this_Condition_4= ruleCondition
                    {

                    			newCompositeNode(grammarAccess.getTopLevelAccess().getConditionParserRuleCall_4());
                    		
                    pushFollow(FOLLOW_2);
                    this_Condition_4=ruleCondition();

                    state._fsp--;


                    			current = this_Condition_4;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 6 :
                    // InternalGames.g:220:3: this_Decision_5= ruleDecision
                    {

                    			newCompositeNode(grammarAccess.getTopLevelAccess().getDecisionParserRuleCall_5());
                    		
                    pushFollow(FOLLOW_2);
                    this_Decision_5=ruleDecision();

                    state._fsp--;


                    			current = this_Decision_5;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTopLevel"


    // $ANTLR start "entryRuleGame"
    // InternalGames.g:232:1: entryRuleGame returns [EObject current=null] : iv_ruleGame= ruleGame EOF ;
    public final EObject entryRuleGame() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleGame = null;


        try {
            // InternalGames.g:232:45: (iv_ruleGame= ruleGame EOF )
            // InternalGames.g:233:2: iv_ruleGame= ruleGame EOF
            {
             newCompositeNode(grammarAccess.getGameRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleGame=ruleGame();

            state._fsp--;

             current =iv_ruleGame; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleGame"


    // $ANTLR start "ruleGame"
    // InternalGames.g:239:1: ruleGame returns [EObject current=null] : (otherlv_0= 'game' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'rule' otherlv_4= '{' ( (otherlv_5= RULE_ID ) ) otherlv_6= '}' otherlv_7= 'script' otherlv_8= '{' ( (otherlv_9= RULE_ID ) ) otherlv_10= '}' otherlv_11= 'Player1' ( (otherlv_12= RULE_ID ) ) otherlv_13= ';' otherlv_14= 'Player2' ( (otherlv_15= RULE_ID ) ) otherlv_16= ';' otherlv_17= '}' ) ;
    public final EObject ruleGame() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Token otherlv_8=null;
        Token otherlv_9=null;
        Token otherlv_10=null;
        Token otherlv_11=null;
        Token otherlv_12=null;
        Token otherlv_13=null;
        Token otherlv_14=null;
        Token otherlv_15=null;
        Token otherlv_16=null;
        Token otherlv_17=null;


        	enterRule();

        try {
            // InternalGames.g:245:2: ( (otherlv_0= 'game' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'rule' otherlv_4= '{' ( (otherlv_5= RULE_ID ) ) otherlv_6= '}' otherlv_7= 'script' otherlv_8= '{' ( (otherlv_9= RULE_ID ) ) otherlv_10= '}' otherlv_11= 'Player1' ( (otherlv_12= RULE_ID ) ) otherlv_13= ';' otherlv_14= 'Player2' ( (otherlv_15= RULE_ID ) ) otherlv_16= ';' otherlv_17= '}' ) )
            // InternalGames.g:246:2: (otherlv_0= 'game' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'rule' otherlv_4= '{' ( (otherlv_5= RULE_ID ) ) otherlv_6= '}' otherlv_7= 'script' otherlv_8= '{' ( (otherlv_9= RULE_ID ) ) otherlv_10= '}' otherlv_11= 'Player1' ( (otherlv_12= RULE_ID ) ) otherlv_13= ';' otherlv_14= 'Player2' ( (otherlv_15= RULE_ID ) ) otherlv_16= ';' otherlv_17= '}' )
            {
            // InternalGames.g:246:2: (otherlv_0= 'game' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'rule' otherlv_4= '{' ( (otherlv_5= RULE_ID ) ) otherlv_6= '}' otherlv_7= 'script' otherlv_8= '{' ( (otherlv_9= RULE_ID ) ) otherlv_10= '}' otherlv_11= 'Player1' ( (otherlv_12= RULE_ID ) ) otherlv_13= ';' otherlv_14= 'Player2' ( (otherlv_15= RULE_ID ) ) otherlv_16= ';' otherlv_17= '}' )
            // InternalGames.g:247:3: otherlv_0= 'game' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'rule' otherlv_4= '{' ( (otherlv_5= RULE_ID ) ) otherlv_6= '}' otherlv_7= 'script' otherlv_8= '{' ( (otherlv_9= RULE_ID ) ) otherlv_10= '}' otherlv_11= 'Player1' ( (otherlv_12= RULE_ID ) ) otherlv_13= ';' otherlv_14= 'Player2' ( (otherlv_15= RULE_ID ) ) otherlv_16= ';' otherlv_17= '}'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getGameAccess().getGameKeyword_0());
            		
            // InternalGames.g:251:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalGames.g:252:4: (lv_name_1_0= RULE_ID )
            {
            // InternalGames.g:252:4: (lv_name_1_0= RULE_ID )
            // InternalGames.g:253:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_7); 

            					newLeafNode(lv_name_1_0, grammarAccess.getGameAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getGameRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_8); 

            			newLeafNode(otherlv_2, grammarAccess.getGameAccess().getLeftCurlyBracketKeyword_2());
            		
            otherlv_3=(Token)match(input,13,FOLLOW_7); 

            			newLeafNode(otherlv_3, grammarAccess.getGameAccess().getRuleKeyword_3());
            		
            otherlv_4=(Token)match(input,12,FOLLOW_6); 

            			newLeafNode(otherlv_4, grammarAccess.getGameAccess().getLeftCurlyBracketKeyword_4());
            		
            // InternalGames.g:281:3: ( (otherlv_5= RULE_ID ) )
            // InternalGames.g:282:4: (otherlv_5= RULE_ID )
            {
            // InternalGames.g:282:4: (otherlv_5= RULE_ID )
            // InternalGames.g:283:5: otherlv_5= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getGameRule());
            					}
            				
            otherlv_5=(Token)match(input,RULE_ID,FOLLOW_9); 

            					newLeafNode(otherlv_5, grammarAccess.getGameAccess().getRuleRuleCrossReference_5_0());
            				

            }


            }

            otherlv_6=(Token)match(input,14,FOLLOW_10); 

            			newLeafNode(otherlv_6, grammarAccess.getGameAccess().getRightCurlyBracketKeyword_6());
            		
            otherlv_7=(Token)match(input,15,FOLLOW_7); 

            			newLeafNode(otherlv_7, grammarAccess.getGameAccess().getScriptKeyword_7());
            		
            otherlv_8=(Token)match(input,12,FOLLOW_6); 

            			newLeafNode(otherlv_8, grammarAccess.getGameAccess().getLeftCurlyBracketKeyword_8());
            		
            // InternalGames.g:306:3: ( (otherlv_9= RULE_ID ) )
            // InternalGames.g:307:4: (otherlv_9= RULE_ID )
            {
            // InternalGames.g:307:4: (otherlv_9= RULE_ID )
            // InternalGames.g:308:5: otherlv_9= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getGameRule());
            					}
            				
            otherlv_9=(Token)match(input,RULE_ID,FOLLOW_9); 

            					newLeafNode(otherlv_9, grammarAccess.getGameAccess().getScriptScriptCrossReference_9_0());
            				

            }


            }

            otherlv_10=(Token)match(input,14,FOLLOW_11); 

            			newLeafNode(otherlv_10, grammarAccess.getGameAccess().getRightCurlyBracketKeyword_10());
            		
            otherlv_11=(Token)match(input,16,FOLLOW_6); 

            			newLeafNode(otherlv_11, grammarAccess.getGameAccess().getPlayer1Keyword_11());
            		
            // InternalGames.g:327:3: ( (otherlv_12= RULE_ID ) )
            // InternalGames.g:328:4: (otherlv_12= RULE_ID )
            {
            // InternalGames.g:328:4: (otherlv_12= RULE_ID )
            // InternalGames.g:329:5: otherlv_12= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getGameRule());
            					}
            				
            otherlv_12=(Token)match(input,RULE_ID,FOLLOW_12); 

            					newLeafNode(otherlv_12, grammarAccess.getGameAccess().getPlayer1PlayerCrossReference_12_0());
            				

            }


            }

            otherlv_13=(Token)match(input,17,FOLLOW_13); 

            			newLeafNode(otherlv_13, grammarAccess.getGameAccess().getSemicolonKeyword_13());
            		
            otherlv_14=(Token)match(input,18,FOLLOW_6); 

            			newLeafNode(otherlv_14, grammarAccess.getGameAccess().getPlayer2Keyword_14());
            		
            // InternalGames.g:348:3: ( (otherlv_15= RULE_ID ) )
            // InternalGames.g:349:4: (otherlv_15= RULE_ID )
            {
            // InternalGames.g:349:4: (otherlv_15= RULE_ID )
            // InternalGames.g:350:5: otherlv_15= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getGameRule());
            					}
            				
            otherlv_15=(Token)match(input,RULE_ID,FOLLOW_12); 

            					newLeafNode(otherlv_15, grammarAccess.getGameAccess().getPlayer2PlayerCrossReference_15_0());
            				

            }


            }

            otherlv_16=(Token)match(input,17,FOLLOW_9); 

            			newLeafNode(otherlv_16, grammarAccess.getGameAccess().getSemicolonKeyword_16());
            		
            otherlv_17=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_17, grammarAccess.getGameAccess().getRightCurlyBracketKeyword_17());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleGame"


    // $ANTLR start "entryRuleIntVar"
    // InternalGames.g:373:1: entryRuleIntVar returns [EObject current=null] : iv_ruleIntVar= ruleIntVar EOF ;
    public final EObject entryRuleIntVar() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleIntVar = null;


        try {
            // InternalGames.g:373:47: (iv_ruleIntVar= ruleIntVar EOF )
            // InternalGames.g:374:2: iv_ruleIntVar= ruleIntVar EOF
            {
             newCompositeNode(grammarAccess.getIntVarRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleIntVar=ruleIntVar();

            state._fsp--;

             current =iv_ruleIntVar; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleIntVar"


    // $ANTLR start "ruleIntVar"
    // InternalGames.g:380:1: ruleIntVar returns [EObject current=null] : ( ( (lv_kind_0_0= ruleVarKind ) ) ( (lv_type_1_0= ruleType ) ) ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '=' ( (lv_init_4_0= ruleExpression ) ) otherlv_5= ';' ) ;
    public final EObject ruleIntVar() throws RecognitionException {
        EObject current = null;

        Token lv_name_2_0=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Enumerator lv_kind_0_0 = null;

        EObject lv_type_1_0 = null;

        EObject lv_init_4_0 = null;



        	enterRule();

        try {
            // InternalGames.g:386:2: ( ( ( (lv_kind_0_0= ruleVarKind ) ) ( (lv_type_1_0= ruleType ) ) ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '=' ( (lv_init_4_0= ruleExpression ) ) otherlv_5= ';' ) )
            // InternalGames.g:387:2: ( ( (lv_kind_0_0= ruleVarKind ) ) ( (lv_type_1_0= ruleType ) ) ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '=' ( (lv_init_4_0= ruleExpression ) ) otherlv_5= ';' )
            {
            // InternalGames.g:387:2: ( ( (lv_kind_0_0= ruleVarKind ) ) ( (lv_type_1_0= ruleType ) ) ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '=' ( (lv_init_4_0= ruleExpression ) ) otherlv_5= ';' )
            // InternalGames.g:388:3: ( (lv_kind_0_0= ruleVarKind ) ) ( (lv_type_1_0= ruleType ) ) ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '=' ( (lv_init_4_0= ruleExpression ) ) otherlv_5= ';'
            {
            // InternalGames.g:388:3: ( (lv_kind_0_0= ruleVarKind ) )
            // InternalGames.g:389:4: (lv_kind_0_0= ruleVarKind )
            {
            // InternalGames.g:389:4: (lv_kind_0_0= ruleVarKind )
            // InternalGames.g:390:5: lv_kind_0_0= ruleVarKind
            {

            					newCompositeNode(grammarAccess.getIntVarAccess().getKindVarKindEnumRuleCall_0_0());
            				
            pushFollow(FOLLOW_14);
            lv_kind_0_0=ruleVarKind();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getIntVarRule());
            					}
            					set(
            						current,
            						"kind",
            						lv_kind_0_0,
            						"org.example.games.Games.VarKind");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalGames.g:407:3: ( (lv_type_1_0= ruleType ) )
            // InternalGames.g:408:4: (lv_type_1_0= ruleType )
            {
            // InternalGames.g:408:4: (lv_type_1_0= ruleType )
            // InternalGames.g:409:5: lv_type_1_0= ruleType
            {

            					newCompositeNode(grammarAccess.getIntVarAccess().getTypeTypeParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_6);
            lv_type_1_0=ruleType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getIntVarRule());
            					}
            					set(
            						current,
            						"type",
            						lv_type_1_0,
            						"org.example.games.Games.Type");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalGames.g:426:3: ( (lv_name_2_0= RULE_ID ) )
            // InternalGames.g:427:4: (lv_name_2_0= RULE_ID )
            {
            // InternalGames.g:427:4: (lv_name_2_0= RULE_ID )
            // InternalGames.g:428:5: lv_name_2_0= RULE_ID
            {
            lv_name_2_0=(Token)match(input,RULE_ID,FOLLOW_15); 

            					newLeafNode(lv_name_2_0, grammarAccess.getIntVarAccess().getNameIDTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getIntVarRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_2_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_3=(Token)match(input,19,FOLLOW_16); 

            			newLeafNode(otherlv_3, grammarAccess.getIntVarAccess().getEqualsSignKeyword_3());
            		
            // InternalGames.g:448:3: ( (lv_init_4_0= ruleExpression ) )
            // InternalGames.g:449:4: (lv_init_4_0= ruleExpression )
            {
            // InternalGames.g:449:4: (lv_init_4_0= ruleExpression )
            // InternalGames.g:450:5: lv_init_4_0= ruleExpression
            {

            					newCompositeNode(grammarAccess.getIntVarAccess().getInitExpressionParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_12);
            lv_init_4_0=ruleExpression();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getIntVarRule());
            					}
            					set(
            						current,
            						"init",
            						lv_init_4_0,
            						"org.example.games.Games.Expression");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_5=(Token)match(input,17,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getIntVarAccess().getSemicolonKeyword_5());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleIntVar"


    // $ANTLR start "entryRuleType"
    // InternalGames.g:475:1: entryRuleType returns [EObject current=null] : iv_ruleType= ruleType EOF ;
    public final EObject entryRuleType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleType = null;


        try {
            // InternalGames.g:475:45: (iv_ruleType= ruleType EOF )
            // InternalGames.g:476:2: iv_ruleType= ruleType EOF
            {
             newCompositeNode(grammarAccess.getTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleType=ruleType();

            state._fsp--;

             current =iv_ruleType; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleType"


    // $ANTLR start "ruleType"
    // InternalGames.g:482:1: ruleType returns [EObject current=null] : ( ( (lv_name_0_1= 'int' | lv_name_0_2= 'boolean' ) ) ) ;
    public final EObject ruleType() throws RecognitionException {
        EObject current = null;

        Token lv_name_0_1=null;
        Token lv_name_0_2=null;


        	enterRule();

        try {
            // InternalGames.g:488:2: ( ( ( (lv_name_0_1= 'int' | lv_name_0_2= 'boolean' ) ) ) )
            // InternalGames.g:489:2: ( ( (lv_name_0_1= 'int' | lv_name_0_2= 'boolean' ) ) )
            {
            // InternalGames.g:489:2: ( ( (lv_name_0_1= 'int' | lv_name_0_2= 'boolean' ) ) )
            // InternalGames.g:490:3: ( (lv_name_0_1= 'int' | lv_name_0_2= 'boolean' ) )
            {
            // InternalGames.g:490:3: ( (lv_name_0_1= 'int' | lv_name_0_2= 'boolean' ) )
            // InternalGames.g:491:4: (lv_name_0_1= 'int' | lv_name_0_2= 'boolean' )
            {
            // InternalGames.g:491:4: (lv_name_0_1= 'int' | lv_name_0_2= 'boolean' )
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==20) ) {
                alt6=1;
            }
            else if ( (LA6_0==21) ) {
                alt6=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }
            switch (alt6) {
                case 1 :
                    // InternalGames.g:492:5: lv_name_0_1= 'int'
                    {
                    lv_name_0_1=(Token)match(input,20,FOLLOW_2); 

                    					newLeafNode(lv_name_0_1, grammarAccess.getTypeAccess().getNameIntKeyword_0_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getTypeRule());
                    					}
                    					setWithLastConsumed(current, "name", lv_name_0_1, null);
                    				

                    }
                    break;
                case 2 :
                    // InternalGames.g:503:5: lv_name_0_2= 'boolean'
                    {
                    lv_name_0_2=(Token)match(input,21,FOLLOW_2); 

                    					newLeafNode(lv_name_0_2, grammarAccess.getTypeAccess().getNameBooleanKeyword_0_1());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getTypeRule());
                    					}
                    					setWithLastConsumed(current, "name", lv_name_0_2, null);
                    				

                    }
                    break;

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleType"


    // $ANTLR start "entryRuleAssignment"
    // InternalGames.g:519:1: entryRuleAssignment returns [EObject current=null] : iv_ruleAssignment= ruleAssignment EOF ;
    public final EObject entryRuleAssignment() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAssignment = null;


        try {
            // InternalGames.g:519:51: (iv_ruleAssignment= ruleAssignment EOF )
            // InternalGames.g:520:2: iv_ruleAssignment= ruleAssignment EOF
            {
             newCompositeNode(grammarAccess.getAssignmentRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAssignment=ruleAssignment();

            state._fsp--;

             current =iv_ruleAssignment; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAssignment"


    // $ANTLR start "ruleAssignment"
    // InternalGames.g:526:1: ruleAssignment returns [EObject current=null] : ( ( (lv_target_0_0= ruleLValue ) ) otherlv_1= '=' ( (lv_expression_2_0= ruleExpression ) ) otherlv_3= ';' ) ;
    public final EObject ruleAssignment() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_3=null;
        EObject lv_target_0_0 = null;

        EObject lv_expression_2_0 = null;



        	enterRule();

        try {
            // InternalGames.g:532:2: ( ( ( (lv_target_0_0= ruleLValue ) ) otherlv_1= '=' ( (lv_expression_2_0= ruleExpression ) ) otherlv_3= ';' ) )
            // InternalGames.g:533:2: ( ( (lv_target_0_0= ruleLValue ) ) otherlv_1= '=' ( (lv_expression_2_0= ruleExpression ) ) otherlv_3= ';' )
            {
            // InternalGames.g:533:2: ( ( (lv_target_0_0= ruleLValue ) ) otherlv_1= '=' ( (lv_expression_2_0= ruleExpression ) ) otherlv_3= ';' )
            // InternalGames.g:534:3: ( (lv_target_0_0= ruleLValue ) ) otherlv_1= '=' ( (lv_expression_2_0= ruleExpression ) ) otherlv_3= ';'
            {
            // InternalGames.g:534:3: ( (lv_target_0_0= ruleLValue ) )
            // InternalGames.g:535:4: (lv_target_0_0= ruleLValue )
            {
            // InternalGames.g:535:4: (lv_target_0_0= ruleLValue )
            // InternalGames.g:536:5: lv_target_0_0= ruleLValue
            {

            					newCompositeNode(grammarAccess.getAssignmentAccess().getTargetLValueParserRuleCall_0_0());
            				
            pushFollow(FOLLOW_15);
            lv_target_0_0=ruleLValue();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getAssignmentRule());
            					}
            					set(
            						current,
            						"target",
            						lv_target_0_0,
            						"org.example.games.Games.LValue");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_1=(Token)match(input,19,FOLLOW_16); 

            			newLeafNode(otherlv_1, grammarAccess.getAssignmentAccess().getEqualsSignKeyword_1());
            		
            // InternalGames.g:557:3: ( (lv_expression_2_0= ruleExpression ) )
            // InternalGames.g:558:4: (lv_expression_2_0= ruleExpression )
            {
            // InternalGames.g:558:4: (lv_expression_2_0= ruleExpression )
            // InternalGames.g:559:5: lv_expression_2_0= ruleExpression
            {

            					newCompositeNode(grammarAccess.getAssignmentAccess().getExpressionExpressionParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_12);
            lv_expression_2_0=ruleExpression();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getAssignmentRule());
            					}
            					set(
            						current,
            						"expression",
            						lv_expression_2_0,
            						"org.example.games.Games.Expression");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_3=(Token)match(input,17,FOLLOW_2); 

            			newLeafNode(otherlv_3, grammarAccess.getAssignmentAccess().getSemicolonKeyword_3());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAssignment"


    // $ANTLR start "entryRulePlayer"
    // InternalGames.g:584:1: entryRulePlayer returns [EObject current=null] : iv_rulePlayer= rulePlayer EOF ;
    public final EObject entryRulePlayer() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePlayer = null;


        try {
            // InternalGames.g:584:47: (iv_rulePlayer= rulePlayer EOF )
            // InternalGames.g:585:2: iv_rulePlayer= rulePlayer EOF
            {
             newCompositeNode(grammarAccess.getPlayerRule()); 
            pushFollow(FOLLOW_1);
            iv_rulePlayer=rulePlayer();

            state._fsp--;

             current =iv_rulePlayer; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRulePlayer"


    // $ANTLR start "rulePlayer"
    // InternalGames.g:591:1: rulePlayer returns [EObject current=null] : (otherlv_0= 'player' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_vars_3_0= ruleIntVar ) )* otherlv_4= 'health' otherlv_5= '=' ( (lv_health_6_0= RULE_INT ) ) (otherlv_7= 'energy' otherlv_8= '=' ( (lv_totalGameEnergy_9_0= RULE_INT ) ) )? (otherlv_10= 'resources' otherlv_11= '{' ( (lv_resources_12_0= ruleIntVar ) )* otherlv_13= '}' )? (otherlv_14= 'military' otherlv_15= '{' ( (lv_militaryResources_16_0= ruleIntVar ) )* otherlv_17= '}' )? otherlv_18= '}' ) ;
    public final EObject rulePlayer() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token lv_health_6_0=null;
        Token otherlv_7=null;
        Token otherlv_8=null;
        Token lv_totalGameEnergy_9_0=null;
        Token otherlv_10=null;
        Token otherlv_11=null;
        Token otherlv_13=null;
        Token otherlv_14=null;
        Token otherlv_15=null;
        Token otherlv_17=null;
        Token otherlv_18=null;
        EObject lv_vars_3_0 = null;

        EObject lv_resources_12_0 = null;

        EObject lv_militaryResources_16_0 = null;



        	enterRule();

        try {
            // InternalGames.g:597:2: ( (otherlv_0= 'player' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_vars_3_0= ruleIntVar ) )* otherlv_4= 'health' otherlv_5= '=' ( (lv_health_6_0= RULE_INT ) ) (otherlv_7= 'energy' otherlv_8= '=' ( (lv_totalGameEnergy_9_0= RULE_INT ) ) )? (otherlv_10= 'resources' otherlv_11= '{' ( (lv_resources_12_0= ruleIntVar ) )* otherlv_13= '}' )? (otherlv_14= 'military' otherlv_15= '{' ( (lv_militaryResources_16_0= ruleIntVar ) )* otherlv_17= '}' )? otherlv_18= '}' ) )
            // InternalGames.g:598:2: (otherlv_0= 'player' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_vars_3_0= ruleIntVar ) )* otherlv_4= 'health' otherlv_5= '=' ( (lv_health_6_0= RULE_INT ) ) (otherlv_7= 'energy' otherlv_8= '=' ( (lv_totalGameEnergy_9_0= RULE_INT ) ) )? (otherlv_10= 'resources' otherlv_11= '{' ( (lv_resources_12_0= ruleIntVar ) )* otherlv_13= '}' )? (otherlv_14= 'military' otherlv_15= '{' ( (lv_militaryResources_16_0= ruleIntVar ) )* otherlv_17= '}' )? otherlv_18= '}' )
            {
            // InternalGames.g:598:2: (otherlv_0= 'player' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_vars_3_0= ruleIntVar ) )* otherlv_4= 'health' otherlv_5= '=' ( (lv_health_6_0= RULE_INT ) ) (otherlv_7= 'energy' otherlv_8= '=' ( (lv_totalGameEnergy_9_0= RULE_INT ) ) )? (otherlv_10= 'resources' otherlv_11= '{' ( (lv_resources_12_0= ruleIntVar ) )* otherlv_13= '}' )? (otherlv_14= 'military' otherlv_15= '{' ( (lv_militaryResources_16_0= ruleIntVar ) )* otherlv_17= '}' )? otherlv_18= '}' )
            // InternalGames.g:599:3: otherlv_0= 'player' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_vars_3_0= ruleIntVar ) )* otherlv_4= 'health' otherlv_5= '=' ( (lv_health_6_0= RULE_INT ) ) (otherlv_7= 'energy' otherlv_8= '=' ( (lv_totalGameEnergy_9_0= RULE_INT ) ) )? (otherlv_10= 'resources' otherlv_11= '{' ( (lv_resources_12_0= ruleIntVar ) )* otherlv_13= '}' )? (otherlv_14= 'military' otherlv_15= '{' ( (lv_militaryResources_16_0= ruleIntVar ) )* otherlv_17= '}' )? otherlv_18= '}'
            {
            otherlv_0=(Token)match(input,22,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getPlayerAccess().getPlayerKeyword_0());
            		
            // InternalGames.g:603:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalGames.g:604:4: (lv_name_1_0= RULE_ID )
            {
            // InternalGames.g:604:4: (lv_name_1_0= RULE_ID )
            // InternalGames.g:605:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_7); 

            					newLeafNode(lv_name_1_0, grammarAccess.getPlayerAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getPlayerRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_17); 

            			newLeafNode(otherlv_2, grammarAccess.getPlayerAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalGames.g:625:3: ( (lv_vars_3_0= ruleIntVar ) )*
            loop7:
            do {
                int alt7=2;
                int LA7_0 = input.LA(1);

                if ( ((LA7_0>=57 && LA7_0<=59)) ) {
                    alt7=1;
                }


                switch (alt7) {
            	case 1 :
            	    // InternalGames.g:626:4: (lv_vars_3_0= ruleIntVar )
            	    {
            	    // InternalGames.g:626:4: (lv_vars_3_0= ruleIntVar )
            	    // InternalGames.g:627:5: lv_vars_3_0= ruleIntVar
            	    {

            	    					newCompositeNode(grammarAccess.getPlayerAccess().getVarsIntVarParserRuleCall_3_0());
            	    				
            	    pushFollow(FOLLOW_17);
            	    lv_vars_3_0=ruleIntVar();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getPlayerRule());
            	    					}
            	    					add(
            	    						current,
            	    						"vars",
            	    						lv_vars_3_0,
            	    						"org.example.games.Games.IntVar");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop7;
                }
            } while (true);

            otherlv_4=(Token)match(input,23,FOLLOW_15); 

            			newLeafNode(otherlv_4, grammarAccess.getPlayerAccess().getHealthKeyword_4());
            		
            otherlv_5=(Token)match(input,19,FOLLOW_18); 

            			newLeafNode(otherlv_5, grammarAccess.getPlayerAccess().getEqualsSignKeyword_5());
            		
            // InternalGames.g:652:3: ( (lv_health_6_0= RULE_INT ) )
            // InternalGames.g:653:4: (lv_health_6_0= RULE_INT )
            {
            // InternalGames.g:653:4: (lv_health_6_0= RULE_INT )
            // InternalGames.g:654:5: lv_health_6_0= RULE_INT
            {
            lv_health_6_0=(Token)match(input,RULE_INT,FOLLOW_19); 

            					newLeafNode(lv_health_6_0, grammarAccess.getPlayerAccess().getHealthINTTerminalRuleCall_6_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getPlayerRule());
            					}
            					setWithLastConsumed(
            						current,
            						"health",
            						lv_health_6_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            // InternalGames.g:670:3: (otherlv_7= 'energy' otherlv_8= '=' ( (lv_totalGameEnergy_9_0= RULE_INT ) ) )?
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==24) ) {
                alt8=1;
            }
            switch (alt8) {
                case 1 :
                    // InternalGames.g:671:4: otherlv_7= 'energy' otherlv_8= '=' ( (lv_totalGameEnergy_9_0= RULE_INT ) )
                    {
                    otherlv_7=(Token)match(input,24,FOLLOW_15); 

                    				newLeafNode(otherlv_7, grammarAccess.getPlayerAccess().getEnergyKeyword_7_0());
                    			
                    otherlv_8=(Token)match(input,19,FOLLOW_18); 

                    				newLeafNode(otherlv_8, grammarAccess.getPlayerAccess().getEqualsSignKeyword_7_1());
                    			
                    // InternalGames.g:679:4: ( (lv_totalGameEnergy_9_0= RULE_INT ) )
                    // InternalGames.g:680:5: (lv_totalGameEnergy_9_0= RULE_INT )
                    {
                    // InternalGames.g:680:5: (lv_totalGameEnergy_9_0= RULE_INT )
                    // InternalGames.g:681:6: lv_totalGameEnergy_9_0= RULE_INT
                    {
                    lv_totalGameEnergy_9_0=(Token)match(input,RULE_INT,FOLLOW_20); 

                    						newLeafNode(lv_totalGameEnergy_9_0, grammarAccess.getPlayerAccess().getTotalGameEnergyINTTerminalRuleCall_7_2_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getPlayerRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"totalGameEnergy",
                    							lv_totalGameEnergy_9_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalGames.g:698:3: (otherlv_10= 'resources' otherlv_11= '{' ( (lv_resources_12_0= ruleIntVar ) )* otherlv_13= '}' )?
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==25) ) {
                alt10=1;
            }
            switch (alt10) {
                case 1 :
                    // InternalGames.g:699:4: otherlv_10= 'resources' otherlv_11= '{' ( (lv_resources_12_0= ruleIntVar ) )* otherlv_13= '}'
                    {
                    otherlv_10=(Token)match(input,25,FOLLOW_7); 

                    				newLeafNode(otherlv_10, grammarAccess.getPlayerAccess().getResourcesKeyword_8_0());
                    			
                    otherlv_11=(Token)match(input,12,FOLLOW_21); 

                    				newLeafNode(otherlv_11, grammarAccess.getPlayerAccess().getLeftCurlyBracketKeyword_8_1());
                    			
                    // InternalGames.g:707:4: ( (lv_resources_12_0= ruleIntVar ) )*
                    loop9:
                    do {
                        int alt9=2;
                        int LA9_0 = input.LA(1);

                        if ( ((LA9_0>=57 && LA9_0<=59)) ) {
                            alt9=1;
                        }


                        switch (alt9) {
                    	case 1 :
                    	    // InternalGames.g:708:5: (lv_resources_12_0= ruleIntVar )
                    	    {
                    	    // InternalGames.g:708:5: (lv_resources_12_0= ruleIntVar )
                    	    // InternalGames.g:709:6: lv_resources_12_0= ruleIntVar
                    	    {

                    	    						newCompositeNode(grammarAccess.getPlayerAccess().getResourcesIntVarParserRuleCall_8_2_0());
                    	    					
                    	    pushFollow(FOLLOW_21);
                    	    lv_resources_12_0=ruleIntVar();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getPlayerRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"resources",
                    	    							lv_resources_12_0,
                    	    							"org.example.games.Games.IntVar");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop9;
                        }
                    } while (true);

                    otherlv_13=(Token)match(input,14,FOLLOW_22); 

                    				newLeafNode(otherlv_13, grammarAccess.getPlayerAccess().getRightCurlyBracketKeyword_8_3());
                    			

                    }
                    break;

            }

            // InternalGames.g:731:3: (otherlv_14= 'military' otherlv_15= '{' ( (lv_militaryResources_16_0= ruleIntVar ) )* otherlv_17= '}' )?
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==26) ) {
                alt12=1;
            }
            switch (alt12) {
                case 1 :
                    // InternalGames.g:732:4: otherlv_14= 'military' otherlv_15= '{' ( (lv_militaryResources_16_0= ruleIntVar ) )* otherlv_17= '}'
                    {
                    otherlv_14=(Token)match(input,26,FOLLOW_7); 

                    				newLeafNode(otherlv_14, grammarAccess.getPlayerAccess().getMilitaryKeyword_9_0());
                    			
                    otherlv_15=(Token)match(input,12,FOLLOW_21); 

                    				newLeafNode(otherlv_15, grammarAccess.getPlayerAccess().getLeftCurlyBracketKeyword_9_1());
                    			
                    // InternalGames.g:740:4: ( (lv_militaryResources_16_0= ruleIntVar ) )*
                    loop11:
                    do {
                        int alt11=2;
                        int LA11_0 = input.LA(1);

                        if ( ((LA11_0>=57 && LA11_0<=59)) ) {
                            alt11=1;
                        }


                        switch (alt11) {
                    	case 1 :
                    	    // InternalGames.g:741:5: (lv_militaryResources_16_0= ruleIntVar )
                    	    {
                    	    // InternalGames.g:741:5: (lv_militaryResources_16_0= ruleIntVar )
                    	    // InternalGames.g:742:6: lv_militaryResources_16_0= ruleIntVar
                    	    {

                    	    						newCompositeNode(grammarAccess.getPlayerAccess().getMilitaryResourcesIntVarParserRuleCall_9_2_0());
                    	    					
                    	    pushFollow(FOLLOW_21);
                    	    lv_militaryResources_16_0=ruleIntVar();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getPlayerRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"militaryResources",
                    	    							lv_militaryResources_16_0,
                    	    							"org.example.games.Games.IntVar");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop11;
                        }
                    } while (true);

                    otherlv_17=(Token)match(input,14,FOLLOW_9); 

                    				newLeafNode(otherlv_17, grammarAccess.getPlayerAccess().getRightCurlyBracketKeyword_9_3());
                    			

                    }
                    break;

            }

            otherlv_18=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_18, grammarAccess.getPlayerAccess().getRightCurlyBracketKeyword_10());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "rulePlayer"


    // $ANTLR start "entryRuleRule"
    // InternalGames.g:772:1: entryRuleRule returns [EObject current=null] : iv_ruleRule= ruleRule EOF ;
    public final EObject entryRuleRule() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRule = null;


        try {
            // InternalGames.g:772:45: (iv_ruleRule= ruleRule EOF )
            // InternalGames.g:773:2: iv_ruleRule= ruleRule EOF
            {
             newCompositeNode(grammarAccess.getRuleRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRule=ruleRule();

            state._fsp--;

             current =iv_ruleRule; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleRule"


    // $ANTLR start "ruleRule"
    // InternalGames.g:779:1: ruleRule returns [EObject current=null] : (otherlv_0= 'rule' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'win' otherlv_4= ':' ( (otherlv_5= RULE_ID ) ) otherlv_6= 'lose' otherlv_7= ':' ( (otherlv_8= RULE_ID ) ) otherlv_9= '}' ) ;
    public final EObject ruleRule() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Token otherlv_8=null;
        Token otherlv_9=null;


        	enterRule();

        try {
            // InternalGames.g:785:2: ( (otherlv_0= 'rule' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'win' otherlv_4= ':' ( (otherlv_5= RULE_ID ) ) otherlv_6= 'lose' otherlv_7= ':' ( (otherlv_8= RULE_ID ) ) otherlv_9= '}' ) )
            // InternalGames.g:786:2: (otherlv_0= 'rule' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'win' otherlv_4= ':' ( (otherlv_5= RULE_ID ) ) otherlv_6= 'lose' otherlv_7= ':' ( (otherlv_8= RULE_ID ) ) otherlv_9= '}' )
            {
            // InternalGames.g:786:2: (otherlv_0= 'rule' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'win' otherlv_4= ':' ( (otherlv_5= RULE_ID ) ) otherlv_6= 'lose' otherlv_7= ':' ( (otherlv_8= RULE_ID ) ) otherlv_9= '}' )
            // InternalGames.g:787:3: otherlv_0= 'rule' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'win' otherlv_4= ':' ( (otherlv_5= RULE_ID ) ) otherlv_6= 'lose' otherlv_7= ':' ( (otherlv_8= RULE_ID ) ) otherlv_9= '}'
            {
            otherlv_0=(Token)match(input,13,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getRuleAccess().getRuleKeyword_0());
            		
            // InternalGames.g:791:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalGames.g:792:4: (lv_name_1_0= RULE_ID )
            {
            // InternalGames.g:792:4: (lv_name_1_0= RULE_ID )
            // InternalGames.g:793:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_7); 

            					newLeafNode(lv_name_1_0, grammarAccess.getRuleAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRuleRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_23); 

            			newLeafNode(otherlv_2, grammarAccess.getRuleAccess().getLeftCurlyBracketKeyword_2());
            		
            otherlv_3=(Token)match(input,27,FOLLOW_24); 

            			newLeafNode(otherlv_3, grammarAccess.getRuleAccess().getWinKeyword_3());
            		
            otherlv_4=(Token)match(input,28,FOLLOW_6); 

            			newLeafNode(otherlv_4, grammarAccess.getRuleAccess().getColonKeyword_4());
            		
            // InternalGames.g:821:3: ( (otherlv_5= RULE_ID ) )
            // InternalGames.g:822:4: (otherlv_5= RULE_ID )
            {
            // InternalGames.g:822:4: (otherlv_5= RULE_ID )
            // InternalGames.g:823:5: otherlv_5= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRuleRule());
            					}
            				
            otherlv_5=(Token)match(input,RULE_ID,FOLLOW_25); 

            					newLeafNode(otherlv_5, grammarAccess.getRuleAccess().getWinConditionConditionCrossReference_5_0());
            				

            }


            }

            otherlv_6=(Token)match(input,29,FOLLOW_24); 

            			newLeafNode(otherlv_6, grammarAccess.getRuleAccess().getLoseKeyword_6());
            		
            otherlv_7=(Token)match(input,28,FOLLOW_6); 

            			newLeafNode(otherlv_7, grammarAccess.getRuleAccess().getColonKeyword_7());
            		
            // InternalGames.g:842:3: ( (otherlv_8= RULE_ID ) )
            // InternalGames.g:843:4: (otherlv_8= RULE_ID )
            {
            // InternalGames.g:843:4: (otherlv_8= RULE_ID )
            // InternalGames.g:844:5: otherlv_8= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRuleRule());
            					}
            				
            otherlv_8=(Token)match(input,RULE_ID,FOLLOW_9); 

            					newLeafNode(otherlv_8, grammarAccess.getRuleAccess().getLoseConditionConditionCrossReference_8_0());
            				

            }


            }

            otherlv_9=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_9, grammarAccess.getRuleAccess().getRightCurlyBracketKeyword_9());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleRule"


    // $ANTLR start "entryRuleCondition"
    // InternalGames.g:863:1: entryRuleCondition returns [EObject current=null] : iv_ruleCondition= ruleCondition EOF ;
    public final EObject entryRuleCondition() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCondition = null;


        try {
            // InternalGames.g:863:50: (iv_ruleCondition= ruleCondition EOF )
            // InternalGames.g:864:2: iv_ruleCondition= ruleCondition EOF
            {
             newCompositeNode(grammarAccess.getConditionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCondition=ruleCondition();

            state._fsp--;

             current =iv_ruleCondition; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCondition"


    // $ANTLR start "ruleCondition"
    // InternalGames.g:870:1: ruleCondition returns [EObject current=null] : (otherlv_0= 'condition' ( (lv_name_1_0= RULE_ID ) ) ( (lv_boolexp_2_0= ruleExpression ) ) otherlv_3= ';' ) ;
    public final EObject ruleCondition() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_3=null;
        EObject lv_boolexp_2_0 = null;



        	enterRule();

        try {
            // InternalGames.g:876:2: ( (otherlv_0= 'condition' ( (lv_name_1_0= RULE_ID ) ) ( (lv_boolexp_2_0= ruleExpression ) ) otherlv_3= ';' ) )
            // InternalGames.g:877:2: (otherlv_0= 'condition' ( (lv_name_1_0= RULE_ID ) ) ( (lv_boolexp_2_0= ruleExpression ) ) otherlv_3= ';' )
            {
            // InternalGames.g:877:2: (otherlv_0= 'condition' ( (lv_name_1_0= RULE_ID ) ) ( (lv_boolexp_2_0= ruleExpression ) ) otherlv_3= ';' )
            // InternalGames.g:878:3: otherlv_0= 'condition' ( (lv_name_1_0= RULE_ID ) ) ( (lv_boolexp_2_0= ruleExpression ) ) otherlv_3= ';'
            {
            otherlv_0=(Token)match(input,30,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getConditionAccess().getConditionKeyword_0());
            		
            // InternalGames.g:882:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalGames.g:883:4: (lv_name_1_0= RULE_ID )
            {
            // InternalGames.g:883:4: (lv_name_1_0= RULE_ID )
            // InternalGames.g:884:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_16); 

            					newLeafNode(lv_name_1_0, grammarAccess.getConditionAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getConditionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalGames.g:900:3: ( (lv_boolexp_2_0= ruleExpression ) )
            // InternalGames.g:901:4: (lv_boolexp_2_0= ruleExpression )
            {
            // InternalGames.g:901:4: (lv_boolexp_2_0= ruleExpression )
            // InternalGames.g:902:5: lv_boolexp_2_0= ruleExpression
            {

            					newCompositeNode(grammarAccess.getConditionAccess().getBoolexpExpressionParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_12);
            lv_boolexp_2_0=ruleExpression();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getConditionRule());
            					}
            					set(
            						current,
            						"boolexp",
            						lv_boolexp_2_0,
            						"org.example.games.Games.Expression");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_3=(Token)match(input,17,FOLLOW_2); 

            			newLeafNode(otherlv_3, grammarAccess.getConditionAccess().getSemicolonKeyword_3());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCondition"


    // $ANTLR start "entryRuleDecision"
    // InternalGames.g:927:1: entryRuleDecision returns [EObject current=null] : iv_ruleDecision= ruleDecision EOF ;
    public final EObject entryRuleDecision() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDecision = null;


        try {
            // InternalGames.g:927:49: (iv_ruleDecision= ruleDecision EOF )
            // InternalGames.g:928:2: iv_ruleDecision= ruleDecision EOF
            {
             newCompositeNode(grammarAccess.getDecisionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDecision=ruleDecision();

            state._fsp--;

             current =iv_ruleDecision; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleDecision"


    // $ANTLR start "ruleDecision"
    // InternalGames.g:934:1: ruleDecision returns [EObject current=null] : (otherlv_0= 'decision' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (otherlv_3= RULE_ID ) ) otherlv_4= ',' ( (otherlv_5= RULE_ID ) ) otherlv_6= ')' ( (lv_body_7_0= ruleBlock ) ) (otherlv_8= '{' otherlv_9= 'Energy_Cost' otherlv_10= '=' ( (lv_desECost_11_0= RULE_INT ) ) otherlv_12= '}' )? ) ;
    public final EObject ruleDecision() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token otherlv_8=null;
        Token otherlv_9=null;
        Token otherlv_10=null;
        Token lv_desECost_11_0=null;
        Token otherlv_12=null;
        EObject lv_body_7_0 = null;



        	enterRule();

        try {
            // InternalGames.g:940:2: ( (otherlv_0= 'decision' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (otherlv_3= RULE_ID ) ) otherlv_4= ',' ( (otherlv_5= RULE_ID ) ) otherlv_6= ')' ( (lv_body_7_0= ruleBlock ) ) (otherlv_8= '{' otherlv_9= 'Energy_Cost' otherlv_10= '=' ( (lv_desECost_11_0= RULE_INT ) ) otherlv_12= '}' )? ) )
            // InternalGames.g:941:2: (otherlv_0= 'decision' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (otherlv_3= RULE_ID ) ) otherlv_4= ',' ( (otherlv_5= RULE_ID ) ) otherlv_6= ')' ( (lv_body_7_0= ruleBlock ) ) (otherlv_8= '{' otherlv_9= 'Energy_Cost' otherlv_10= '=' ( (lv_desECost_11_0= RULE_INT ) ) otherlv_12= '}' )? )
            {
            // InternalGames.g:941:2: (otherlv_0= 'decision' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (otherlv_3= RULE_ID ) ) otherlv_4= ',' ( (otherlv_5= RULE_ID ) ) otherlv_6= ')' ( (lv_body_7_0= ruleBlock ) ) (otherlv_8= '{' otherlv_9= 'Energy_Cost' otherlv_10= '=' ( (lv_desECost_11_0= RULE_INT ) ) otherlv_12= '}' )? )
            // InternalGames.g:942:3: otherlv_0= 'decision' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (otherlv_3= RULE_ID ) ) otherlv_4= ',' ( (otherlv_5= RULE_ID ) ) otherlv_6= ')' ( (lv_body_7_0= ruleBlock ) ) (otherlv_8= '{' otherlv_9= 'Energy_Cost' otherlv_10= '=' ( (lv_desECost_11_0= RULE_INT ) ) otherlv_12= '}' )?
            {
            otherlv_0=(Token)match(input,31,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getDecisionAccess().getDecisionKeyword_0());
            		
            // InternalGames.g:946:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalGames.g:947:4: (lv_name_1_0= RULE_ID )
            {
            // InternalGames.g:947:4: (lv_name_1_0= RULE_ID )
            // InternalGames.g:948:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_26); 

            					newLeafNode(lv_name_1_0, grammarAccess.getDecisionAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getDecisionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,32,FOLLOW_6); 

            			newLeafNode(otherlv_2, grammarAccess.getDecisionAccess().getLeftParenthesisKeyword_2());
            		
            // InternalGames.g:968:3: ( (otherlv_3= RULE_ID ) )
            // InternalGames.g:969:4: (otherlv_3= RULE_ID )
            {
            // InternalGames.g:969:4: (otherlv_3= RULE_ID )
            // InternalGames.g:970:5: otherlv_3= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getDecisionRule());
            					}
            				
            otherlv_3=(Token)match(input,RULE_ID,FOLLOW_27); 

            					newLeafNode(otherlv_3, grammarAccess.getDecisionAccess().getMePlayerCrossReference_3_0());
            				

            }


            }

            otherlv_4=(Token)match(input,33,FOLLOW_6); 

            			newLeafNode(otherlv_4, grammarAccess.getDecisionAccess().getCommaKeyword_4());
            		
            // InternalGames.g:985:3: ( (otherlv_5= RULE_ID ) )
            // InternalGames.g:986:4: (otherlv_5= RULE_ID )
            {
            // InternalGames.g:986:4: (otherlv_5= RULE_ID )
            // InternalGames.g:987:5: otherlv_5= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getDecisionRule());
            					}
            				
            otherlv_5=(Token)match(input,RULE_ID,FOLLOW_28); 

            					newLeafNode(otherlv_5, grammarAccess.getDecisionAccess().getOtherPlayerCrossReference_5_0());
            				

            }


            }

            otherlv_6=(Token)match(input,34,FOLLOW_7); 

            			newLeafNode(otherlv_6, grammarAccess.getDecisionAccess().getRightParenthesisKeyword_6());
            		
            // InternalGames.g:1002:3: ( (lv_body_7_0= ruleBlock ) )
            // InternalGames.g:1003:4: (lv_body_7_0= ruleBlock )
            {
            // InternalGames.g:1003:4: (lv_body_7_0= ruleBlock )
            // InternalGames.g:1004:5: lv_body_7_0= ruleBlock
            {

            					newCompositeNode(grammarAccess.getDecisionAccess().getBodyBlockParserRuleCall_7_0());
            				
            pushFollow(FOLLOW_29);
            lv_body_7_0=ruleBlock();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getDecisionRule());
            					}
            					set(
            						current,
            						"body",
            						lv_body_7_0,
            						"org.example.games.Games.Block");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalGames.g:1021:3: (otherlv_8= '{' otherlv_9= 'Energy_Cost' otherlv_10= '=' ( (lv_desECost_11_0= RULE_INT ) ) otherlv_12= '}' )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==12) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // InternalGames.g:1022:4: otherlv_8= '{' otherlv_9= 'Energy_Cost' otherlv_10= '=' ( (lv_desECost_11_0= RULE_INT ) ) otherlv_12= '}'
                    {
                    otherlv_8=(Token)match(input,12,FOLLOW_30); 

                    				newLeafNode(otherlv_8, grammarAccess.getDecisionAccess().getLeftCurlyBracketKeyword_8_0());
                    			
                    otherlv_9=(Token)match(input,35,FOLLOW_15); 

                    				newLeafNode(otherlv_9, grammarAccess.getDecisionAccess().getEnergy_CostKeyword_8_1());
                    			
                    otherlv_10=(Token)match(input,19,FOLLOW_18); 

                    				newLeafNode(otherlv_10, grammarAccess.getDecisionAccess().getEqualsSignKeyword_8_2());
                    			
                    // InternalGames.g:1034:4: ( (lv_desECost_11_0= RULE_INT ) )
                    // InternalGames.g:1035:5: (lv_desECost_11_0= RULE_INT )
                    {
                    // InternalGames.g:1035:5: (lv_desECost_11_0= RULE_INT )
                    // InternalGames.g:1036:6: lv_desECost_11_0= RULE_INT
                    {
                    lv_desECost_11_0=(Token)match(input,RULE_INT,FOLLOW_9); 

                    						newLeafNode(lv_desECost_11_0, grammarAccess.getDecisionAccess().getDesECostINTTerminalRuleCall_8_3_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getDecisionRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"desECost",
                    							lv_desECost_11_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }

                    otherlv_12=(Token)match(input,14,FOLLOW_2); 

                    				newLeafNode(otherlv_12, grammarAccess.getDecisionAccess().getRightCurlyBracketKeyword_8_4());
                    			

                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDecision"


    // $ANTLR start "entryRuleActionOwner"
    // InternalGames.g:1061:1: entryRuleActionOwner returns [EObject current=null] : iv_ruleActionOwner= ruleActionOwner EOF ;
    public final EObject entryRuleActionOwner() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleActionOwner = null;


        try {
            // InternalGames.g:1061:52: (iv_ruleActionOwner= ruleActionOwner EOF )
            // InternalGames.g:1062:2: iv_ruleActionOwner= ruleActionOwner EOF
            {
             newCompositeNode(grammarAccess.getActionOwnerRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleActionOwner=ruleActionOwner();

            state._fsp--;

             current =iv_ruleActionOwner; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleActionOwner"


    // $ANTLR start "ruleActionOwner"
    // InternalGames.g:1068:1: ruleActionOwner returns [EObject current=null] : (otherlv_0= 'player' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'owns' otherlv_3= 'decision' ( (otherlv_4= RULE_ID ) ) ) ;
    public final EObject ruleActionOwner() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;


        	enterRule();

        try {
            // InternalGames.g:1074:2: ( (otherlv_0= 'player' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'owns' otherlv_3= 'decision' ( (otherlv_4= RULE_ID ) ) ) )
            // InternalGames.g:1075:2: (otherlv_0= 'player' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'owns' otherlv_3= 'decision' ( (otherlv_4= RULE_ID ) ) )
            {
            // InternalGames.g:1075:2: (otherlv_0= 'player' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'owns' otherlv_3= 'decision' ( (otherlv_4= RULE_ID ) ) )
            // InternalGames.g:1076:3: otherlv_0= 'player' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'owns' otherlv_3= 'decision' ( (otherlv_4= RULE_ID ) )
            {
            otherlv_0=(Token)match(input,22,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getActionOwnerAccess().getPlayerKeyword_0());
            		
            // InternalGames.g:1080:3: ( (otherlv_1= RULE_ID ) )
            // InternalGames.g:1081:4: (otherlv_1= RULE_ID )
            {
            // InternalGames.g:1081:4: (otherlv_1= RULE_ID )
            // InternalGames.g:1082:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getActionOwnerRule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_31); 

            					newLeafNode(otherlv_1, grammarAccess.getActionOwnerAccess().getPlayerPlayerCrossReference_1_0());
            				

            }


            }

            otherlv_2=(Token)match(input,36,FOLLOW_32); 

            			newLeafNode(otherlv_2, grammarAccess.getActionOwnerAccess().getOwnsKeyword_2());
            		
            otherlv_3=(Token)match(input,31,FOLLOW_6); 

            			newLeafNode(otherlv_3, grammarAccess.getActionOwnerAccess().getDecisionKeyword_3());
            		
            // InternalGames.g:1101:3: ( (otherlv_4= RULE_ID ) )
            // InternalGames.g:1102:4: (otherlv_4= RULE_ID )
            {
            // InternalGames.g:1102:4: (otherlv_4= RULE_ID )
            // InternalGames.g:1103:5: otherlv_4= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getActionOwnerRule());
            					}
            				
            otherlv_4=(Token)match(input,RULE_ID,FOLLOW_2); 

            					newLeafNode(otherlv_4, grammarAccess.getActionOwnerAccess().getDecisionDecisionCrossReference_4_0());
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleActionOwner"


    // $ANTLR start "entryRuleActionList"
    // InternalGames.g:1118:1: entryRuleActionList returns [EObject current=null] : iv_ruleActionList= ruleActionList EOF ;
    public final EObject entryRuleActionList() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleActionList = null;


        try {
            // InternalGames.g:1118:51: (iv_ruleActionList= ruleActionList EOF )
            // InternalGames.g:1119:2: iv_ruleActionList= ruleActionList EOF
            {
             newCompositeNode(grammarAccess.getActionListRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleActionList=ruleActionList();

            state._fsp--;

             current =iv_ruleActionList; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleActionList"


    // $ANTLR start "ruleActionList"
    // InternalGames.g:1125:1: ruleActionList returns [EObject current=null] : (otherlv_0= 'actions' otherlv_1= '{' ( (lv_actions_2_0= ruleActionOwner ) )* otherlv_3= '}' ) ;
    public final EObject ruleActionList() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        EObject lv_actions_2_0 = null;



        	enterRule();

        try {
            // InternalGames.g:1131:2: ( (otherlv_0= 'actions' otherlv_1= '{' ( (lv_actions_2_0= ruleActionOwner ) )* otherlv_3= '}' ) )
            // InternalGames.g:1132:2: (otherlv_0= 'actions' otherlv_1= '{' ( (lv_actions_2_0= ruleActionOwner ) )* otherlv_3= '}' )
            {
            // InternalGames.g:1132:2: (otherlv_0= 'actions' otherlv_1= '{' ( (lv_actions_2_0= ruleActionOwner ) )* otherlv_3= '}' )
            // InternalGames.g:1133:3: otherlv_0= 'actions' otherlv_1= '{' ( (lv_actions_2_0= ruleActionOwner ) )* otherlv_3= '}'
            {
            otherlv_0=(Token)match(input,37,FOLLOW_7); 

            			newLeafNode(otherlv_0, grammarAccess.getActionListAccess().getActionsKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_33); 

            			newLeafNode(otherlv_1, grammarAccess.getActionListAccess().getLeftCurlyBracketKeyword_1());
            		
            // InternalGames.g:1141:3: ( (lv_actions_2_0= ruleActionOwner ) )*
            loop14:
            do {
                int alt14=2;
                int LA14_0 = input.LA(1);

                if ( (LA14_0==22) ) {
                    alt14=1;
                }


                switch (alt14) {
            	case 1 :
            	    // InternalGames.g:1142:4: (lv_actions_2_0= ruleActionOwner )
            	    {
            	    // InternalGames.g:1142:4: (lv_actions_2_0= ruleActionOwner )
            	    // InternalGames.g:1143:5: lv_actions_2_0= ruleActionOwner
            	    {

            	    					newCompositeNode(grammarAccess.getActionListAccess().getActionsActionOwnerParserRuleCall_2_0());
            	    				
            	    pushFollow(FOLLOW_33);
            	    lv_actions_2_0=ruleActionOwner();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getActionListRule());
            	    					}
            	    					add(
            	    						current,
            	    						"actions",
            	    						lv_actions_2_0,
            	    						"org.example.games.Games.ActionOwner");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop14;
                }
            } while (true);

            otherlv_3=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_3, grammarAccess.getActionListAccess().getRightCurlyBracketKeyword_3());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleActionList"


    // $ANTLR start "entryRuleBlock"
    // InternalGames.g:1168:1: entryRuleBlock returns [EObject current=null] : iv_ruleBlock= ruleBlock EOF ;
    public final EObject entryRuleBlock() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBlock = null;


        try {
            // InternalGames.g:1168:46: (iv_ruleBlock= ruleBlock EOF )
            // InternalGames.g:1169:2: iv_ruleBlock= ruleBlock EOF
            {
             newCompositeNode(grammarAccess.getBlockRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleBlock=ruleBlock();

            state._fsp--;

             current =iv_ruleBlock; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleBlock"


    // $ANTLR start "ruleBlock"
    // InternalGames.g:1175:1: ruleBlock returns [EObject current=null] : (otherlv_0= '{' ( (lv_statements_1_0= ruleStatement ) )* otherlv_2= '}' ) ;
    public final EObject ruleBlock() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        EObject lv_statements_1_0 = null;



        	enterRule();

        try {
            // InternalGames.g:1181:2: ( (otherlv_0= '{' ( (lv_statements_1_0= ruleStatement ) )* otherlv_2= '}' ) )
            // InternalGames.g:1182:2: (otherlv_0= '{' ( (lv_statements_1_0= ruleStatement ) )* otherlv_2= '}' )
            {
            // InternalGames.g:1182:2: (otherlv_0= '{' ( (lv_statements_1_0= ruleStatement ) )* otherlv_2= '}' )
            // InternalGames.g:1183:3: otherlv_0= '{' ( (lv_statements_1_0= ruleStatement ) )* otherlv_2= '}'
            {
            otherlv_0=(Token)match(input,12,FOLLOW_34); 

            			newLeafNode(otherlv_0, grammarAccess.getBlockAccess().getLeftCurlyBracketKeyword_0());
            		
            // InternalGames.g:1187:3: ( (lv_statements_1_0= ruleStatement ) )*
            loop15:
            do {
                int alt15=2;
                int LA15_0 = input.LA(1);

                if ( ((LA15_0>=RULE_ID && LA15_0<=RULE_INT)||LA15_0==32||LA15_0==38||LA15_0==40||(LA15_0>=54 && LA15_0<=59)) ) {
                    alt15=1;
                }


                switch (alt15) {
            	case 1 :
            	    // InternalGames.g:1188:4: (lv_statements_1_0= ruleStatement )
            	    {
            	    // InternalGames.g:1188:4: (lv_statements_1_0= ruleStatement )
            	    // InternalGames.g:1189:5: lv_statements_1_0= ruleStatement
            	    {

            	    					newCompositeNode(grammarAccess.getBlockAccess().getStatementsStatementParserRuleCall_1_0());
            	    				
            	    pushFollow(FOLLOW_34);
            	    lv_statements_1_0=ruleStatement();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getBlockRule());
            	    					}
            	    					add(
            	    						current,
            	    						"statements",
            	    						lv_statements_1_0,
            	    						"org.example.games.Games.Statement");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop15;
                }
            } while (true);

            otherlv_2=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_2, grammarAccess.getBlockAccess().getRightCurlyBracketKeyword_2());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleBlock"


    // $ANTLR start "entryRuleExpressionStmt"
    // InternalGames.g:1214:1: entryRuleExpressionStmt returns [EObject current=null] : iv_ruleExpressionStmt= ruleExpressionStmt EOF ;
    public final EObject entryRuleExpressionStmt() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleExpressionStmt = null;


        try {
            // InternalGames.g:1214:55: (iv_ruleExpressionStmt= ruleExpressionStmt EOF )
            // InternalGames.g:1215:2: iv_ruleExpressionStmt= ruleExpressionStmt EOF
            {
             newCompositeNode(grammarAccess.getExpressionStmtRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleExpressionStmt=ruleExpressionStmt();

            state._fsp--;

             current =iv_ruleExpressionStmt; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleExpressionStmt"


    // $ANTLR start "ruleExpressionStmt"
    // InternalGames.g:1221:1: ruleExpressionStmt returns [EObject current=null] : ( ( (lv_expr_0_0= ruleExpression ) ) otherlv_1= ';' ) ;
    public final EObject ruleExpressionStmt() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        EObject lv_expr_0_0 = null;



        	enterRule();

        try {
            // InternalGames.g:1227:2: ( ( ( (lv_expr_0_0= ruleExpression ) ) otherlv_1= ';' ) )
            // InternalGames.g:1228:2: ( ( (lv_expr_0_0= ruleExpression ) ) otherlv_1= ';' )
            {
            // InternalGames.g:1228:2: ( ( (lv_expr_0_0= ruleExpression ) ) otherlv_1= ';' )
            // InternalGames.g:1229:3: ( (lv_expr_0_0= ruleExpression ) ) otherlv_1= ';'
            {
            // InternalGames.g:1229:3: ( (lv_expr_0_0= ruleExpression ) )
            // InternalGames.g:1230:4: (lv_expr_0_0= ruleExpression )
            {
            // InternalGames.g:1230:4: (lv_expr_0_0= ruleExpression )
            // InternalGames.g:1231:5: lv_expr_0_0= ruleExpression
            {

            					newCompositeNode(grammarAccess.getExpressionStmtAccess().getExprExpressionParserRuleCall_0_0());
            				
            pushFollow(FOLLOW_12);
            lv_expr_0_0=ruleExpression();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getExpressionStmtRule());
            					}
            					set(
            						current,
            						"expr",
            						lv_expr_0_0,
            						"org.example.games.Games.Expression");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_1=(Token)match(input,17,FOLLOW_2); 

            			newLeafNode(otherlv_1, grammarAccess.getExpressionStmtAccess().getSemicolonKeyword_1());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleExpressionStmt"


    // $ANTLR start "entryRuleStatement"
    // InternalGames.g:1256:1: entryRuleStatement returns [EObject current=null] : iv_ruleStatement= ruleStatement EOF ;
    public final EObject entryRuleStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleStatement = null;


        try {
            // InternalGames.g:1256:50: (iv_ruleStatement= ruleStatement EOF )
            // InternalGames.g:1257:2: iv_ruleStatement= ruleStatement EOF
            {
             newCompositeNode(grammarAccess.getStatementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleStatement=ruleStatement();

            state._fsp--;

             current =iv_ruleStatement; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleStatement"


    // $ANTLR start "ruleStatement"
    // InternalGames.g:1263:1: ruleStatement returns [EObject current=null] : (this_Conditional_0= ruleConditional | this_PrintStmt_1= rulePrintStmt | this_ExpressionStmt_2= ruleExpressionStmt | this_IntVar_3= ruleIntVar | this_Assignment_4= ruleAssignment ) ;
    public final EObject ruleStatement() throws RecognitionException {
        EObject current = null;

        EObject this_Conditional_0 = null;

        EObject this_PrintStmt_1 = null;

        EObject this_ExpressionStmt_2 = null;

        EObject this_IntVar_3 = null;

        EObject this_Assignment_4 = null;



        	enterRule();

        try {
            // InternalGames.g:1269:2: ( (this_Conditional_0= ruleConditional | this_PrintStmt_1= rulePrintStmt | this_ExpressionStmt_2= ruleExpressionStmt | this_IntVar_3= ruleIntVar | this_Assignment_4= ruleAssignment ) )
            // InternalGames.g:1270:2: (this_Conditional_0= ruleConditional | this_PrintStmt_1= rulePrintStmt | this_ExpressionStmt_2= ruleExpressionStmt | this_IntVar_3= ruleIntVar | this_Assignment_4= ruleAssignment )
            {
            // InternalGames.g:1270:2: (this_Conditional_0= ruleConditional | this_PrintStmt_1= rulePrintStmt | this_ExpressionStmt_2= ruleExpressionStmt | this_IntVar_3= ruleIntVar | this_Assignment_4= ruleAssignment )
            int alt16=5;
            alt16 = dfa16.predict(input);
            switch (alt16) {
                case 1 :
                    // InternalGames.g:1271:3: this_Conditional_0= ruleConditional
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getConditionalParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_Conditional_0=ruleConditional();

                    state._fsp--;


                    			current = this_Conditional_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalGames.g:1280:3: this_PrintStmt_1= rulePrintStmt
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getPrintStmtParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_PrintStmt_1=rulePrintStmt();

                    state._fsp--;


                    			current = this_PrintStmt_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalGames.g:1289:3: this_ExpressionStmt_2= ruleExpressionStmt
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getExpressionStmtParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_ExpressionStmt_2=ruleExpressionStmt();

                    state._fsp--;


                    			current = this_ExpressionStmt_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 4 :
                    // InternalGames.g:1298:3: this_IntVar_3= ruleIntVar
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getIntVarParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_IntVar_3=ruleIntVar();

                    state._fsp--;


                    			current = this_IntVar_3;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 5 :
                    // InternalGames.g:1307:3: this_Assignment_4= ruleAssignment
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getAssignmentParserRuleCall_4());
                    		
                    pushFollow(FOLLOW_2);
                    this_Assignment_4=ruleAssignment();

                    state._fsp--;


                    			current = this_Assignment_4;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleStatement"


    // $ANTLR start "entryRulePrintStmt"
    // InternalGames.g:1319:1: entryRulePrintStmt returns [EObject current=null] : iv_rulePrintStmt= rulePrintStmt EOF ;
    public final EObject entryRulePrintStmt() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePrintStmt = null;


        try {
            // InternalGames.g:1319:50: (iv_rulePrintStmt= rulePrintStmt EOF )
            // InternalGames.g:1320:2: iv_rulePrintStmt= rulePrintStmt EOF
            {
             newCompositeNode(grammarAccess.getPrintStmtRule()); 
            pushFollow(FOLLOW_1);
            iv_rulePrintStmt=rulePrintStmt();

            state._fsp--;

             current =iv_rulePrintStmt; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRulePrintStmt"


    // $ANTLR start "rulePrintStmt"
    // InternalGames.g:1326:1: rulePrintStmt returns [EObject current=null] : (otherlv_0= 'print' ( (lv_value_1_0= RULE_STRING ) ) otherlv_2= ';' ) ;
    public final EObject rulePrintStmt() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_value_1_0=null;
        Token otherlv_2=null;


        	enterRule();

        try {
            // InternalGames.g:1332:2: ( (otherlv_0= 'print' ( (lv_value_1_0= RULE_STRING ) ) otherlv_2= ';' ) )
            // InternalGames.g:1333:2: (otherlv_0= 'print' ( (lv_value_1_0= RULE_STRING ) ) otherlv_2= ';' )
            {
            // InternalGames.g:1333:2: (otherlv_0= 'print' ( (lv_value_1_0= RULE_STRING ) ) otherlv_2= ';' )
            // InternalGames.g:1334:3: otherlv_0= 'print' ( (lv_value_1_0= RULE_STRING ) ) otherlv_2= ';'
            {
            otherlv_0=(Token)match(input,38,FOLLOW_35); 

            			newLeafNode(otherlv_0, grammarAccess.getPrintStmtAccess().getPrintKeyword_0());
            		
            // InternalGames.g:1338:3: ( (lv_value_1_0= RULE_STRING ) )
            // InternalGames.g:1339:4: (lv_value_1_0= RULE_STRING )
            {
            // InternalGames.g:1339:4: (lv_value_1_0= RULE_STRING )
            // InternalGames.g:1340:5: lv_value_1_0= RULE_STRING
            {
            lv_value_1_0=(Token)match(input,RULE_STRING,FOLLOW_12); 

            					newLeafNode(lv_value_1_0, grammarAccess.getPrintStmtAccess().getValueSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getPrintStmtRule());
            					}
            					setWithLastConsumed(
            						current,
            						"value",
            						lv_value_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,17,FOLLOW_2); 

            			newLeafNode(otherlv_2, grammarAccess.getPrintStmtAccess().getSemicolonKeyword_2());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "rulePrintStmt"


    // $ANTLR start "entryRuleScript"
    // InternalGames.g:1364:1: entryRuleScript returns [EObject current=null] : iv_ruleScript= ruleScript EOF ;
    public final EObject entryRuleScript() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleScript = null;


        try {
            // InternalGames.g:1364:47: (iv_ruleScript= ruleScript EOF )
            // InternalGames.g:1365:2: iv_ruleScript= ruleScript EOF
            {
             newCompositeNode(grammarAccess.getScriptRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleScript=ruleScript();

            state._fsp--;

             current =iv_ruleScript; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleScript"


    // $ANTLR start "ruleScript"
    // InternalGames.g:1371:1: ruleScript returns [EObject current=null] : (otherlv_0= 'script' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_turns_3_0= ruleTurns ) )* otherlv_4= '}' ) ;
    public final EObject ruleScript() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        EObject lv_turns_3_0 = null;



        	enterRule();

        try {
            // InternalGames.g:1377:2: ( (otherlv_0= 'script' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_turns_3_0= ruleTurns ) )* otherlv_4= '}' ) )
            // InternalGames.g:1378:2: (otherlv_0= 'script' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_turns_3_0= ruleTurns ) )* otherlv_4= '}' )
            {
            // InternalGames.g:1378:2: (otherlv_0= 'script' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_turns_3_0= ruleTurns ) )* otherlv_4= '}' )
            // InternalGames.g:1379:3: otherlv_0= 'script' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_turns_3_0= ruleTurns ) )* otherlv_4= '}'
            {
            otherlv_0=(Token)match(input,15,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getScriptAccess().getScriptKeyword_0());
            		
            // InternalGames.g:1383:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalGames.g:1384:4: (lv_name_1_0= RULE_ID )
            {
            // InternalGames.g:1384:4: (lv_name_1_0= RULE_ID )
            // InternalGames.g:1385:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_7); 

            					newLeafNode(lv_name_1_0, grammarAccess.getScriptAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getScriptRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_36); 

            			newLeafNode(otherlv_2, grammarAccess.getScriptAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalGames.g:1405:3: ( (lv_turns_3_0= ruleTurns ) )*
            loop17:
            do {
                int alt17=2;
                int LA17_0 = input.LA(1);

                if ( (LA17_0==39) ) {
                    alt17=1;
                }


                switch (alt17) {
            	case 1 :
            	    // InternalGames.g:1406:4: (lv_turns_3_0= ruleTurns )
            	    {
            	    // InternalGames.g:1406:4: (lv_turns_3_0= ruleTurns )
            	    // InternalGames.g:1407:5: lv_turns_3_0= ruleTurns
            	    {

            	    					newCompositeNode(grammarAccess.getScriptAccess().getTurnsTurnsParserRuleCall_3_0());
            	    				
            	    pushFollow(FOLLOW_36);
            	    lv_turns_3_0=ruleTurns();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getScriptRule());
            	    					}
            	    					add(
            	    						current,
            	    						"turns",
            	    						lv_turns_3_0,
            	    						"org.example.games.Games.Turns");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop17;
                }
            } while (true);

            otherlv_4=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_4, grammarAccess.getScriptAccess().getRightCurlyBracketKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleScript"


    // $ANTLR start "entryRuleTurns"
    // InternalGames.g:1432:1: entryRuleTurns returns [EObject current=null] : iv_ruleTurns= ruleTurns EOF ;
    public final EObject entryRuleTurns() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTurns = null;


        try {
            // InternalGames.g:1432:46: (iv_ruleTurns= ruleTurns EOF )
            // InternalGames.g:1433:2: iv_ruleTurns= ruleTurns EOF
            {
             newCompositeNode(grammarAccess.getTurnsRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTurns=ruleTurns();

            state._fsp--;

             current =iv_ruleTurns; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleTurns"


    // $ANTLR start "ruleTurns"
    // InternalGames.g:1439:1: ruleTurns returns [EObject current=null] : (otherlv_0= 'turn' ( (lv_index_1_0= RULE_INT ) ) otherlv_2= ':' ( (otherlv_3= RULE_ID ) ) ( (otherlv_4= RULE_ID ) ) otherlv_5= ';' ) ;
    public final EObject ruleTurns() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_index_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;


        	enterRule();

        try {
            // InternalGames.g:1445:2: ( (otherlv_0= 'turn' ( (lv_index_1_0= RULE_INT ) ) otherlv_2= ':' ( (otherlv_3= RULE_ID ) ) ( (otherlv_4= RULE_ID ) ) otherlv_5= ';' ) )
            // InternalGames.g:1446:2: (otherlv_0= 'turn' ( (lv_index_1_0= RULE_INT ) ) otherlv_2= ':' ( (otherlv_3= RULE_ID ) ) ( (otherlv_4= RULE_ID ) ) otherlv_5= ';' )
            {
            // InternalGames.g:1446:2: (otherlv_0= 'turn' ( (lv_index_1_0= RULE_INT ) ) otherlv_2= ':' ( (otherlv_3= RULE_ID ) ) ( (otherlv_4= RULE_ID ) ) otherlv_5= ';' )
            // InternalGames.g:1447:3: otherlv_0= 'turn' ( (lv_index_1_0= RULE_INT ) ) otherlv_2= ':' ( (otherlv_3= RULE_ID ) ) ( (otherlv_4= RULE_ID ) ) otherlv_5= ';'
            {
            otherlv_0=(Token)match(input,39,FOLLOW_18); 

            			newLeafNode(otherlv_0, grammarAccess.getTurnsAccess().getTurnKeyword_0());
            		
            // InternalGames.g:1451:3: ( (lv_index_1_0= RULE_INT ) )
            // InternalGames.g:1452:4: (lv_index_1_0= RULE_INT )
            {
            // InternalGames.g:1452:4: (lv_index_1_0= RULE_INT )
            // InternalGames.g:1453:5: lv_index_1_0= RULE_INT
            {
            lv_index_1_0=(Token)match(input,RULE_INT,FOLLOW_24); 

            					newLeafNode(lv_index_1_0, grammarAccess.getTurnsAccess().getIndexINTTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTurnsRule());
            					}
            					setWithLastConsumed(
            						current,
            						"index",
            						lv_index_1_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_2=(Token)match(input,28,FOLLOW_6); 

            			newLeafNode(otherlv_2, grammarAccess.getTurnsAccess().getColonKeyword_2());
            		
            // InternalGames.g:1473:3: ( (otherlv_3= RULE_ID ) )
            // InternalGames.g:1474:4: (otherlv_3= RULE_ID )
            {
            // InternalGames.g:1474:4: (otherlv_3= RULE_ID )
            // InternalGames.g:1475:5: otherlv_3= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTurnsRule());
            					}
            				
            otherlv_3=(Token)match(input,RULE_ID,FOLLOW_6); 

            					newLeafNode(otherlv_3, grammarAccess.getTurnsAccess().getPlayerPlayerCrossReference_3_0());
            				

            }


            }

            // InternalGames.g:1486:3: ( (otherlv_4= RULE_ID ) )
            // InternalGames.g:1487:4: (otherlv_4= RULE_ID )
            {
            // InternalGames.g:1487:4: (otherlv_4= RULE_ID )
            // InternalGames.g:1488:5: otherlv_4= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTurnsRule());
            					}
            				
            otherlv_4=(Token)match(input,RULE_ID,FOLLOW_12); 

            					newLeafNode(otherlv_4, grammarAccess.getTurnsAccess().getDecisionDecisionCrossReference_4_0());
            				

            }


            }

            otherlv_5=(Token)match(input,17,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getTurnsAccess().getSemicolonKeyword_5());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTurns"


    // $ANTLR start "entryRuleConditional"
    // InternalGames.g:1507:1: entryRuleConditional returns [EObject current=null] : iv_ruleConditional= ruleConditional EOF ;
    public final EObject entryRuleConditional() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleConditional = null;


        try {
            // InternalGames.g:1507:52: (iv_ruleConditional= ruleConditional EOF )
            // InternalGames.g:1508:2: iv_ruleConditional= ruleConditional EOF
            {
             newCompositeNode(grammarAccess.getConditionalRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleConditional=ruleConditional();

            state._fsp--;

             current =iv_ruleConditional; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleConditional"


    // $ANTLR start "ruleConditional"
    // InternalGames.g:1514:1: ruleConditional returns [EObject current=null] : (otherlv_0= 'if' otherlv_1= '(' ( (lv_condition_2_0= ruleExpression ) ) otherlv_3= ')' ( (lv_thenBlock_4_0= ruleBlock ) ) (otherlv_5= 'elif' otherlv_6= '(' ( (lv_elifConditions_7_0= ruleExpression ) ) otherlv_8= ')' ( (lv_elifBlocks_9_0= ruleBlock ) ) )* (otherlv_10= 'else' ( (lv_elseBlock_11_0= ruleBlock ) ) )? ) ;
    public final EObject ruleConditional() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token otherlv_8=null;
        Token otherlv_10=null;
        EObject lv_condition_2_0 = null;

        EObject lv_thenBlock_4_0 = null;

        EObject lv_elifConditions_7_0 = null;

        EObject lv_elifBlocks_9_0 = null;

        EObject lv_elseBlock_11_0 = null;



        	enterRule();

        try {
            // InternalGames.g:1520:2: ( (otherlv_0= 'if' otherlv_1= '(' ( (lv_condition_2_0= ruleExpression ) ) otherlv_3= ')' ( (lv_thenBlock_4_0= ruleBlock ) ) (otherlv_5= 'elif' otherlv_6= '(' ( (lv_elifConditions_7_0= ruleExpression ) ) otherlv_8= ')' ( (lv_elifBlocks_9_0= ruleBlock ) ) )* (otherlv_10= 'else' ( (lv_elseBlock_11_0= ruleBlock ) ) )? ) )
            // InternalGames.g:1521:2: (otherlv_0= 'if' otherlv_1= '(' ( (lv_condition_2_0= ruleExpression ) ) otherlv_3= ')' ( (lv_thenBlock_4_0= ruleBlock ) ) (otherlv_5= 'elif' otherlv_6= '(' ( (lv_elifConditions_7_0= ruleExpression ) ) otherlv_8= ')' ( (lv_elifBlocks_9_0= ruleBlock ) ) )* (otherlv_10= 'else' ( (lv_elseBlock_11_0= ruleBlock ) ) )? )
            {
            // InternalGames.g:1521:2: (otherlv_0= 'if' otherlv_1= '(' ( (lv_condition_2_0= ruleExpression ) ) otherlv_3= ')' ( (lv_thenBlock_4_0= ruleBlock ) ) (otherlv_5= 'elif' otherlv_6= '(' ( (lv_elifConditions_7_0= ruleExpression ) ) otherlv_8= ')' ( (lv_elifBlocks_9_0= ruleBlock ) ) )* (otherlv_10= 'else' ( (lv_elseBlock_11_0= ruleBlock ) ) )? )
            // InternalGames.g:1522:3: otherlv_0= 'if' otherlv_1= '(' ( (lv_condition_2_0= ruleExpression ) ) otherlv_3= ')' ( (lv_thenBlock_4_0= ruleBlock ) ) (otherlv_5= 'elif' otherlv_6= '(' ( (lv_elifConditions_7_0= ruleExpression ) ) otherlv_8= ')' ( (lv_elifBlocks_9_0= ruleBlock ) ) )* (otherlv_10= 'else' ( (lv_elseBlock_11_0= ruleBlock ) ) )?
            {
            otherlv_0=(Token)match(input,40,FOLLOW_26); 

            			newLeafNode(otherlv_0, grammarAccess.getConditionalAccess().getIfKeyword_0());
            		
            otherlv_1=(Token)match(input,32,FOLLOW_16); 

            			newLeafNode(otherlv_1, grammarAccess.getConditionalAccess().getLeftParenthesisKeyword_1());
            		
            // InternalGames.g:1530:3: ( (lv_condition_2_0= ruleExpression ) )
            // InternalGames.g:1531:4: (lv_condition_2_0= ruleExpression )
            {
            // InternalGames.g:1531:4: (lv_condition_2_0= ruleExpression )
            // InternalGames.g:1532:5: lv_condition_2_0= ruleExpression
            {

            					newCompositeNode(grammarAccess.getConditionalAccess().getConditionExpressionParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_28);
            lv_condition_2_0=ruleExpression();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getConditionalRule());
            					}
            					set(
            						current,
            						"condition",
            						lv_condition_2_0,
            						"org.example.games.Games.Expression");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_3=(Token)match(input,34,FOLLOW_7); 

            			newLeafNode(otherlv_3, grammarAccess.getConditionalAccess().getRightParenthesisKeyword_3());
            		
            // InternalGames.g:1553:3: ( (lv_thenBlock_4_0= ruleBlock ) )
            // InternalGames.g:1554:4: (lv_thenBlock_4_0= ruleBlock )
            {
            // InternalGames.g:1554:4: (lv_thenBlock_4_0= ruleBlock )
            // InternalGames.g:1555:5: lv_thenBlock_4_0= ruleBlock
            {

            					newCompositeNode(grammarAccess.getConditionalAccess().getThenBlockBlockParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_37);
            lv_thenBlock_4_0=ruleBlock();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getConditionalRule());
            					}
            					set(
            						current,
            						"thenBlock",
            						lv_thenBlock_4_0,
            						"org.example.games.Games.Block");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalGames.g:1572:3: (otherlv_5= 'elif' otherlv_6= '(' ( (lv_elifConditions_7_0= ruleExpression ) ) otherlv_8= ')' ( (lv_elifBlocks_9_0= ruleBlock ) ) )*
            loop18:
            do {
                int alt18=2;
                int LA18_0 = input.LA(1);

                if ( (LA18_0==41) ) {
                    alt18=1;
                }


                switch (alt18) {
            	case 1 :
            	    // InternalGames.g:1573:4: otherlv_5= 'elif' otherlv_6= '(' ( (lv_elifConditions_7_0= ruleExpression ) ) otherlv_8= ')' ( (lv_elifBlocks_9_0= ruleBlock ) )
            	    {
            	    otherlv_5=(Token)match(input,41,FOLLOW_26); 

            	    				newLeafNode(otherlv_5, grammarAccess.getConditionalAccess().getElifKeyword_5_0());
            	    			
            	    otherlv_6=(Token)match(input,32,FOLLOW_16); 

            	    				newLeafNode(otherlv_6, grammarAccess.getConditionalAccess().getLeftParenthesisKeyword_5_1());
            	    			
            	    // InternalGames.g:1581:4: ( (lv_elifConditions_7_0= ruleExpression ) )
            	    // InternalGames.g:1582:5: (lv_elifConditions_7_0= ruleExpression )
            	    {
            	    // InternalGames.g:1582:5: (lv_elifConditions_7_0= ruleExpression )
            	    // InternalGames.g:1583:6: lv_elifConditions_7_0= ruleExpression
            	    {

            	    						newCompositeNode(grammarAccess.getConditionalAccess().getElifConditionsExpressionParserRuleCall_5_2_0());
            	    					
            	    pushFollow(FOLLOW_28);
            	    lv_elifConditions_7_0=ruleExpression();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getConditionalRule());
            	    						}
            	    						add(
            	    							current,
            	    							"elifConditions",
            	    							lv_elifConditions_7_0,
            	    							"org.example.games.Games.Expression");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }

            	    otherlv_8=(Token)match(input,34,FOLLOW_7); 

            	    				newLeafNode(otherlv_8, grammarAccess.getConditionalAccess().getRightParenthesisKeyword_5_3());
            	    			
            	    // InternalGames.g:1604:4: ( (lv_elifBlocks_9_0= ruleBlock ) )
            	    // InternalGames.g:1605:5: (lv_elifBlocks_9_0= ruleBlock )
            	    {
            	    // InternalGames.g:1605:5: (lv_elifBlocks_9_0= ruleBlock )
            	    // InternalGames.g:1606:6: lv_elifBlocks_9_0= ruleBlock
            	    {

            	    						newCompositeNode(grammarAccess.getConditionalAccess().getElifBlocksBlockParserRuleCall_5_4_0());
            	    					
            	    pushFollow(FOLLOW_37);
            	    lv_elifBlocks_9_0=ruleBlock();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getConditionalRule());
            	    						}
            	    						add(
            	    							current,
            	    							"elifBlocks",
            	    							lv_elifBlocks_9_0,
            	    							"org.example.games.Games.Block");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop18;
                }
            } while (true);

            // InternalGames.g:1624:3: (otherlv_10= 'else' ( (lv_elseBlock_11_0= ruleBlock ) ) )?
            int alt19=2;
            int LA19_0 = input.LA(1);

            if ( (LA19_0==42) ) {
                alt19=1;
            }
            switch (alt19) {
                case 1 :
                    // InternalGames.g:1625:4: otherlv_10= 'else' ( (lv_elseBlock_11_0= ruleBlock ) )
                    {
                    otherlv_10=(Token)match(input,42,FOLLOW_7); 

                    				newLeafNode(otherlv_10, grammarAccess.getConditionalAccess().getElseKeyword_6_0());
                    			
                    // InternalGames.g:1629:4: ( (lv_elseBlock_11_0= ruleBlock ) )
                    // InternalGames.g:1630:5: (lv_elseBlock_11_0= ruleBlock )
                    {
                    // InternalGames.g:1630:5: (lv_elseBlock_11_0= ruleBlock )
                    // InternalGames.g:1631:6: lv_elseBlock_11_0= ruleBlock
                    {

                    						newCompositeNode(grammarAccess.getConditionalAccess().getElseBlockBlockParserRuleCall_6_1_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_elseBlock_11_0=ruleBlock();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getConditionalRule());
                    						}
                    						set(
                    							current,
                    							"elseBlock",
                    							lv_elseBlock_11_0,
                    							"org.example.games.Games.Block");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleConditional"


    // $ANTLR start "entryRuleLValue"
    // InternalGames.g:1653:1: entryRuleLValue returns [EObject current=null] : iv_ruleLValue= ruleLValue EOF ;
    public final EObject entryRuleLValue() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLValue = null;


        try {
            // InternalGames.g:1653:47: (iv_ruleLValue= ruleLValue EOF )
            // InternalGames.g:1654:2: iv_ruleLValue= ruleLValue EOF
            {
             newCompositeNode(grammarAccess.getLValueRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleLValue=ruleLValue();

            state._fsp--;

             current =iv_ruleLValue; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleLValue"


    // $ANTLR start "ruleLValue"
    // InternalGames.g:1660:1: ruleLValue returns [EObject current=null] : ( ( () ( (otherlv_1= RULE_ID ) ) otherlv_2= '.' otherlv_3= 'health' ) | ( () ( (otherlv_5= RULE_ID ) ) otherlv_6= '.' ( (otherlv_7= RULE_ID ) ) ) | ( () ( (otherlv_9= RULE_ID ) ) ) ) ;
    public final EObject ruleLValue() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Token otherlv_9=null;


        	enterRule();

        try {
            // InternalGames.g:1666:2: ( ( ( () ( (otherlv_1= RULE_ID ) ) otherlv_2= '.' otherlv_3= 'health' ) | ( () ( (otherlv_5= RULE_ID ) ) otherlv_6= '.' ( (otherlv_7= RULE_ID ) ) ) | ( () ( (otherlv_9= RULE_ID ) ) ) ) )
            // InternalGames.g:1667:2: ( ( () ( (otherlv_1= RULE_ID ) ) otherlv_2= '.' otherlv_3= 'health' ) | ( () ( (otherlv_5= RULE_ID ) ) otherlv_6= '.' ( (otherlv_7= RULE_ID ) ) ) | ( () ( (otherlv_9= RULE_ID ) ) ) )
            {
            // InternalGames.g:1667:2: ( ( () ( (otherlv_1= RULE_ID ) ) otherlv_2= '.' otherlv_3= 'health' ) | ( () ( (otherlv_5= RULE_ID ) ) otherlv_6= '.' ( (otherlv_7= RULE_ID ) ) ) | ( () ( (otherlv_9= RULE_ID ) ) ) )
            int alt20=3;
            int LA20_0 = input.LA(1);

            if ( (LA20_0==RULE_ID) ) {
                int LA20_1 = input.LA(2);

                if ( (LA20_1==43) ) {
                    int LA20_2 = input.LA(3);

                    if ( (LA20_2==23) ) {
                        alt20=1;
                    }
                    else if ( (LA20_2==RULE_ID) ) {
                        alt20=2;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 20, 2, input);

                        throw nvae;
                    }
                }
                else if ( (LA20_1==EOF||LA20_1==17||LA20_1==19||LA20_1==34||(LA20_1>=44 && LA20_1<=53)) ) {
                    alt20=3;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 20, 1, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 20, 0, input);

                throw nvae;
            }
            switch (alt20) {
                case 1 :
                    // InternalGames.g:1668:3: ( () ( (otherlv_1= RULE_ID ) ) otherlv_2= '.' otherlv_3= 'health' )
                    {
                    // InternalGames.g:1668:3: ( () ( (otherlv_1= RULE_ID ) ) otherlv_2= '.' otherlv_3= 'health' )
                    // InternalGames.g:1669:4: () ( (otherlv_1= RULE_ID ) ) otherlv_2= '.' otherlv_3= 'health'
                    {
                    // InternalGames.g:1669:4: ()
                    // InternalGames.g:1670:5: 
                    {

                    					current = forceCreateModelElement(
                    						grammarAccess.getLValueAccess().getPlayerHealthLValueAction_0_0(),
                    						current);
                    				

                    }

                    // InternalGames.g:1676:4: ( (otherlv_1= RULE_ID ) )
                    // InternalGames.g:1677:5: (otherlv_1= RULE_ID )
                    {
                    // InternalGames.g:1677:5: (otherlv_1= RULE_ID )
                    // InternalGames.g:1678:6: otherlv_1= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getLValueRule());
                    						}
                    					
                    otherlv_1=(Token)match(input,RULE_ID,FOLLOW_38); 

                    						newLeafNode(otherlv_1, grammarAccess.getLValueAccess().getPlayerPlayerCrossReference_0_1_0());
                    					

                    }


                    }

                    otherlv_2=(Token)match(input,43,FOLLOW_39); 

                    				newLeafNode(otherlv_2, grammarAccess.getLValueAccess().getFullStopKeyword_0_2());
                    			
                    otherlv_3=(Token)match(input,23,FOLLOW_2); 

                    				newLeafNode(otherlv_3, grammarAccess.getLValueAccess().getHealthKeyword_0_3());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalGames.g:1699:3: ( () ( (otherlv_5= RULE_ID ) ) otherlv_6= '.' ( (otherlv_7= RULE_ID ) ) )
                    {
                    // InternalGames.g:1699:3: ( () ( (otherlv_5= RULE_ID ) ) otherlv_6= '.' ( (otherlv_7= RULE_ID ) ) )
                    // InternalGames.g:1700:4: () ( (otherlv_5= RULE_ID ) ) otherlv_6= '.' ( (otherlv_7= RULE_ID ) )
                    {
                    // InternalGames.g:1700:4: ()
                    // InternalGames.g:1701:5: 
                    {

                    					current = forceCreateModelElement(
                    						grammarAccess.getLValueAccess().getPlayerVarLValueAction_1_0(),
                    						current);
                    				

                    }

                    // InternalGames.g:1707:4: ( (otherlv_5= RULE_ID ) )
                    // InternalGames.g:1708:5: (otherlv_5= RULE_ID )
                    {
                    // InternalGames.g:1708:5: (otherlv_5= RULE_ID )
                    // InternalGames.g:1709:6: otherlv_5= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getLValueRule());
                    						}
                    					
                    otherlv_5=(Token)match(input,RULE_ID,FOLLOW_38); 

                    						newLeafNode(otherlv_5, grammarAccess.getLValueAccess().getPlayerPlayerCrossReference_1_1_0());
                    					

                    }


                    }

                    otherlv_6=(Token)match(input,43,FOLLOW_6); 

                    				newLeafNode(otherlv_6, grammarAccess.getLValueAccess().getFullStopKeyword_1_2());
                    			
                    // InternalGames.g:1724:4: ( (otherlv_7= RULE_ID ) )
                    // InternalGames.g:1725:5: (otherlv_7= RULE_ID )
                    {
                    // InternalGames.g:1725:5: (otherlv_7= RULE_ID )
                    // InternalGames.g:1726:6: otherlv_7= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getLValueRule());
                    						}
                    					
                    otherlv_7=(Token)match(input,RULE_ID,FOLLOW_2); 

                    						newLeafNode(otherlv_7, grammarAccess.getLValueAccess().getVarNameIntVarCrossReference_1_3_0());
                    					

                    }


                    }


                    }


                    }
                    break;
                case 3 :
                    // InternalGames.g:1739:3: ( () ( (otherlv_9= RULE_ID ) ) )
                    {
                    // InternalGames.g:1739:3: ( () ( (otherlv_9= RULE_ID ) ) )
                    // InternalGames.g:1740:4: () ( (otherlv_9= RULE_ID ) )
                    {
                    // InternalGames.g:1740:4: ()
                    // InternalGames.g:1741:5: 
                    {

                    					current = forceCreateModelElement(
                    						grammarAccess.getLValueAccess().getVarLValueAction_2_0(),
                    						current);
                    				

                    }

                    // InternalGames.g:1747:4: ( (otherlv_9= RULE_ID ) )
                    // InternalGames.g:1748:5: (otherlv_9= RULE_ID )
                    {
                    // InternalGames.g:1748:5: (otherlv_9= RULE_ID )
                    // InternalGames.g:1749:6: otherlv_9= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getLValueRule());
                    						}
                    					
                    otherlv_9=(Token)match(input,RULE_ID,FOLLOW_2); 

                    						newLeafNode(otherlv_9, grammarAccess.getLValueAccess().getVarNameIntVarCrossReference_2_1_0());
                    					

                    }


                    }


                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleLValue"


    // $ANTLR start "entryRuleExpression"
    // InternalGames.g:1765:1: entryRuleExpression returns [EObject current=null] : iv_ruleExpression= ruleExpression EOF ;
    public final EObject entryRuleExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleExpression = null;


        try {
            // InternalGames.g:1765:51: (iv_ruleExpression= ruleExpression EOF )
            // InternalGames.g:1766:2: iv_ruleExpression= ruleExpression EOF
            {
             newCompositeNode(grammarAccess.getExpressionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleExpression=ruleExpression();

            state._fsp--;

             current =iv_ruleExpression; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleExpression"


    // $ANTLR start "ruleExpression"
    // InternalGames.g:1772:1: ruleExpression returns [EObject current=null] : this_OrExpression_0= ruleOrExpression ;
    public final EObject ruleExpression() throws RecognitionException {
        EObject current = null;

        EObject this_OrExpression_0 = null;



        	enterRule();

        try {
            // InternalGames.g:1778:2: (this_OrExpression_0= ruleOrExpression )
            // InternalGames.g:1779:2: this_OrExpression_0= ruleOrExpression
            {

            		newCompositeNode(grammarAccess.getExpressionAccess().getOrExpressionParserRuleCall());
            	
            pushFollow(FOLLOW_2);
            this_OrExpression_0=ruleOrExpression();

            state._fsp--;


            		current = this_OrExpression_0;
            		afterParserOrEnumRuleCall();
            	

            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleExpression"


    // $ANTLR start "entryRuleOrExpression"
    // InternalGames.g:1790:1: entryRuleOrExpression returns [EObject current=null] : iv_ruleOrExpression= ruleOrExpression EOF ;
    public final EObject entryRuleOrExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleOrExpression = null;


        try {
            // InternalGames.g:1790:53: (iv_ruleOrExpression= ruleOrExpression EOF )
            // InternalGames.g:1791:2: iv_ruleOrExpression= ruleOrExpression EOF
            {
             newCompositeNode(grammarAccess.getOrExpressionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleOrExpression=ruleOrExpression();

            state._fsp--;

             current =iv_ruleOrExpression; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleOrExpression"


    // $ANTLR start "ruleOrExpression"
    // InternalGames.g:1797:1: ruleOrExpression returns [EObject current=null] : (this_AndExpression_0= ruleAndExpression ( () otherlv_2= 'or' ( (lv_right_3_0= ruleAndExpression ) ) )* ) ;
    public final EObject ruleOrExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        EObject this_AndExpression_0 = null;

        EObject lv_right_3_0 = null;



        	enterRule();

        try {
            // InternalGames.g:1803:2: ( (this_AndExpression_0= ruleAndExpression ( () otherlv_2= 'or' ( (lv_right_3_0= ruleAndExpression ) ) )* ) )
            // InternalGames.g:1804:2: (this_AndExpression_0= ruleAndExpression ( () otherlv_2= 'or' ( (lv_right_3_0= ruleAndExpression ) ) )* )
            {
            // InternalGames.g:1804:2: (this_AndExpression_0= ruleAndExpression ( () otherlv_2= 'or' ( (lv_right_3_0= ruleAndExpression ) ) )* )
            // InternalGames.g:1805:3: this_AndExpression_0= ruleAndExpression ( () otherlv_2= 'or' ( (lv_right_3_0= ruleAndExpression ) ) )*
            {

            			newCompositeNode(grammarAccess.getOrExpressionAccess().getAndExpressionParserRuleCall_0());
            		
            pushFollow(FOLLOW_40);
            this_AndExpression_0=ruleAndExpression();

            state._fsp--;


            			current = this_AndExpression_0;
            			afterParserOrEnumRuleCall();
            		
            // InternalGames.g:1813:3: ( () otherlv_2= 'or' ( (lv_right_3_0= ruleAndExpression ) ) )*
            loop21:
            do {
                int alt21=2;
                int LA21_0 = input.LA(1);

                if ( (LA21_0==44) ) {
                    alt21=1;
                }


                switch (alt21) {
            	case 1 :
            	    // InternalGames.g:1814:4: () otherlv_2= 'or' ( (lv_right_3_0= ruleAndExpression ) )
            	    {
            	    // InternalGames.g:1814:4: ()
            	    // InternalGames.g:1815:5: 
            	    {

            	    					current = forceCreateModelElementAndSet(
            	    						grammarAccess.getOrExpressionAccess().getOrExpressionLeftAction_1_0(),
            	    						current);
            	    				

            	    }

            	    otherlv_2=(Token)match(input,44,FOLLOW_16); 

            	    				newLeafNode(otherlv_2, grammarAccess.getOrExpressionAccess().getOrKeyword_1_1());
            	    			
            	    // InternalGames.g:1825:4: ( (lv_right_3_0= ruleAndExpression ) )
            	    // InternalGames.g:1826:5: (lv_right_3_0= ruleAndExpression )
            	    {
            	    // InternalGames.g:1826:5: (lv_right_3_0= ruleAndExpression )
            	    // InternalGames.g:1827:6: lv_right_3_0= ruleAndExpression
            	    {

            	    						newCompositeNode(grammarAccess.getOrExpressionAccess().getRightAndExpressionParserRuleCall_1_2_0());
            	    					
            	    pushFollow(FOLLOW_40);
            	    lv_right_3_0=ruleAndExpression();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getOrExpressionRule());
            	    						}
            	    						set(
            	    							current,
            	    							"right",
            	    							lv_right_3_0,
            	    							"org.example.games.Games.AndExpression");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop21;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleOrExpression"


    // $ANTLR start "entryRuleAndExpression"
    // InternalGames.g:1849:1: entryRuleAndExpression returns [EObject current=null] : iv_ruleAndExpression= ruleAndExpression EOF ;
    public final EObject entryRuleAndExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAndExpression = null;


        try {
            // InternalGames.g:1849:54: (iv_ruleAndExpression= ruleAndExpression EOF )
            // InternalGames.g:1850:2: iv_ruleAndExpression= ruleAndExpression EOF
            {
             newCompositeNode(grammarAccess.getAndExpressionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAndExpression=ruleAndExpression();

            state._fsp--;

             current =iv_ruleAndExpression; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAndExpression"


    // $ANTLR start "ruleAndExpression"
    // InternalGames.g:1856:1: ruleAndExpression returns [EObject current=null] : (this_ComparisonExpression_0= ruleComparisonExpression ( () otherlv_2= 'and' ( (lv_right_3_0= ruleComparisonExpression ) ) )* ) ;
    public final EObject ruleAndExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        EObject this_ComparisonExpression_0 = null;

        EObject lv_right_3_0 = null;



        	enterRule();

        try {
            // InternalGames.g:1862:2: ( (this_ComparisonExpression_0= ruleComparisonExpression ( () otherlv_2= 'and' ( (lv_right_3_0= ruleComparisonExpression ) ) )* ) )
            // InternalGames.g:1863:2: (this_ComparisonExpression_0= ruleComparisonExpression ( () otherlv_2= 'and' ( (lv_right_3_0= ruleComparisonExpression ) ) )* )
            {
            // InternalGames.g:1863:2: (this_ComparisonExpression_0= ruleComparisonExpression ( () otherlv_2= 'and' ( (lv_right_3_0= ruleComparisonExpression ) ) )* )
            // InternalGames.g:1864:3: this_ComparisonExpression_0= ruleComparisonExpression ( () otherlv_2= 'and' ( (lv_right_3_0= ruleComparisonExpression ) ) )*
            {

            			newCompositeNode(grammarAccess.getAndExpressionAccess().getComparisonExpressionParserRuleCall_0());
            		
            pushFollow(FOLLOW_41);
            this_ComparisonExpression_0=ruleComparisonExpression();

            state._fsp--;


            			current = this_ComparisonExpression_0;
            			afterParserOrEnumRuleCall();
            		
            // InternalGames.g:1872:3: ( () otherlv_2= 'and' ( (lv_right_3_0= ruleComparisonExpression ) ) )*
            loop22:
            do {
                int alt22=2;
                int LA22_0 = input.LA(1);

                if ( (LA22_0==45) ) {
                    alt22=1;
                }


                switch (alt22) {
            	case 1 :
            	    // InternalGames.g:1873:4: () otherlv_2= 'and' ( (lv_right_3_0= ruleComparisonExpression ) )
            	    {
            	    // InternalGames.g:1873:4: ()
            	    // InternalGames.g:1874:5: 
            	    {

            	    					current = forceCreateModelElementAndSet(
            	    						grammarAccess.getAndExpressionAccess().getAndExpressionLeftAction_1_0(),
            	    						current);
            	    				

            	    }

            	    otherlv_2=(Token)match(input,45,FOLLOW_16); 

            	    				newLeafNode(otherlv_2, grammarAccess.getAndExpressionAccess().getAndKeyword_1_1());
            	    			
            	    // InternalGames.g:1884:4: ( (lv_right_3_0= ruleComparisonExpression ) )
            	    // InternalGames.g:1885:5: (lv_right_3_0= ruleComparisonExpression )
            	    {
            	    // InternalGames.g:1885:5: (lv_right_3_0= ruleComparisonExpression )
            	    // InternalGames.g:1886:6: lv_right_3_0= ruleComparisonExpression
            	    {

            	    						newCompositeNode(grammarAccess.getAndExpressionAccess().getRightComparisonExpressionParserRuleCall_1_2_0());
            	    					
            	    pushFollow(FOLLOW_41);
            	    lv_right_3_0=ruleComparisonExpression();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getAndExpressionRule());
            	    						}
            	    						set(
            	    							current,
            	    							"right",
            	    							lv_right_3_0,
            	    							"org.example.games.Games.ComparisonExpression");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop22;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAndExpression"


    // $ANTLR start "entryRuleComparisonExpression"
    // InternalGames.g:1908:1: entryRuleComparisonExpression returns [EObject current=null] : iv_ruleComparisonExpression= ruleComparisonExpression EOF ;
    public final EObject entryRuleComparisonExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleComparisonExpression = null;


        try {
            // InternalGames.g:1908:61: (iv_ruleComparisonExpression= ruleComparisonExpression EOF )
            // InternalGames.g:1909:2: iv_ruleComparisonExpression= ruleComparisonExpression EOF
            {
             newCompositeNode(grammarAccess.getComparisonExpressionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleComparisonExpression=ruleComparisonExpression();

            state._fsp--;

             current =iv_ruleComparisonExpression; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleComparisonExpression"


    // $ANTLR start "ruleComparisonExpression"
    // InternalGames.g:1915:1: ruleComparisonExpression returns [EObject current=null] : (this_Addition_0= ruleAddition ( () ( ( (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '<' | lv_op_2_4= '>' ) ) ) ( (lv_right_3_0= ruleAddition ) ) )* ) ;
    public final EObject ruleComparisonExpression() throws RecognitionException {
        EObject current = null;

        Token lv_op_2_1=null;
        Token lv_op_2_2=null;
        Token lv_op_2_3=null;
        Token lv_op_2_4=null;
        EObject this_Addition_0 = null;

        EObject lv_right_3_0 = null;



        	enterRule();

        try {
            // InternalGames.g:1921:2: ( (this_Addition_0= ruleAddition ( () ( ( (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '<' | lv_op_2_4= '>' ) ) ) ( (lv_right_3_0= ruleAddition ) ) )* ) )
            // InternalGames.g:1922:2: (this_Addition_0= ruleAddition ( () ( ( (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '<' | lv_op_2_4= '>' ) ) ) ( (lv_right_3_0= ruleAddition ) ) )* )
            {
            // InternalGames.g:1922:2: (this_Addition_0= ruleAddition ( () ( ( (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '<' | lv_op_2_4= '>' ) ) ) ( (lv_right_3_0= ruleAddition ) ) )* )
            // InternalGames.g:1923:3: this_Addition_0= ruleAddition ( () ( ( (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '<' | lv_op_2_4= '>' ) ) ) ( (lv_right_3_0= ruleAddition ) ) )*
            {

            			newCompositeNode(grammarAccess.getComparisonExpressionAccess().getAdditionParserRuleCall_0());
            		
            pushFollow(FOLLOW_42);
            this_Addition_0=ruleAddition();

            state._fsp--;


            			current = this_Addition_0;
            			afterParserOrEnumRuleCall();
            		
            // InternalGames.g:1931:3: ( () ( ( (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '<' | lv_op_2_4= '>' ) ) ) ( (lv_right_3_0= ruleAddition ) ) )*
            loop24:
            do {
                int alt24=2;
                int LA24_0 = input.LA(1);

                if ( ((LA24_0>=46 && LA24_0<=49)) ) {
                    alt24=1;
                }


                switch (alt24) {
            	case 1 :
            	    // InternalGames.g:1932:4: () ( ( (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '<' | lv_op_2_4= '>' ) ) ) ( (lv_right_3_0= ruleAddition ) )
            	    {
            	    // InternalGames.g:1932:4: ()
            	    // InternalGames.g:1933:5: 
            	    {

            	    					current = forceCreateModelElementAndSet(
            	    						grammarAccess.getComparisonExpressionAccess().getComparisonLeftAction_1_0(),
            	    						current);
            	    				

            	    }

            	    // InternalGames.g:1939:4: ( ( (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '<' | lv_op_2_4= '>' ) ) )
            	    // InternalGames.g:1940:5: ( (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '<' | lv_op_2_4= '>' ) )
            	    {
            	    // InternalGames.g:1940:5: ( (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '<' | lv_op_2_4= '>' ) )
            	    // InternalGames.g:1941:6: (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '<' | lv_op_2_4= '>' )
            	    {
            	    // InternalGames.g:1941:6: (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '<' | lv_op_2_4= '>' )
            	    int alt23=4;
            	    switch ( input.LA(1) ) {
            	    case 46:
            	        {
            	        alt23=1;
            	        }
            	        break;
            	    case 47:
            	        {
            	        alt23=2;
            	        }
            	        break;
            	    case 48:
            	        {
            	        alt23=3;
            	        }
            	        break;
            	    case 49:
            	        {
            	        alt23=4;
            	        }
            	        break;
            	    default:
            	        NoViableAltException nvae =
            	            new NoViableAltException("", 23, 0, input);

            	        throw nvae;
            	    }

            	    switch (alt23) {
            	        case 1 :
            	            // InternalGames.g:1942:7: lv_op_2_1= '=='
            	            {
            	            lv_op_2_1=(Token)match(input,46,FOLLOW_16); 

            	            							newLeafNode(lv_op_2_1, grammarAccess.getComparisonExpressionAccess().getOpEqualsSignEqualsSignKeyword_1_1_0_0());
            	            						

            	            							if (current==null) {
            	            								current = createModelElement(grammarAccess.getComparisonExpressionRule());
            	            							}
            	            							setWithLastConsumed(current, "op", lv_op_2_1, null);
            	            						

            	            }
            	            break;
            	        case 2 :
            	            // InternalGames.g:1953:7: lv_op_2_2= '!='
            	            {
            	            lv_op_2_2=(Token)match(input,47,FOLLOW_16); 

            	            							newLeafNode(lv_op_2_2, grammarAccess.getComparisonExpressionAccess().getOpExclamationMarkEqualsSignKeyword_1_1_0_1());
            	            						

            	            							if (current==null) {
            	            								current = createModelElement(grammarAccess.getComparisonExpressionRule());
            	            							}
            	            							setWithLastConsumed(current, "op", lv_op_2_2, null);
            	            						

            	            }
            	            break;
            	        case 3 :
            	            // InternalGames.g:1964:7: lv_op_2_3= '<'
            	            {
            	            lv_op_2_3=(Token)match(input,48,FOLLOW_16); 

            	            							newLeafNode(lv_op_2_3, grammarAccess.getComparisonExpressionAccess().getOpLessThanSignKeyword_1_1_0_2());
            	            						

            	            							if (current==null) {
            	            								current = createModelElement(grammarAccess.getComparisonExpressionRule());
            	            							}
            	            							setWithLastConsumed(current, "op", lv_op_2_3, null);
            	            						

            	            }
            	            break;
            	        case 4 :
            	            // InternalGames.g:1975:7: lv_op_2_4= '>'
            	            {
            	            lv_op_2_4=(Token)match(input,49,FOLLOW_16); 

            	            							newLeafNode(lv_op_2_4, grammarAccess.getComparisonExpressionAccess().getOpGreaterThanSignKeyword_1_1_0_3());
            	            						

            	            							if (current==null) {
            	            								current = createModelElement(grammarAccess.getComparisonExpressionRule());
            	            							}
            	            							setWithLastConsumed(current, "op", lv_op_2_4, null);
            	            						

            	            }
            	            break;

            	    }


            	    }


            	    }

            	    // InternalGames.g:1988:4: ( (lv_right_3_0= ruleAddition ) )
            	    // InternalGames.g:1989:5: (lv_right_3_0= ruleAddition )
            	    {
            	    // InternalGames.g:1989:5: (lv_right_3_0= ruleAddition )
            	    // InternalGames.g:1990:6: lv_right_3_0= ruleAddition
            	    {

            	    						newCompositeNode(grammarAccess.getComparisonExpressionAccess().getRightAdditionParserRuleCall_1_2_0());
            	    					
            	    pushFollow(FOLLOW_42);
            	    lv_right_3_0=ruleAddition();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getComparisonExpressionRule());
            	    						}
            	    						set(
            	    							current,
            	    							"right",
            	    							lv_right_3_0,
            	    							"org.example.games.Games.Addition");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop24;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleComparisonExpression"


    // $ANTLR start "entryRuleAddition"
    // InternalGames.g:2012:1: entryRuleAddition returns [EObject current=null] : iv_ruleAddition= ruleAddition EOF ;
    public final EObject entryRuleAddition() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAddition = null;


        try {
            // InternalGames.g:2012:49: (iv_ruleAddition= ruleAddition EOF )
            // InternalGames.g:2013:2: iv_ruleAddition= ruleAddition EOF
            {
             newCompositeNode(grammarAccess.getAdditionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAddition=ruleAddition();

            state._fsp--;

             current =iv_ruleAddition; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAddition"


    // $ANTLR start "ruleAddition"
    // InternalGames.g:2019:1: ruleAddition returns [EObject current=null] : (this_Multiplication_0= ruleMultiplication ( ( ( () otherlv_2= '+' ) | ( () otherlv_4= '-' ) ) ( (lv_right_5_0= ruleMultiplication ) ) )* ) ;
    public final EObject ruleAddition() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        Token otherlv_4=null;
        EObject this_Multiplication_0 = null;

        EObject lv_right_5_0 = null;



        	enterRule();

        try {
            // InternalGames.g:2025:2: ( (this_Multiplication_0= ruleMultiplication ( ( ( () otherlv_2= '+' ) | ( () otherlv_4= '-' ) ) ( (lv_right_5_0= ruleMultiplication ) ) )* ) )
            // InternalGames.g:2026:2: (this_Multiplication_0= ruleMultiplication ( ( ( () otherlv_2= '+' ) | ( () otherlv_4= '-' ) ) ( (lv_right_5_0= ruleMultiplication ) ) )* )
            {
            // InternalGames.g:2026:2: (this_Multiplication_0= ruleMultiplication ( ( ( () otherlv_2= '+' ) | ( () otherlv_4= '-' ) ) ( (lv_right_5_0= ruleMultiplication ) ) )* )
            // InternalGames.g:2027:3: this_Multiplication_0= ruleMultiplication ( ( ( () otherlv_2= '+' ) | ( () otherlv_4= '-' ) ) ( (lv_right_5_0= ruleMultiplication ) ) )*
            {

            			newCompositeNode(grammarAccess.getAdditionAccess().getMultiplicationParserRuleCall_0());
            		
            pushFollow(FOLLOW_43);
            this_Multiplication_0=ruleMultiplication();

            state._fsp--;


            			current = this_Multiplication_0;
            			afterParserOrEnumRuleCall();
            		
            // InternalGames.g:2035:3: ( ( ( () otherlv_2= '+' ) | ( () otherlv_4= '-' ) ) ( (lv_right_5_0= ruleMultiplication ) ) )*
            loop26:
            do {
                int alt26=2;
                int LA26_0 = input.LA(1);

                if ( ((LA26_0>=50 && LA26_0<=51)) ) {
                    alt26=1;
                }


                switch (alt26) {
            	case 1 :
            	    // InternalGames.g:2036:4: ( ( () otherlv_2= '+' ) | ( () otherlv_4= '-' ) ) ( (lv_right_5_0= ruleMultiplication ) )
            	    {
            	    // InternalGames.g:2036:4: ( ( () otherlv_2= '+' ) | ( () otherlv_4= '-' ) )
            	    int alt25=2;
            	    int LA25_0 = input.LA(1);

            	    if ( (LA25_0==50) ) {
            	        alt25=1;
            	    }
            	    else if ( (LA25_0==51) ) {
            	        alt25=2;
            	    }
            	    else {
            	        NoViableAltException nvae =
            	            new NoViableAltException("", 25, 0, input);

            	        throw nvae;
            	    }
            	    switch (alt25) {
            	        case 1 :
            	            // InternalGames.g:2037:5: ( () otherlv_2= '+' )
            	            {
            	            // InternalGames.g:2037:5: ( () otherlv_2= '+' )
            	            // InternalGames.g:2038:6: () otherlv_2= '+'
            	            {
            	            // InternalGames.g:2038:6: ()
            	            // InternalGames.g:2039:7: 
            	            {

            	            							current = forceCreateModelElementAndSet(
            	            								grammarAccess.getAdditionAccess().getPlusLeftAction_1_0_0_0(),
            	            								current);
            	            						

            	            }

            	            otherlv_2=(Token)match(input,50,FOLLOW_16); 

            	            						newLeafNode(otherlv_2, grammarAccess.getAdditionAccess().getPlusSignKeyword_1_0_0_1());
            	            					

            	            }


            	            }
            	            break;
            	        case 2 :
            	            // InternalGames.g:2051:5: ( () otherlv_4= '-' )
            	            {
            	            // InternalGames.g:2051:5: ( () otherlv_4= '-' )
            	            // InternalGames.g:2052:6: () otherlv_4= '-'
            	            {
            	            // InternalGames.g:2052:6: ()
            	            // InternalGames.g:2053:7: 
            	            {

            	            							current = forceCreateModelElementAndSet(
            	            								grammarAccess.getAdditionAccess().getMinusLeftAction_1_0_1_0(),
            	            								current);
            	            						

            	            }

            	            otherlv_4=(Token)match(input,51,FOLLOW_16); 

            	            						newLeafNode(otherlv_4, grammarAccess.getAdditionAccess().getHyphenMinusKeyword_1_0_1_1());
            	            					

            	            }


            	            }
            	            break;

            	    }

            	    // InternalGames.g:2065:4: ( (lv_right_5_0= ruleMultiplication ) )
            	    // InternalGames.g:2066:5: (lv_right_5_0= ruleMultiplication )
            	    {
            	    // InternalGames.g:2066:5: (lv_right_5_0= ruleMultiplication )
            	    // InternalGames.g:2067:6: lv_right_5_0= ruleMultiplication
            	    {

            	    						newCompositeNode(grammarAccess.getAdditionAccess().getRightMultiplicationParserRuleCall_1_1_0());
            	    					
            	    pushFollow(FOLLOW_43);
            	    lv_right_5_0=ruleMultiplication();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getAdditionRule());
            	    						}
            	    						set(
            	    							current,
            	    							"right",
            	    							lv_right_5_0,
            	    							"org.example.games.Games.Multiplication");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop26;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAddition"


    // $ANTLR start "entryRuleMultiplication"
    // InternalGames.g:2089:1: entryRuleMultiplication returns [EObject current=null] : iv_ruleMultiplication= ruleMultiplication EOF ;
    public final EObject entryRuleMultiplication() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleMultiplication = null;


        try {
            // InternalGames.g:2089:55: (iv_ruleMultiplication= ruleMultiplication EOF )
            // InternalGames.g:2090:2: iv_ruleMultiplication= ruleMultiplication EOF
            {
             newCompositeNode(grammarAccess.getMultiplicationRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleMultiplication=ruleMultiplication();

            state._fsp--;

             current =iv_ruleMultiplication; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleMultiplication"


    // $ANTLR start "ruleMultiplication"
    // InternalGames.g:2096:1: ruleMultiplication returns [EObject current=null] : (this_Primary_0= rulePrimary ( ( ( () otherlv_2= '*' ) | ( () otherlv_4= '/' ) ) ( (lv_right_5_0= rulePrimary ) ) )* ) ;
    public final EObject ruleMultiplication() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        Token otherlv_4=null;
        EObject this_Primary_0 = null;

        EObject lv_right_5_0 = null;



        	enterRule();

        try {
            // InternalGames.g:2102:2: ( (this_Primary_0= rulePrimary ( ( ( () otherlv_2= '*' ) | ( () otherlv_4= '/' ) ) ( (lv_right_5_0= rulePrimary ) ) )* ) )
            // InternalGames.g:2103:2: (this_Primary_0= rulePrimary ( ( ( () otherlv_2= '*' ) | ( () otherlv_4= '/' ) ) ( (lv_right_5_0= rulePrimary ) ) )* )
            {
            // InternalGames.g:2103:2: (this_Primary_0= rulePrimary ( ( ( () otherlv_2= '*' ) | ( () otherlv_4= '/' ) ) ( (lv_right_5_0= rulePrimary ) ) )* )
            // InternalGames.g:2104:3: this_Primary_0= rulePrimary ( ( ( () otherlv_2= '*' ) | ( () otherlv_4= '/' ) ) ( (lv_right_5_0= rulePrimary ) ) )*
            {

            			newCompositeNode(grammarAccess.getMultiplicationAccess().getPrimaryParserRuleCall_0());
            		
            pushFollow(FOLLOW_44);
            this_Primary_0=rulePrimary();

            state._fsp--;


            			current = this_Primary_0;
            			afterParserOrEnumRuleCall();
            		
            // InternalGames.g:2112:3: ( ( ( () otherlv_2= '*' ) | ( () otherlv_4= '/' ) ) ( (lv_right_5_0= rulePrimary ) ) )*
            loop28:
            do {
                int alt28=2;
                int LA28_0 = input.LA(1);

                if ( ((LA28_0>=52 && LA28_0<=53)) ) {
                    alt28=1;
                }


                switch (alt28) {
            	case 1 :
            	    // InternalGames.g:2113:4: ( ( () otherlv_2= '*' ) | ( () otherlv_4= '/' ) ) ( (lv_right_5_0= rulePrimary ) )
            	    {
            	    // InternalGames.g:2113:4: ( ( () otherlv_2= '*' ) | ( () otherlv_4= '/' ) )
            	    int alt27=2;
            	    int LA27_0 = input.LA(1);

            	    if ( (LA27_0==52) ) {
            	        alt27=1;
            	    }
            	    else if ( (LA27_0==53) ) {
            	        alt27=2;
            	    }
            	    else {
            	        NoViableAltException nvae =
            	            new NoViableAltException("", 27, 0, input);

            	        throw nvae;
            	    }
            	    switch (alt27) {
            	        case 1 :
            	            // InternalGames.g:2114:5: ( () otherlv_2= '*' )
            	            {
            	            // InternalGames.g:2114:5: ( () otherlv_2= '*' )
            	            // InternalGames.g:2115:6: () otherlv_2= '*'
            	            {
            	            // InternalGames.g:2115:6: ()
            	            // InternalGames.g:2116:7: 
            	            {

            	            							current = forceCreateModelElementAndSet(
            	            								grammarAccess.getMultiplicationAccess().getMultLeftAction_1_0_0_0(),
            	            								current);
            	            						

            	            }

            	            otherlv_2=(Token)match(input,52,FOLLOW_16); 

            	            						newLeafNode(otherlv_2, grammarAccess.getMultiplicationAccess().getAsteriskKeyword_1_0_0_1());
            	            					

            	            }


            	            }
            	            break;
            	        case 2 :
            	            // InternalGames.g:2128:5: ( () otherlv_4= '/' )
            	            {
            	            // InternalGames.g:2128:5: ( () otherlv_4= '/' )
            	            // InternalGames.g:2129:6: () otherlv_4= '/'
            	            {
            	            // InternalGames.g:2129:6: ()
            	            // InternalGames.g:2130:7: 
            	            {

            	            							current = forceCreateModelElementAndSet(
            	            								grammarAccess.getMultiplicationAccess().getDivLeftAction_1_0_1_0(),
            	            								current);
            	            						

            	            }

            	            otherlv_4=(Token)match(input,53,FOLLOW_16); 

            	            						newLeafNode(otherlv_4, grammarAccess.getMultiplicationAccess().getSolidusKeyword_1_0_1_1());
            	            					

            	            }


            	            }
            	            break;

            	    }

            	    // InternalGames.g:2142:4: ( (lv_right_5_0= rulePrimary ) )
            	    // InternalGames.g:2143:5: (lv_right_5_0= rulePrimary )
            	    {
            	    // InternalGames.g:2143:5: (lv_right_5_0= rulePrimary )
            	    // InternalGames.g:2144:6: lv_right_5_0= rulePrimary
            	    {

            	    						newCompositeNode(grammarAccess.getMultiplicationAccess().getRightPrimaryParserRuleCall_1_1_0());
            	    					
            	    pushFollow(FOLLOW_44);
            	    lv_right_5_0=rulePrimary();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getMultiplicationRule());
            	    						}
            	    						set(
            	    							current,
            	    							"right",
            	    							lv_right_5_0,
            	    							"org.example.games.Games.Primary");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop28;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleMultiplication"


    // $ANTLR start "entryRulePrimary"
    // InternalGames.g:2166:1: entryRulePrimary returns [EObject current=null] : iv_rulePrimary= rulePrimary EOF ;
    public final EObject entryRulePrimary() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePrimary = null;


        try {
            // InternalGames.g:2166:48: (iv_rulePrimary= rulePrimary EOF )
            // InternalGames.g:2167:2: iv_rulePrimary= rulePrimary EOF
            {
             newCompositeNode(grammarAccess.getPrimaryRule()); 
            pushFollow(FOLLOW_1);
            iv_rulePrimary=rulePrimary();

            state._fsp--;

             current =iv_rulePrimary; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRulePrimary"


    // $ANTLR start "rulePrimary"
    // InternalGames.g:2173:1: rulePrimary returns [EObject current=null] : ( (otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')' ) | ( () ( (lv_value_4_0= RULE_INT ) ) ) | ( () ( ( (lv_value_6_1= 'true' | lv_value_6_2= 'false' ) ) ) ) | ( () ( (lv_target_8_0= ruleLValue ) ) ) | ( () otherlv_10= '!' ( (lv_expression_11_0= rulePrimary ) ) ) ) ;
    public final EObject rulePrimary() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token lv_value_4_0=null;
        Token lv_value_6_1=null;
        Token lv_value_6_2=null;
        Token otherlv_10=null;
        EObject this_Expression_1 = null;

        EObject lv_target_8_0 = null;

        EObject lv_expression_11_0 = null;



        	enterRule();

        try {
            // InternalGames.g:2179:2: ( ( (otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')' ) | ( () ( (lv_value_4_0= RULE_INT ) ) ) | ( () ( ( (lv_value_6_1= 'true' | lv_value_6_2= 'false' ) ) ) ) | ( () ( (lv_target_8_0= ruleLValue ) ) ) | ( () otherlv_10= '!' ( (lv_expression_11_0= rulePrimary ) ) ) ) )
            // InternalGames.g:2180:2: ( (otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')' ) | ( () ( (lv_value_4_0= RULE_INT ) ) ) | ( () ( ( (lv_value_6_1= 'true' | lv_value_6_2= 'false' ) ) ) ) | ( () ( (lv_target_8_0= ruleLValue ) ) ) | ( () otherlv_10= '!' ( (lv_expression_11_0= rulePrimary ) ) ) )
            {
            // InternalGames.g:2180:2: ( (otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')' ) | ( () ( (lv_value_4_0= RULE_INT ) ) ) | ( () ( ( (lv_value_6_1= 'true' | lv_value_6_2= 'false' ) ) ) ) | ( () ( (lv_target_8_0= ruleLValue ) ) ) | ( () otherlv_10= '!' ( (lv_expression_11_0= rulePrimary ) ) ) )
            int alt30=5;
            switch ( input.LA(1) ) {
            case 32:
                {
                alt30=1;
                }
                break;
            case RULE_INT:
                {
                alt30=2;
                }
                break;
            case 54:
            case 55:
                {
                alt30=3;
                }
                break;
            case RULE_ID:
                {
                alt30=4;
                }
                break;
            case 56:
                {
                alt30=5;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 30, 0, input);

                throw nvae;
            }

            switch (alt30) {
                case 1 :
                    // InternalGames.g:2181:3: (otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')' )
                    {
                    // InternalGames.g:2181:3: (otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')' )
                    // InternalGames.g:2182:4: otherlv_0= '(' this_Expression_1= ruleExpression otherlv_2= ')'
                    {
                    otherlv_0=(Token)match(input,32,FOLLOW_16); 

                    				newLeafNode(otherlv_0, grammarAccess.getPrimaryAccess().getLeftParenthesisKeyword_0_0());
                    			

                    				newCompositeNode(grammarAccess.getPrimaryAccess().getExpressionParserRuleCall_0_1());
                    			
                    pushFollow(FOLLOW_28);
                    this_Expression_1=ruleExpression();

                    state._fsp--;


                    				current = this_Expression_1;
                    				afterParserOrEnumRuleCall();
                    			
                    otherlv_2=(Token)match(input,34,FOLLOW_2); 

                    				newLeafNode(otherlv_2, grammarAccess.getPrimaryAccess().getRightParenthesisKeyword_0_2());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalGames.g:2200:3: ( () ( (lv_value_4_0= RULE_INT ) ) )
                    {
                    // InternalGames.g:2200:3: ( () ( (lv_value_4_0= RULE_INT ) ) )
                    // InternalGames.g:2201:4: () ( (lv_value_4_0= RULE_INT ) )
                    {
                    // InternalGames.g:2201:4: ()
                    // InternalGames.g:2202:5: 
                    {

                    					current = forceCreateModelElement(
                    						grammarAccess.getPrimaryAccess().getIntConstantAction_1_0(),
                    						current);
                    				

                    }

                    // InternalGames.g:2208:4: ( (lv_value_4_0= RULE_INT ) )
                    // InternalGames.g:2209:5: (lv_value_4_0= RULE_INT )
                    {
                    // InternalGames.g:2209:5: (lv_value_4_0= RULE_INT )
                    // InternalGames.g:2210:6: lv_value_4_0= RULE_INT
                    {
                    lv_value_4_0=(Token)match(input,RULE_INT,FOLLOW_2); 

                    						newLeafNode(lv_value_4_0, grammarAccess.getPrimaryAccess().getValueINTTerminalRuleCall_1_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getPrimaryRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"value",
                    							lv_value_4_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }


                    }


                    }
                    break;
                case 3 :
                    // InternalGames.g:2228:3: ( () ( ( (lv_value_6_1= 'true' | lv_value_6_2= 'false' ) ) ) )
                    {
                    // InternalGames.g:2228:3: ( () ( ( (lv_value_6_1= 'true' | lv_value_6_2= 'false' ) ) ) )
                    // InternalGames.g:2229:4: () ( ( (lv_value_6_1= 'true' | lv_value_6_2= 'false' ) ) )
                    {
                    // InternalGames.g:2229:4: ()
                    // InternalGames.g:2230:5: 
                    {

                    					current = forceCreateModelElement(
                    						grammarAccess.getPrimaryAccess().getBoolConstantAction_2_0(),
                    						current);
                    				

                    }

                    // InternalGames.g:2236:4: ( ( (lv_value_6_1= 'true' | lv_value_6_2= 'false' ) ) )
                    // InternalGames.g:2237:5: ( (lv_value_6_1= 'true' | lv_value_6_2= 'false' ) )
                    {
                    // InternalGames.g:2237:5: ( (lv_value_6_1= 'true' | lv_value_6_2= 'false' ) )
                    // InternalGames.g:2238:6: (lv_value_6_1= 'true' | lv_value_6_2= 'false' )
                    {
                    // InternalGames.g:2238:6: (lv_value_6_1= 'true' | lv_value_6_2= 'false' )
                    int alt29=2;
                    int LA29_0 = input.LA(1);

                    if ( (LA29_0==54) ) {
                        alt29=1;
                    }
                    else if ( (LA29_0==55) ) {
                        alt29=2;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 29, 0, input);

                        throw nvae;
                    }
                    switch (alt29) {
                        case 1 :
                            // InternalGames.g:2239:7: lv_value_6_1= 'true'
                            {
                            lv_value_6_1=(Token)match(input,54,FOLLOW_2); 

                            							newLeafNode(lv_value_6_1, grammarAccess.getPrimaryAccess().getValueTrueKeyword_2_1_0_0());
                            						

                            							if (current==null) {
                            								current = createModelElement(grammarAccess.getPrimaryRule());
                            							}
                            							setWithLastConsumed(current, "value", lv_value_6_1, null);
                            						

                            }
                            break;
                        case 2 :
                            // InternalGames.g:2250:7: lv_value_6_2= 'false'
                            {
                            lv_value_6_2=(Token)match(input,55,FOLLOW_2); 

                            							newLeafNode(lv_value_6_2, grammarAccess.getPrimaryAccess().getValueFalseKeyword_2_1_0_1());
                            						

                            							if (current==null) {
                            								current = createModelElement(grammarAccess.getPrimaryRule());
                            							}
                            							setWithLastConsumed(current, "value", lv_value_6_2, null);
                            						

                            }
                            break;

                    }


                    }


                    }


                    }


                    }
                    break;
                case 4 :
                    // InternalGames.g:2265:3: ( () ( (lv_target_8_0= ruleLValue ) ) )
                    {
                    // InternalGames.g:2265:3: ( () ( (lv_target_8_0= ruleLValue ) ) )
                    // InternalGames.g:2266:4: () ( (lv_target_8_0= ruleLValue ) )
                    {
                    // InternalGames.g:2266:4: ()
                    // InternalGames.g:2267:5: 
                    {

                    					current = forceCreateModelElement(
                    						grammarAccess.getPrimaryAccess().getLValueExprAction_3_0(),
                    						current);
                    				

                    }

                    // InternalGames.g:2273:4: ( (lv_target_8_0= ruleLValue ) )
                    // InternalGames.g:2274:5: (lv_target_8_0= ruleLValue )
                    {
                    // InternalGames.g:2274:5: (lv_target_8_0= ruleLValue )
                    // InternalGames.g:2275:6: lv_target_8_0= ruleLValue
                    {

                    						newCompositeNode(grammarAccess.getPrimaryAccess().getTargetLValueParserRuleCall_3_1_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_target_8_0=ruleLValue();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getPrimaryRule());
                    						}
                    						set(
                    							current,
                    							"target",
                    							lv_target_8_0,
                    							"org.example.games.Games.LValue");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }


                    }
                    break;
                case 5 :
                    // InternalGames.g:2294:3: ( () otherlv_10= '!' ( (lv_expression_11_0= rulePrimary ) ) )
                    {
                    // InternalGames.g:2294:3: ( () otherlv_10= '!' ( (lv_expression_11_0= rulePrimary ) ) )
                    // InternalGames.g:2295:4: () otherlv_10= '!' ( (lv_expression_11_0= rulePrimary ) )
                    {
                    // InternalGames.g:2295:4: ()
                    // InternalGames.g:2296:5: 
                    {

                    					current = forceCreateModelElement(
                    						grammarAccess.getPrimaryAccess().getNotAction_4_0(),
                    						current);
                    				

                    }

                    otherlv_10=(Token)match(input,56,FOLLOW_16); 

                    				newLeafNode(otherlv_10, grammarAccess.getPrimaryAccess().getExclamationMarkKeyword_4_1());
                    			
                    // InternalGames.g:2306:4: ( (lv_expression_11_0= rulePrimary ) )
                    // InternalGames.g:2307:5: (lv_expression_11_0= rulePrimary )
                    {
                    // InternalGames.g:2307:5: (lv_expression_11_0= rulePrimary )
                    // InternalGames.g:2308:6: lv_expression_11_0= rulePrimary
                    {

                    						newCompositeNode(grammarAccess.getPrimaryAccess().getExpressionPrimaryParserRuleCall_4_2_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_expression_11_0=rulePrimary();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getPrimaryRule());
                    						}
                    						set(
                    							current,
                    							"expression",
                    							lv_expression_11_0,
                    							"org.example.games.Games.Primary");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "rulePrimary"


    // $ANTLR start "ruleVarKind"
    // InternalGames.g:2330:1: ruleVarKind returns [Enumerator current=null] : ( (enumLiteral_0= 'VAR' ) | (enumLiteral_1= 'RESOURCE' ) | (enumLiteral_2= 'MILITARY' ) ) ;
    public final Enumerator ruleVarKind() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalGames.g:2336:2: ( ( (enumLiteral_0= 'VAR' ) | (enumLiteral_1= 'RESOURCE' ) | (enumLiteral_2= 'MILITARY' ) ) )
            // InternalGames.g:2337:2: ( (enumLiteral_0= 'VAR' ) | (enumLiteral_1= 'RESOURCE' ) | (enumLiteral_2= 'MILITARY' ) )
            {
            // InternalGames.g:2337:2: ( (enumLiteral_0= 'VAR' ) | (enumLiteral_1= 'RESOURCE' ) | (enumLiteral_2= 'MILITARY' ) )
            int alt31=3;
            switch ( input.LA(1) ) {
            case 57:
                {
                alt31=1;
                }
                break;
            case 58:
                {
                alt31=2;
                }
                break;
            case 59:
                {
                alt31=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 31, 0, input);

                throw nvae;
            }

            switch (alt31) {
                case 1 :
                    // InternalGames.g:2338:3: (enumLiteral_0= 'VAR' )
                    {
                    // InternalGames.g:2338:3: (enumLiteral_0= 'VAR' )
                    // InternalGames.g:2339:4: enumLiteral_0= 'VAR'
                    {
                    enumLiteral_0=(Token)match(input,57,FOLLOW_2); 

                    				current = grammarAccess.getVarKindAccess().getVAREnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getVarKindAccess().getVAREnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalGames.g:2346:3: (enumLiteral_1= 'RESOURCE' )
                    {
                    // InternalGames.g:2346:3: (enumLiteral_1= 'RESOURCE' )
                    // InternalGames.g:2347:4: enumLiteral_1= 'RESOURCE'
                    {
                    enumLiteral_1=(Token)match(input,58,FOLLOW_2); 

                    				current = grammarAccess.getVarKindAccess().getRESOURCEEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getVarKindAccess().getRESOURCEEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalGames.g:2354:3: (enumLiteral_2= 'MILITARY' )
                    {
                    // InternalGames.g:2354:3: (enumLiteral_2= 'MILITARY' )
                    // InternalGames.g:2355:4: enumLiteral_2= 'MILITARY'
                    {
                    enumLiteral_2=(Token)match(input,59,FOLLOW_2); 

                    				current = grammarAccess.getVarKindAccess().getMILITARYEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getVarKindAccess().getMILITARYEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleVarKind"

    // Delegated rules


    protected DFA1 dfa1 = new DFA1(this);
    protected DFA16 dfa16 = new DFA16(this);
    static final String dfa_1s = "\25\uffff";
    static final String dfa_2s = "\1\1\24\uffff";
    static final String dfa_3s = "\1\13\1\uffff\1\4\1\uffff\1\14\1\15\1\14\1\4\1\16\1\17\1\14\1\4\1\16\1\20\1\4\1\21\1\22\1\4\1\21\1\16\1\uffff";
    static final String dfa_4s = "\1\73\1\uffff\1\4\1\uffff\1\14\1\15\1\14\1\4\1\16\1\17\1\14\1\4\1\16\1\20\1\4\1\21\1\22\1\4\1\21\1\16\1\uffff";
    static final String dfa_5s = "\1\uffff\1\2\1\uffff\1\1\20\uffff\1\1";
    static final String dfa_6s = "\25\uffff}>";
    static final String[] dfa_7s = {
            "\1\2\1\uffff\1\3\1\uffff\1\1\6\uffff\1\3\7\uffff\2\3\5\uffff\1\1\23\uffff\3\3",
            "",
            "\1\4",
            "",
            "\1\5",
            "\1\6",
            "\1\7",
            "\1\10",
            "\1\11",
            "\1\12",
            "\1\13",
            "\1\14",
            "\1\15",
            "\1\16",
            "\1\17",
            "\1\20",
            "\1\21",
            "\1\22",
            "\1\23",
            "\1\24",
            ""
    };

    static final short[] dfa_1 = DFA.unpackEncodedString(dfa_1s);
    static final short[] dfa_2 = DFA.unpackEncodedString(dfa_2s);
    static final char[] dfa_3 = DFA.unpackEncodedStringToUnsignedChars(dfa_3s);
    static final char[] dfa_4 = DFA.unpackEncodedStringToUnsignedChars(dfa_4s);
    static final short[] dfa_5 = DFA.unpackEncodedString(dfa_5s);
    static final short[] dfa_6 = DFA.unpackEncodedString(dfa_6s);
    static final short[][] dfa_7 = unpackEncodedStringArray(dfa_7s);

    class DFA1 extends DFA {

        public DFA1(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 1;
            this.eot = dfa_1;
            this.eof = dfa_2;
            this.min = dfa_3;
            this.max = dfa_4;
            this.accept = dfa_5;
            this.special = dfa_6;
            this.transition = dfa_7;
        }
        public String getDescription() {
            return "()* loopback of 80:3: ( (lv_elements_0_0= ruleTopLevel ) )*";
        }
    }
    static final String dfa_8s = "\12\uffff";
    static final String dfa_9s = "\1\4\3\uffff\1\21\2\uffff\1\4\2\21";
    static final String dfa_10s = "\1\73\3\uffff\1\65\2\uffff\1\27\2\65";
    static final String dfa_11s = "\1\uffff\1\1\1\2\1\3\1\uffff\1\4\1\5\3\uffff";
    static final String dfa_12s = "\12\uffff}>";
    static final String[] dfa_13s = {
            "\1\4\1\3\32\uffff\1\3\5\uffff\1\2\1\uffff\1\1\15\uffff\3\3\3\5",
            "",
            "",
            "",
            "\1\3\1\uffff\1\6\27\uffff\1\7\12\3",
            "",
            "",
            "\1\11\22\uffff\1\10",
            "\1\3\1\uffff\1\6\30\uffff\12\3",
            "\1\3\1\uffff\1\6\30\uffff\12\3"
    };

    static final short[] dfa_8 = DFA.unpackEncodedString(dfa_8s);
    static final char[] dfa_9 = DFA.unpackEncodedStringToUnsignedChars(dfa_9s);
    static final char[] dfa_10 = DFA.unpackEncodedStringToUnsignedChars(dfa_10s);
    static final short[] dfa_11 = DFA.unpackEncodedString(dfa_11s);
    static final short[] dfa_12 = DFA.unpackEncodedString(dfa_12s);
    static final short[][] dfa_13 = unpackEncodedStringArray(dfa_13s);

    class DFA16 extends DFA {

        public DFA16(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 16;
            this.eot = dfa_8;
            this.eof = dfa_8;
            this.min = dfa_9;
            this.max = dfa_10;
            this.accept = dfa_11;
            this.special = dfa_12;
            this.transition = dfa_13;
        }
        public String getDescription() {
            return "1270:2: (this_Conditional_0= ruleConditional | this_PrintStmt_1= rulePrintStmt | this_ExpressionStmt_2= ruleExpressionStmt | this_IntVar_3= ruleIntVar | this_Assignment_4= ruleAssignment )";
        }
    }
 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0E000020C040A802L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000008802L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000008002L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000004000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000020000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000040000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000300000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000080000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x01C0000100000030L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0E00000000800000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000007004000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000006004000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0E00000000004000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000004004000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000008000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000000100000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000000200000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000000400000000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000000000001002L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x0000000800000000L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x0000001000000000L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0000000080000000L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x0000000000404000L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x0FC0014100004030L});
    public static final BitSet FOLLOW_35 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_36 = new BitSet(new long[]{0x0000008000004000L});
    public static final BitSet FOLLOW_37 = new BitSet(new long[]{0x0000060000000002L});
    public static final BitSet FOLLOW_38 = new BitSet(new long[]{0x0000080000000000L});
    public static final BitSet FOLLOW_39 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_40 = new BitSet(new long[]{0x0000100000000002L});
    public static final BitSet FOLLOW_41 = new BitSet(new long[]{0x0000200000000002L});
    public static final BitSet FOLLOW_42 = new BitSet(new long[]{0x0003C00000000002L});
    public static final BitSet FOLLOW_43 = new BitSet(new long[]{0x000C000000000002L});
    public static final BitSet FOLLOW_44 = new BitSet(new long[]{0x0030000000000002L});

}