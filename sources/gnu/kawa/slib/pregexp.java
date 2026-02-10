package gnu.kawa.slib;

import androidx.fragment.app.FragmentTransaction;
import gnu.expr.ModuleBody;
import gnu.expr.ModuleInfo;
import gnu.expr.ModuleMethod;
import gnu.kawa.functions.AddOp;
import gnu.lists.Consumer;
import gnu.lists.LList;
import gnu.lists.Pair;
import gnu.lists.PairWithPosition;
import gnu.mapping.CallContext;
import gnu.mapping.Procedure;
import gnu.mapping.SimpleSymbol;
import gnu.mapping.WrongType;
import gnu.math.IntNum;
import gnu.text.Char;
import kawa.lib.characters;
import kawa.lib.lists;
import kawa.lib.misc;
import kawa.lib.numbers;
import kawa.lib.ports;
import kawa.lib.rnrs.unicode;
import kawa.lib.strings;
import kawa.standard.Scheme;
import kawa.standard.append;

/* compiled from: pregexp.scm */
/* loaded from: classes.dex */
public class pregexp extends ModuleBody {
    public static Char $Stpregexp$Mncomment$Mnchar$St;
    public static Object $Stpregexp$Mnnul$Mnchar$Mnint$St;
    public static Object $Stpregexp$Mnreturn$Mnchar$St;
    public static Object $Stpregexp$Mnspace$Mnsensitive$Qu$St;
    public static Object $Stpregexp$Mntab$Mnchar$St;
    public static IntNum $Stpregexp$Mnversion$St;
    public static final pregexp $instance;
    static final IntNum Lit0;
    static final Char Lit1;
    static final SimpleSymbol Lit10;
    static final SimpleSymbol Lit100;
    static final SimpleSymbol Lit101;
    static final SimpleSymbol Lit102;
    static final SimpleSymbol Lit103;
    static final SimpleSymbol Lit104;
    static final SimpleSymbol Lit105;
    static final PairWithPosition Lit106;
    static final SimpleSymbol Lit107;
    static final PairWithPosition Lit108;
    static final SimpleSymbol Lit109;
    static final Char Lit11;
    static final SimpleSymbol Lit110;
    static final SimpleSymbol Lit111;
    static final SimpleSymbol Lit112;
    static final Char Lit113;
    static final SimpleSymbol Lit114;
    static final SimpleSymbol Lit115;
    static final PairWithPosition Lit116;
    static final SimpleSymbol Lit12;
    static final Char Lit13;
    static final SimpleSymbol Lit14;
    static final Char Lit15;
    static final IntNum Lit16;
    static final SimpleSymbol Lit17;
    static final Char Lit18;
    static final Char Lit19;
    static final Char Lit2;
    static final SimpleSymbol Lit20;
    static final SimpleSymbol Lit21;
    static final SimpleSymbol Lit22;
    static final SimpleSymbol Lit23;
    static final Char Lit24;
    static final Char Lit25;
    static final SimpleSymbol Lit26;
    static final Char Lit27;
    static final SimpleSymbol Lit28;
    static final Char Lit29;
    static final Char Lit3;
    static final SimpleSymbol Lit30;
    static final Char Lit31;
    static final PairWithPosition Lit32;
    static final Char Lit33;
    static final Char Lit34;
    static final Char Lit35;
    static final SimpleSymbol Lit36;
    static final Char Lit37;
    static final PairWithPosition Lit38;
    static final Char Lit39;
    static final SimpleSymbol Lit4;
    static final Char Lit40;
    static final SimpleSymbol Lit41;
    static final Char Lit42;
    static final PairWithPosition Lit43;
    static final Char Lit44;
    static final SimpleSymbol Lit45;
    static final Char Lit46;
    static final Char Lit47;
    static final Char Lit48;
    static final PairWithPosition Lit49;
    static final SimpleSymbol Lit5;
    static final Char Lit50;
    static final PairWithPosition Lit51;
    static final Char Lit52;
    static final PairWithPosition Lit53;
    static final Char Lit54;
    static final PairWithPosition Lit55;
    static final PairWithPosition Lit56;
    static final SimpleSymbol Lit57;
    static final Char Lit58;
    static final Char Lit59;
    static final Char Lit6;
    static final SimpleSymbol Lit60;
    static final SimpleSymbol Lit61;
    static final Char Lit62;
    static final PairWithPosition Lit63;
    static final SimpleSymbol Lit64;
    static final Char Lit65;
    static final Char Lit66;
    static final Char Lit67;
    static final SimpleSymbol Lit68;
    static final SimpleSymbol Lit69;
    static final Char Lit7;
    static final SimpleSymbol Lit70;
    static final SimpleSymbol Lit71;
    static final SimpleSymbol Lit72;
    static final IntNum Lit73;
    static final SimpleSymbol Lit74;
    static final SimpleSymbol Lit75;
    static final SimpleSymbol Lit76;
    static final Char Lit77;
    static final Char Lit78;
    static final SimpleSymbol Lit79;
    static final IntNum Lit8;
    static final SimpleSymbol Lit80;
    static final SimpleSymbol Lit81;
    static final SimpleSymbol Lit82;
    static final SimpleSymbol Lit83;
    static final Char Lit84;
    static final SimpleSymbol Lit85;
    static final SimpleSymbol Lit86;
    static final SimpleSymbol Lit87;
    static final SimpleSymbol Lit88;
    static final SimpleSymbol Lit89;
    static final Char Lit9;
    static final SimpleSymbol Lit90;
    static final SimpleSymbol Lit91;
    static final SimpleSymbol Lit92;
    static final SimpleSymbol Lit93;
    static final SimpleSymbol Lit94;
    static final SimpleSymbol Lit95;
    static final Char Lit96;
    static final Char Lit97;
    static final Char Lit98;
    static final SimpleSymbol Lit99;
    static final ModuleMethod lambda$Fn1;
    static final ModuleMethod lambda$Fn10;
    static final ModuleMethod lambda$Fn6;
    static final ModuleMethod lambda$Fn7;
    static final ModuleMethod lambda$Fn8;
    static final ModuleMethod lambda$Fn9;
    public static final ModuleMethod pregexp;
    public static final ModuleMethod pregexp$Mnat$Mnword$Mnboundary$Qu;
    public static final ModuleMethod pregexp$Mnchar$Mnword$Qu;
    public static final ModuleMethod pregexp$Mncheck$Mnif$Mnin$Mnchar$Mnclass$Qu;
    public static final ModuleMethod pregexp$Mnerror;
    public static final ModuleMethod pregexp$Mninvert$Mnchar$Mnlist;
    public static final ModuleMethod pregexp$Mnlist$Mnref;
    public static final ModuleMethod pregexp$Mnmake$Mnbackref$Mnlist;
    public static final ModuleMethod pregexp$Mnmatch;
    public static final ModuleMethod pregexp$Mnmatch$Mnpositions;
    public static final ModuleMethod pregexp$Mnmatch$Mnpositions$Mnaux;
    public static final ModuleMethod pregexp$Mnquote;
    public static final ModuleMethod pregexp$Mnread$Mnbranch;
    public static final ModuleMethod pregexp$Mnread$Mnchar$Mnlist;
    public static final ModuleMethod pregexp$Mnread$Mncluster$Mntype;
    public static final ModuleMethod pregexp$Mnread$Mnescaped$Mnchar;
    public static final ModuleMethod pregexp$Mnread$Mnescaped$Mnnumber;
    public static final ModuleMethod pregexp$Mnread$Mnnums;
    public static final ModuleMethod pregexp$Mnread$Mnpattern;
    public static final ModuleMethod pregexp$Mnread$Mnpiece;
    public static final ModuleMethod pregexp$Mnread$Mnposix$Mnchar$Mnclass;
    public static final ModuleMethod pregexp$Mnread$Mnsubpattern;
    public static final ModuleMethod pregexp$Mnreplace;
    public static final ModuleMethod pregexp$Mnreplace$Mnaux;
    public static final ModuleMethod pregexp$Mnreplace$St;
    public static final ModuleMethod pregexp$Mnreverse$Ex;
    public static final ModuleMethod pregexp$Mnsplit;
    public static final ModuleMethod pregexp$Mnstring$Mnmatch;
    public static final ModuleMethod pregexp$Mnwrap$Mnquantifier$Mnif$Mnany;
    static final SimpleSymbol Lit135 = (SimpleSymbol) new SimpleSymbol("pregexp-quote").readResolve();
    static final SimpleSymbol Lit134 = (SimpleSymbol) new SimpleSymbol("pregexp-replace*").readResolve();
    static final SimpleSymbol Lit133 = (SimpleSymbol) new SimpleSymbol("pregexp-replace").readResolve();
    static final SimpleSymbol Lit132 = (SimpleSymbol) new SimpleSymbol("pregexp-split").readResolve();
    static final SimpleSymbol Lit131 = (SimpleSymbol) new SimpleSymbol("pregexp-match").readResolve();
    static final SimpleSymbol Lit130 = (SimpleSymbol) new SimpleSymbol("pregexp").readResolve();
    static final SimpleSymbol Lit129 = (SimpleSymbol) new SimpleSymbol("pregexp-replace-aux").readResolve();
    static final SimpleSymbol Lit128 = (SimpleSymbol) new SimpleSymbol("pregexp-make-backref-list").readResolve();
    static final SimpleSymbol Lit127 = (SimpleSymbol) new SimpleSymbol("pregexp-list-ref").readResolve();
    static final SimpleSymbol Lit126 = (SimpleSymbol) new SimpleSymbol("pregexp-at-word-boundary?").readResolve();
    static final SimpleSymbol Lit125 = (SimpleSymbol) new SimpleSymbol("pregexp-char-word?").readResolve();
    static final SimpleSymbol Lit124 = (SimpleSymbol) new SimpleSymbol("pregexp-string-match").readResolve();
    static final SimpleSymbol Lit123 = (SimpleSymbol) new SimpleSymbol("pregexp-invert-char-list").readResolve();
    static final SimpleSymbol Lit122 = (SimpleSymbol) new SimpleSymbol("pregexp-read-escaped-char").readResolve();
    static final SimpleSymbol Lit121 = (SimpleSymbol) new SimpleSymbol("pregexp-read-escaped-number").readResolve();
    static final SimpleSymbol Lit120 = (SimpleSymbol) new SimpleSymbol("pregexp-read-branch").readResolve();
    static final SimpleSymbol Lit119 = (SimpleSymbol) new SimpleSymbol("pregexp-read-pattern").readResolve();
    static final SimpleSymbol Lit118 = (SimpleSymbol) new SimpleSymbol("pregexp-error").readResolve();
    static final SimpleSymbol Lit117 = (SimpleSymbol) new SimpleSymbol("pregexp-reverse!").readResolve();

    static {
        Char charMake = Char.make(92);
        Lit19 = charMake;
        Char charMake2 = Char.make(46);
        Lit13 = charMake2;
        Char charMake3 = Char.make(63);
        Lit47 = charMake3;
        Char charMake4 = Char.make(42);
        Lit65 = charMake4;
        Char charMake5 = Char.make(43);
        Lit66 = charMake5;
        Char charMake6 = Char.make(124);
        Lit7 = charMake6;
        Char charMake7 = Char.make(94);
        Lit9 = charMake7;
        Char charMake8 = Char.make(36);
        Lit11 = charMake8;
        Char charMake9 = Char.make(91);
        Lit15 = charMake9;
        Char charMake10 = Char.make(93);
        Lit46 = charMake10;
        Char charMake11 = Char.make(123);
        Lit67 = charMake11;
        Char charMake12 = Char.make(125);
        Lit78 = charMake12;
        Char charMake13 = Char.make(40);
        Lit18 = charMake13;
        Char charMake14 = Char.make(41);
        Lit6 = charMake14;
        Lit116 = PairWithPosition.make(charMake, PairWithPosition.make(charMake2, PairWithPosition.make(charMake3, PairWithPosition.make(charMake4, PairWithPosition.make(charMake5, PairWithPosition.make(charMake6, PairWithPosition.make(charMake7, PairWithPosition.make(charMake8, PairWithPosition.make(charMake9, PairWithPosition.make(charMake10, PairWithPosition.make(charMake11, PairWithPosition.make(charMake12, PairWithPosition.make(charMake13, PairWithPosition.make(charMake14, LList.Empty, "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 3153977), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 3153973), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 3153969), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 3153965), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 3153961), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 3153957), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 3149885), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 3149881), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 3149877), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 3149873), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 3149869), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 3149865), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 3149861), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 3149856);
        Lit115 = (SimpleSymbol) new SimpleSymbol("pattern-must-be-compiled-or-string-regexp").readResolve();
        Lit114 = (SimpleSymbol) new SimpleSymbol("pregexp-match-positions").readResolve();
        Lit113 = Char.make(38);
        Lit112 = (SimpleSymbol) new SimpleSymbol("identity").readResolve();
        Lit111 = (SimpleSymbol) new SimpleSymbol("fk").readResolve();
        Lit110 = (SimpleSymbol) new SimpleSymbol("greedy-quantifier-operand-could-be-empty").readResolve();
        Lit109 = (SimpleSymbol) new SimpleSymbol(":no-backtrack").readResolve();
        SimpleSymbol simpleSymbol = (SimpleSymbol) new SimpleSymbol(":between").readResolve();
        Lit68 = simpleSymbol;
        Boolean bool = Boolean.FALSE;
        IntNum intNumMake = IntNum.make(0);
        Lit73 = intNumMake;
        Boolean bool2 = Boolean.FALSE;
        SimpleSymbol simpleSymbol2 = (SimpleSymbol) new SimpleSymbol(":any").readResolve();
        Lit14 = simpleSymbol2;
        Lit108 = PairWithPosition.make(simpleSymbol, PairWithPosition.make(bool, PairWithPosition.make(intNumMake, PairWithPosition.make(bool2, PairWithPosition.make(simpleSymbol2, LList.Empty, "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 2338881), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 2338878), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 2338876), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 2338873), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 2338863);
        Lit107 = (SimpleSymbol) new SimpleSymbol(":neg-lookbehind").readResolve();
        Lit106 = PairWithPosition.make(Lit68, PairWithPosition.make(Boolean.FALSE, PairWithPosition.make(Lit73, PairWithPosition.make(Boolean.FALSE, PairWithPosition.make(Lit14, LList.Empty, "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 2302017), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 2302014), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 2302012), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 2302009), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 2301999);
        Lit105 = (SimpleSymbol) new SimpleSymbol(":lookbehind").readResolve();
        Lit104 = (SimpleSymbol) new SimpleSymbol(":neg-lookahead").readResolve();
        Lit103 = (SimpleSymbol) new SimpleSymbol(":lookahead").readResolve();
        Lit102 = (SimpleSymbol) new SimpleSymbol("non-existent-backref").readResolve();
        Lit101 = (SimpleSymbol) new SimpleSymbol("pregexp-match-positions-aux").readResolve();
        Lit100 = (SimpleSymbol) new SimpleSymbol(":sub").readResolve();
        Lit99 = (SimpleSymbol) new SimpleSymbol("pregexp-check-if-in-char-class?").readResolve();
        Lit98 = Char.make(102);
        Lit97 = Char.make(101);
        Lit96 = Char.make(99);
        Lit95 = (SimpleSymbol) new SimpleSymbol(":xdigit").readResolve();
        Lit94 = (SimpleSymbol) new SimpleSymbol(":upper").readResolve();
        Lit93 = (SimpleSymbol) new SimpleSymbol(":punct").readResolve();
        Lit92 = (SimpleSymbol) new SimpleSymbol(":print").readResolve();
        Lit91 = (SimpleSymbol) new SimpleSymbol(":lower").readResolve();
        Lit90 = (SimpleSymbol) new SimpleSymbol(":graph").readResolve();
        Lit89 = (SimpleSymbol) new SimpleSymbol(":cntrl").readResolve();
        Lit88 = (SimpleSymbol) new SimpleSymbol(":blank").readResolve();
        Lit87 = (SimpleSymbol) new SimpleSymbol(":ascii").readResolve();
        Lit86 = (SimpleSymbol) new SimpleSymbol(":alpha").readResolve();
        Lit85 = (SimpleSymbol) new SimpleSymbol(":alnum").readResolve();
        Lit84 = Char.make(95);
        Lit83 = (SimpleSymbol) new SimpleSymbol(":char-range").readResolve();
        Lit82 = (SimpleSymbol) new SimpleSymbol(":one-of-chars").readResolve();
        Lit81 = (SimpleSymbol) new SimpleSymbol("character-class-ended-too-soon").readResolve();
        Lit80 = (SimpleSymbol) new SimpleSymbol("pregexp-read-char-list").readResolve();
        Lit79 = (SimpleSymbol) new SimpleSymbol(":none-of-chars").readResolve();
        Lit77 = Char.make(44);
        Lit76 = (SimpleSymbol) new SimpleSymbol("pregexp-read-nums").readResolve();
        Lit75 = (SimpleSymbol) new SimpleSymbol("left-brace-must-be-followed-by-number").readResolve();
        Lit74 = (SimpleSymbol) new SimpleSymbol("pregexp-wrap-quantifier-if-any").readResolve();
        Lit72 = (SimpleSymbol) new SimpleSymbol("next-i").readResolve();
        Lit71 = (SimpleSymbol) new SimpleSymbol("at-most").readResolve();
        Lit70 = (SimpleSymbol) new SimpleSymbol("at-least").readResolve();
        Lit69 = (SimpleSymbol) new SimpleSymbol("minimal?").readResolve();
        Lit64 = (SimpleSymbol) new SimpleSymbol("pregexp-read-subpattern").readResolve();
        Lit63 = PairWithPosition.make(Lit100, LList.Empty, "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 942102);
        Lit62 = Char.make(120);
        Lit61 = (SimpleSymbol) new SimpleSymbol(":case-insensitive").readResolve();
        Lit60 = (SimpleSymbol) new SimpleSymbol(":case-sensitive").readResolve();
        Lit59 = Char.make(105);
        Lit58 = Char.make(45);
        Lit57 = (SimpleSymbol) new SimpleSymbol("pregexp-read-cluster-type").readResolve();
        Lit56 = PairWithPosition.make(Lit107, LList.Empty, "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 876575);
        Lit55 = PairWithPosition.make(Lit105, LList.Empty, "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 872479);
        Lit54 = Char.make(60);
        Lit53 = PairWithPosition.make(Lit109, LList.Empty, "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 860188);
        Lit52 = Char.make(62);
        Lit51 = PairWithPosition.make(Lit104, LList.Empty, "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 856092);
        Lit50 = Char.make(33);
        Lit49 = PairWithPosition.make(Lit103, LList.Empty, "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 851996);
        Lit48 = Char.make(61);
        Lit45 = (SimpleSymbol) new SimpleSymbol("pregexp-read-posix-char-class").readResolve();
        Lit44 = Char.make(58);
        SimpleSymbol simpleSymbol3 = (SimpleSymbol) new SimpleSymbol(":neg-char").readResolve();
        Lit17 = simpleSymbol3;
        SimpleSymbol simpleSymbol4 = (SimpleSymbol) new SimpleSymbol(":word").readResolve();
        Lit41 = simpleSymbol4;
        Lit43 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol4, LList.Empty, "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 696359), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 696348);
        Lit42 = Char.make(87);
        Lit40 = Char.make(119);
        Lit39 = Char.make(116);
        SimpleSymbol simpleSymbol5 = Lit17;
        SimpleSymbol simpleSymbol6 = (SimpleSymbol) new SimpleSymbol(":space").readResolve();
        Lit36 = simpleSymbol6;
        Lit38 = PairWithPosition.make(simpleSymbol5, PairWithPosition.make(simpleSymbol6, LList.Empty, "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 684071), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 684060);
        Lit37 = Char.make(83);
        Lit35 = Char.make(115);
        Lit34 = Char.make(114);
        Lit33 = Char.make(110);
        SimpleSymbol simpleSymbol7 = Lit17;
        SimpleSymbol simpleSymbol8 = (SimpleSymbol) new SimpleSymbol(":digit").readResolve();
        Lit30 = simpleSymbol8;
        Lit32 = PairWithPosition.make(simpleSymbol7, PairWithPosition.make(simpleSymbol8, LList.Empty, "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 667687), "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm", 667676);
        Lit31 = Char.make(68);
        Lit29 = Char.make(100);
        Lit28 = (SimpleSymbol) new SimpleSymbol(":not-wbdry").readResolve();
        Lit27 = Char.make(66);
        Lit26 = (SimpleSymbol) new SimpleSymbol(":wbdry").readResolve();
        Lit25 = Char.make(98);
        Lit24 = Char.make(10);
        Lit23 = (SimpleSymbol) new SimpleSymbol(":empty").readResolve();
        Lit22 = (SimpleSymbol) new SimpleSymbol("backslash").readResolve();
        Lit21 = (SimpleSymbol) new SimpleSymbol("pregexp-read-piece").readResolve();
        Lit20 = (SimpleSymbol) new SimpleSymbol(":backref").readResolve();
        Lit16 = IntNum.make(2);
        Lit12 = (SimpleSymbol) new SimpleSymbol(":eos").readResolve();
        Lit10 = (SimpleSymbol) new SimpleSymbol(":bos").readResolve();
        Lit8 = IntNum.make(1);
        Lit5 = (SimpleSymbol) new SimpleSymbol(":seq").readResolve();
        Lit4 = (SimpleSymbol) new SimpleSymbol(":or").readResolve();
        Lit3 = Char.make(32);
        Lit2 = Char.make(97);
        Lit1 = Char.make(59);
        Lit0 = IntNum.make(20050502);
        $instance = new pregexp();
        pregexp pregexpVar = $instance;
        ModuleMethod moduleMethod = new ModuleMethod(pregexpVar, 16, Lit117, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:47");
        pregexp$Mnreverse$Ex = moduleMethod;
        ModuleMethod moduleMethod2 = new ModuleMethod(pregexpVar, 17, Lit118, -4096);
        moduleMethod2.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:57");
        pregexp$Mnerror = moduleMethod2;
        ModuleMethod moduleMethod3 = new ModuleMethod(pregexpVar, 18, Lit119, 12291);
        moduleMethod3.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:65");
        pregexp$Mnread$Mnpattern = moduleMethod3;
        ModuleMethod moduleMethod4 = new ModuleMethod(pregexpVar, 19, Lit120, 12291);
        moduleMethod4.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:79");
        pregexp$Mnread$Mnbranch = moduleMethod4;
        ModuleMethod moduleMethod5 = new ModuleMethod(pregexpVar, 20, Lit21, 12291);
        moduleMethod5.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:91");
        pregexp$Mnread$Mnpiece = moduleMethod5;
        ModuleMethod moduleMethod6 = new ModuleMethod(pregexpVar, 21, Lit121, 12291);
        moduleMethod6.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:138");
        pregexp$Mnread$Mnescaped$Mnnumber = moduleMethod6;
        ModuleMethod moduleMethod7 = new ModuleMethod(pregexpVar, 22, Lit122, 12291);
        moduleMethod7.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:155");
        pregexp$Mnread$Mnescaped$Mnchar = moduleMethod7;
        ModuleMethod moduleMethod8 = new ModuleMethod(pregexpVar, 23, Lit45, 12291);
        moduleMethod8.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:174");
        pregexp$Mnread$Mnposix$Mnchar$Mnclass = moduleMethod8;
        ModuleMethod moduleMethod9 = new ModuleMethod(pregexpVar, 24, Lit57, 12291);
        moduleMethod9.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:200");
        pregexp$Mnread$Mncluster$Mntype = moduleMethod9;
        ModuleMethod moduleMethod10 = new ModuleMethod(pregexpVar, 25, Lit64, 12291);
        moduleMethod10.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:233");
        pregexp$Mnread$Mnsubpattern = moduleMethod10;
        ModuleMethod moduleMethod11 = new ModuleMethod(pregexpVar, 26, Lit74, 12291);
        moduleMethod11.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:254");
        pregexp$Mnwrap$Mnquantifier$Mnif$Mnany = moduleMethod11;
        ModuleMethod moduleMethod12 = new ModuleMethod(pregexpVar, 27, Lit76, 12291);
        moduleMethod12.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:300");
        pregexp$Mnread$Mnnums = moduleMethod12;
        ModuleMethod moduleMethod13 = new ModuleMethod(pregexpVar, 28, Lit123, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod13.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:323");
        pregexp$Mninvert$Mnchar$Mnlist = moduleMethod13;
        ModuleMethod moduleMethod14 = new ModuleMethod(pregexpVar, 29, Lit80, 12291);
        moduleMethod14.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:330");
        pregexp$Mnread$Mnchar$Mnlist = moduleMethod14;
        ModuleMethod moduleMethod15 = new ModuleMethod(pregexpVar, 30, Lit124, 24582);
        moduleMethod15.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:368");
        pregexp$Mnstring$Mnmatch = moduleMethod15;
        ModuleMethod moduleMethod16 = new ModuleMethod(pregexpVar, 31, Lit125, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod16.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:379");
        pregexp$Mnchar$Mnword$Qu = moduleMethod16;
        ModuleMethod moduleMethod17 = new ModuleMethod(pregexpVar, 32, Lit126, 12291);
        moduleMethod17.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:387");
        pregexp$Mnat$Mnword$Mnboundary$Qu = moduleMethod17;
        ModuleMethod moduleMethod18 = new ModuleMethod(pregexpVar, 33, Lit99, 8194);
        moduleMethod18.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:399");
        pregexp$Mncheck$Mnif$Mnin$Mnchar$Mnclass$Qu = moduleMethod18;
        ModuleMethod moduleMethod19 = new ModuleMethod(pregexpVar, 34, Lit127, 8194);
        moduleMethod19.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:429");
        pregexp$Mnlist$Mnref = moduleMethod19;
        ModuleMethod moduleMethod20 = new ModuleMethod(pregexpVar, 35, Lit128, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod20.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:448");
        pregexp$Mnmake$Mnbackref$Mnlist = moduleMethod20;
        ModuleMethod moduleMethod21 = new ModuleMethod(pregexpVar, 36, null, 0);
        moduleMethod21.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:463");
        lambda$Fn1 = moduleMethod21;
        ModuleMethod moduleMethod22 = new ModuleMethod(pregexpVar, 37, null, 0);
        moduleMethod22.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:551");
        lambda$Fn6 = moduleMethod22;
        ModuleMethod moduleMethod23 = new ModuleMethod(pregexpVar, 38, null, 0);
        moduleMethod23.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:556");
        lambda$Fn7 = moduleMethod23;
        ModuleMethod moduleMethod24 = new ModuleMethod(pregexpVar, 39, null, 0);
        moduleMethod24.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:564");
        lambda$Fn8 = moduleMethod24;
        ModuleMethod moduleMethod25 = new ModuleMethod(pregexpVar, 40, null, 0);
        moduleMethod25.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:573");
        lambda$Fn9 = moduleMethod25;
        ModuleMethod moduleMethod26 = new ModuleMethod(pregexpVar, 41, null, 0);
        moduleMethod26.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:578");
        lambda$Fn10 = moduleMethod26;
        ModuleMethod moduleMethod27 = new ModuleMethod(pregexpVar, 42, Lit101, 24582);
        moduleMethod27.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:459");
        pregexp$Mnmatch$Mnpositions$Mnaux = moduleMethod27;
        ModuleMethod moduleMethod28 = new ModuleMethod(pregexpVar, 43, Lit129, 16388);
        moduleMethod28.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:639");
        pregexp$Mnreplace$Mnaux = moduleMethod28;
        ModuleMethod moduleMethod29 = new ModuleMethod(pregexpVar, 44, Lit130, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod29.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:665");
        pregexp = moduleMethod29;
        ModuleMethod moduleMethod30 = new ModuleMethod(pregexpVar, 45, Lit114, -4094);
        moduleMethod30.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:670");
        pregexp$Mnmatch$Mnpositions = moduleMethod30;
        ModuleMethod moduleMethod31 = new ModuleMethod(pregexpVar, 46, Lit131, -4094);
        moduleMethod31.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:690");
        pregexp$Mnmatch = moduleMethod31;
        ModuleMethod moduleMethod32 = new ModuleMethod(pregexpVar, 47, Lit132, 8194);
        moduleMethod32.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:700");
        pregexp$Mnsplit = moduleMethod32;
        ModuleMethod moduleMethod33 = new ModuleMethod(pregexpVar, 48, Lit133, 12291);
        moduleMethod33.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:723");
        pregexp$Mnreplace = moduleMethod33;
        ModuleMethod moduleMethod34 = new ModuleMethod(pregexpVar, 49, Lit134, 12291);
        moduleMethod34.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:736");
        pregexp$Mnreplace$St = moduleMethod34;
        ModuleMethod moduleMethod35 = new ModuleMethod(pregexpVar, 50, Lit135, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod35.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:764");
        pregexp$Mnquote = moduleMethod35;
        $instance.run();
    }

    public pregexp() {
        ModuleInfo.register(this);
    }

    @Override // gnu.expr.ModuleBody
    public final void run(CallContext callContext) {
        Consumer consumer = callContext.consumer;
        $Stpregexp$Mnversion$St = Lit0;
        $Stpregexp$Mncomment$Mnchar$St = Lit1;
        Integer numValueOf = Integer.valueOf(Lit2.intValue() - 97);
        $Stpregexp$Mnnul$Mnchar$Mnint$St = numValueOf;
        $Stpregexp$Mnreturn$Mnchar$St = Char.make(numValueOf.intValue() + 13);
        $Stpregexp$Mntab$Mnchar$St = Char.make(((Number) $Stpregexp$Mnnul$Mnchar$Mnint$St).intValue() + 9);
        $Stpregexp$Mnspace$Mnsensitive$Qu$St = Boolean.TRUE;
    }

    @Override // gnu.expr.ModuleBody
    public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
        int i = moduleMethod.selector;
        if (i == 16) {
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
        if (i == 28) {
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
        if (i == 31) {
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
        if (i == 35) {
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
        if (i == 44) {
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
        if (i != 50) {
            return super.match1(moduleMethod, obj, callContext);
        }
        callContext.value1 = obj;
        callContext.proc = moduleMethod;
        callContext.pc = 1;
        return 0;
    }

    public static Object pregexpReverse$Ex(Object obj) throws Throwable {
        Object obj2 = LList.Empty;
        while (!lists.isNull(obj)) {
            Object objApply1 = lists.cdr.apply1(obj);
            try {
                ((Pair) obj).setCdr(obj2);
                obj2 = obj;
                obj = objApply1;
            } catch (ClassCastException e) {
                throw new WrongType(e, "set-cdr!", 1, obj);
            }
        }
        return obj2;
    }

    public static Object pregexpError$V(Object[] objArr) {
        Object objMakeList = LList.makeList(objArr, 0);
        ports.display("Error:");
        while (objMakeList != LList.Empty) {
            try {
                Pair pair = (Pair) objMakeList;
                Object car = pair.getCar();
                ports.display(Lit3);
                ports.write(car);
                objMakeList = pair.getCdr();
            } catch (ClassCastException e) {
                throw new WrongType(e, "arg0", -2, objMakeList);
            }
        }
        ports.newline();
        return misc.error$V("pregexp-error", new Object[0]);
    }

    @Override // gnu.expr.ModuleBody
    public int matchN(ModuleMethod moduleMethod, Object[] objArr, CallContext callContext) {
        int i = moduleMethod.selector;
        if (i == 17) {
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }
        if (i == 30) {
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }
        if (i == 42) {
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }
        if (i == 45) {
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }
        if (i != 46) {
            return super.matchN(moduleMethod, objArr, callContext);
        }
        callContext.values = objArr;
        callContext.proc = moduleMethod;
        callContext.pc = 5;
        return 0;
    }

    @Override // gnu.expr.ModuleBody
    public int match3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, CallContext callContext) {
        int i = moduleMethod.selector;
        if (i == 29) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.proc = moduleMethod;
            callContext.pc = 3;
            return 0;
        }
        if (i == 32) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.proc = moduleMethod;
            callContext.pc = 3;
            return 0;
        }
        if (i == 48) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.proc = moduleMethod;
            callContext.pc = 3;
            return 0;
        }
        if (i != 49) {
            switch (i) {
                case 18:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.value3 = obj3;
                    callContext.proc = moduleMethod;
                    callContext.pc = 3;
                    return 0;
                case 19:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.value3 = obj3;
                    callContext.proc = moduleMethod;
                    callContext.pc = 3;
                    return 0;
                case 20:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.value3 = obj3;
                    callContext.proc = moduleMethod;
                    callContext.pc = 3;
                    return 0;
                case 21:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.value3 = obj3;
                    callContext.proc = moduleMethod;
                    callContext.pc = 3;
                    return 0;
                case 22:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.value3 = obj3;
                    callContext.proc = moduleMethod;
                    callContext.pc = 3;
                    return 0;
                case 23:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.value3 = obj3;
                    callContext.proc = moduleMethod;
                    callContext.pc = 3;
                    return 0;
                case 24:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.value3 = obj3;
                    callContext.proc = moduleMethod;
                    callContext.pc = 3;
                    return 0;
                case 25:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.value3 = obj3;
                    callContext.proc = moduleMethod;
                    callContext.pc = 3;
                    return 0;
                case 26:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.value3 = obj3;
                    callContext.proc = moduleMethod;
                    callContext.pc = 3;
                    return 0;
                case 27:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.value3 = obj3;
                    callContext.proc = moduleMethod;
                    callContext.pc = 3;
                    return 0;
                default:
                    return super.match3(moduleMethod, obj, obj2, obj3, callContext);
            }
        }
        callContext.value1 = obj;
        callContext.value2 = obj2;
        callContext.value3 = obj3;
        callContext.proc = moduleMethod;
        callContext.pc = 3;
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x007f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object pregexpReadPattern(java.lang.Object r6, java.lang.Object r7, java.lang.Object r8) throws java.lang.Throwable {
        /*
            gnu.kawa.functions.NumberCompare r0 = kawa.standard.Scheme.numGEq
            java.lang.Object r0 = r0.apply2(r7, r8)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            if (r0 == r1) goto L1b
            gnu.mapping.SimpleSymbol r6 = gnu.kawa.slib.pregexp.Lit4
            gnu.mapping.SimpleSymbol r8 = gnu.kawa.slib.pregexp.Lit5
            gnu.lists.Pair r8 = gnu.lists.LList.list1(r8)
            gnu.lists.Pair r6 = gnu.lists.LList.list2(r6, r8)
            gnu.lists.Pair r6 = gnu.lists.LList.list2(r6, r7)
            goto L5c
        L1b:
            gnu.lists.LList r0 = gnu.lists.LList.Empty
        L1d:
            gnu.kawa.functions.NumberCompare r1 = kawa.standard.Scheme.numGEq
            java.lang.Object r1 = r1.apply2(r7, r8)
            r2 = r1
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.ClassCastException -> Lb0
            boolean r1 = r2.booleanValue()     // Catch: java.lang.ClassCastException -> Lb0
            r2 = 2
            r3 = 1
            java.lang.String r4 = "string-ref"
            if (r1 == 0) goto L34
            if (r1 == 0) goto L5d
            goto L4e
        L34:
            r1 = r6
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch: java.lang.ClassCastException -> La9
            r5 = r7
            java.lang.Number r5 = (java.lang.Number) r5     // Catch: java.lang.ClassCastException -> La2
            int r5 = r5.intValue()     // Catch: java.lang.ClassCastException -> La2
            char r1 = kawa.lib.strings.stringRef(r1, r5)
            gnu.text.Char r1 = gnu.text.Char.make(r1)
            gnu.text.Char r5 = gnu.kawa.slib.pregexp.Lit6
            boolean r1 = kawa.lib.characters.isChar$Eq(r1, r5)
            if (r1 == 0) goto L5d
        L4e:
            gnu.mapping.SimpleSymbol r6 = gnu.kawa.slib.pregexp.Lit4
            java.lang.Object r8 = pregexpReverse$Ex(r0)
            gnu.lists.Pair r6 = kawa.lib.lists.cons(r6, r8)
            gnu.lists.Pair r6 = gnu.lists.LList.list2(r6, r7)
        L5c:
            return r6
        L5d:
            r1 = r6
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch: java.lang.ClassCastException -> L9b
            r3 = r7
            java.lang.Number r3 = (java.lang.Number) r3     // Catch: java.lang.ClassCastException -> L94
            int r2 = r3.intValue()     // Catch: java.lang.ClassCastException -> L94
            char r1 = kawa.lib.strings.stringRef(r1, r2)
            gnu.text.Char r1 = gnu.text.Char.make(r1)
            gnu.text.Char r2 = gnu.kawa.slib.pregexp.Lit7
            boolean r1 = kawa.lib.characters.isChar$Eq(r1, r2)
            if (r1 == 0) goto L7f
            gnu.kawa.functions.AddOp r1 = gnu.kawa.functions.AddOp.$Pl
            gnu.math.IntNum r2 = gnu.kawa.slib.pregexp.Lit8
            java.lang.Object r7 = r1.apply2(r7, r2)
        L7f:
            java.lang.Object r7 = pregexpReadBranch(r6, r7, r8)
            gnu.expr.GenericProc r1 = kawa.lib.lists.car
            java.lang.Object r1 = r1.apply1(r7)
            gnu.lists.Pair r0 = kawa.lib.lists.cons(r1, r0)
            gnu.expr.GenericProc r1 = kawa.lib.lists.cadr
            java.lang.Object r7 = r1.apply1(r7)
            goto L1d
        L94:
            r6 = move-exception
            gnu.mapping.WrongType r8 = new gnu.mapping.WrongType
            r8.<init>(r6, r4, r2, r7)
            throw r8
        L9b:
            r7 = move-exception
            gnu.mapping.WrongType r8 = new gnu.mapping.WrongType
            r8.<init>(r7, r4, r3, r6)
            throw r8
        La2:
            r6 = move-exception
            gnu.mapping.WrongType r8 = new gnu.mapping.WrongType
            r8.<init>(r6, r4, r2, r7)
            throw r8
        La9:
            r7 = move-exception
            gnu.mapping.WrongType r8 = new gnu.mapping.WrongType
            r8.<init>(r7, r4, r3, r6)
            throw r8
        Lb0:
            r6 = move-exception
            gnu.mapping.WrongType r7 = new gnu.mapping.WrongType
            r8 = -2
            java.lang.String r0 = "x"
            r7.<init>(r6, r0, r8, r1)
            goto Lbc
        Lbb:
            throw r7
        Lbc:
            goto Lbb
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.slib.pregexp.pregexpReadPattern(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static Object pregexpReadBranch(Object obj, Object obj2, Object obj3) throws Throwable {
        Object objCons = LList.Empty;
        while (Scheme.numGEq.apply2(obj2, obj3) == Boolean.FALSE) {
            try {
                try {
                    char cStringRef = strings.stringRef((CharSequence) obj, ((Number) obj2).intValue());
                    boolean zIsChar$Eq = characters.isChar$Eq(Char.make(cStringRef), Lit7);
                    if (zIsChar$Eq) {
                        if (zIsChar$Eq) {
                            return LList.list2(lists.cons(Lit5, pregexpReverse$Ex(objCons)), obj2);
                        }
                        Object objPregexpReadPiece = pregexpReadPiece(obj, obj2, obj3);
                        objCons = lists.cons(lists.car.apply1(objPregexpReadPiece), objCons);
                        obj2 = lists.cadr.apply1(objPregexpReadPiece);
                    } else {
                        if (characters.isChar$Eq(Char.make(cStringRef), Lit6)) {
                            return LList.list2(lists.cons(Lit5, pregexpReverse$Ex(objCons)), obj2);
                        }
                        Object objPregexpReadPiece2 = pregexpReadPiece(obj, obj2, obj3);
                        objCons = lists.cons(lists.car.apply1(objPregexpReadPiece2), objCons);
                        obj2 = lists.cadr.apply1(objPregexpReadPiece2);
                    }
                } catch (ClassCastException e) {
                    throw new WrongType(e, "string-ref", 2, obj2);
                }
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "string-ref", 1, obj);
            }
        }
        return LList.list2(lists.cons(Lit5, pregexpReverse$Ex(objCons)), obj2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:?, code lost:
    
        return pregexpWrapQuantifierIfAny(gnu.lists.LList.list2(gnu.text.Char.make(r2), gnu.kawa.functions.AddOp.$Pl.apply2(r8, gnu.kawa.slib.pregexp.Lit8)), r7, r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object pregexpReadPiece(java.lang.Object r7, java.lang.Object r8, java.lang.Object r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.slib.pregexp.pregexpReadPiece(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static Object pregexpReadEscapedNumber(Object obj, Object obj2, Object obj3) throws Throwable {
        Object objApply2 = Scheme.numLss.apply2(AddOp.$Pl.apply2(obj2, Lit8), obj3);
        try {
            boolean zBooleanValue = ((Boolean) objApply2).booleanValue();
            if (!zBooleanValue) {
                return zBooleanValue ? Boolean.TRUE : Boolean.FALSE;
            }
            try {
                CharSequence charSequence = (CharSequence) obj;
                Object objApply22 = AddOp.$Pl.apply2(obj2, Lit8);
                try {
                    char cStringRef = strings.stringRef(charSequence, ((Number) objApply22).intValue());
                    boolean zIsCharNumeric = unicode.isCharNumeric(Char.make(cStringRef));
                    if (!zIsCharNumeric) {
                        return zIsCharNumeric ? Boolean.TRUE : Boolean.FALSE;
                    }
                    Object objApply23 = AddOp.$Pl.apply2(obj2, Lit16);
                    Pair pairList1 = LList.list1(Char.make(cStringRef));
                    while (Scheme.numGEq.apply2(objApply23, obj3) == Boolean.FALSE) {
                        try {
                            try {
                                char cStringRef2 = strings.stringRef((CharSequence) obj, ((Number) objApply23).intValue());
                                if (unicode.isCharNumeric(Char.make(cStringRef2))) {
                                    objApply23 = AddOp.$Pl.apply2(objApply23, Lit8);
                                    pairList1 = lists.cons(Char.make(cStringRef2), pairList1);
                                } else {
                                    Object objPregexpReverse$Ex = pregexpReverse$Ex(pairList1);
                                    try {
                                        return LList.list2(numbers.string$To$Number(strings.list$To$String((LList) objPregexpReverse$Ex)), objApply23);
                                    } catch (ClassCastException e) {
                                        throw new WrongType(e, "list->string", 1, objPregexpReverse$Ex);
                                    }
                                }
                            } catch (ClassCastException e2) {
                                throw new WrongType(e2, "string-ref", 2, objApply23);
                            }
                        } catch (ClassCastException e3) {
                            throw new WrongType(e3, "string-ref", 1, obj);
                        }
                    }
                    Object objPregexpReverse$Ex2 = pregexpReverse$Ex(pairList1);
                    try {
                        return LList.list2(numbers.string$To$Number(strings.list$To$String((LList) objPregexpReverse$Ex2)), objApply23);
                    } catch (ClassCastException e4) {
                        throw new WrongType(e4, "list->string", 1, objPregexpReverse$Ex2);
                    }
                } catch (ClassCastException e5) {
                    throw new WrongType(e5, "string-ref", 2, objApply22);
                }
            } catch (ClassCastException e6) {
                throw new WrongType(e6, "string-ref", 1, obj);
            }
        } catch (ClassCastException e7) {
            throw new WrongType(e7, "x", -2, objApply2);
        }
    }

    public static Object pregexpReadEscapedChar(Object obj, Object obj2, Object obj3) throws Throwable {
        Object objApply2 = Scheme.numLss.apply2(AddOp.$Pl.apply2(obj2, Lit8), obj3);
        try {
            boolean zBooleanValue = ((Boolean) objApply2).booleanValue();
            if (!zBooleanValue) {
                return zBooleanValue ? Boolean.TRUE : Boolean.FALSE;
            }
            try {
                CharSequence charSequence = (CharSequence) obj;
                Object objApply22 = AddOp.$Pl.apply2(obj2, Lit8);
                try {
                    char cStringRef = strings.stringRef(charSequence, ((Number) objApply22).intValue());
                    return Scheme.isEqv.apply2(Char.make(cStringRef), Lit25) != Boolean.FALSE ? LList.list2(Lit26, AddOp.$Pl.apply2(obj2, Lit16)) : Scheme.isEqv.apply2(Char.make(cStringRef), Lit27) != Boolean.FALSE ? LList.list2(Lit28, AddOp.$Pl.apply2(obj2, Lit16)) : Scheme.isEqv.apply2(Char.make(cStringRef), Lit29) != Boolean.FALSE ? LList.list2(Lit30, AddOp.$Pl.apply2(obj2, Lit16)) : Scheme.isEqv.apply2(Char.make(cStringRef), Lit31) != Boolean.FALSE ? LList.list2(Lit32, AddOp.$Pl.apply2(obj2, Lit16)) : Scheme.isEqv.apply2(Char.make(cStringRef), Lit33) != Boolean.FALSE ? LList.list2(Lit24, AddOp.$Pl.apply2(obj2, Lit16)) : Scheme.isEqv.apply2(Char.make(cStringRef), Lit34) != Boolean.FALSE ? LList.list2($Stpregexp$Mnreturn$Mnchar$St, AddOp.$Pl.apply2(obj2, Lit16)) : Scheme.isEqv.apply2(Char.make(cStringRef), Lit35) != Boolean.FALSE ? LList.list2(Lit36, AddOp.$Pl.apply2(obj2, Lit16)) : Scheme.isEqv.apply2(Char.make(cStringRef), Lit37) != Boolean.FALSE ? LList.list2(Lit38, AddOp.$Pl.apply2(obj2, Lit16)) : Scheme.isEqv.apply2(Char.make(cStringRef), Lit39) != Boolean.FALSE ? LList.list2($Stpregexp$Mntab$Mnchar$St, AddOp.$Pl.apply2(obj2, Lit16)) : Scheme.isEqv.apply2(Char.make(cStringRef), Lit40) != Boolean.FALSE ? LList.list2(Lit41, AddOp.$Pl.apply2(obj2, Lit16)) : Scheme.isEqv.apply2(Char.make(cStringRef), Lit42) != Boolean.FALSE ? LList.list2(Lit43, AddOp.$Pl.apply2(obj2, Lit16)) : LList.list2(Char.make(cStringRef), AddOp.$Pl.apply2(obj2, Lit16));
                } catch (ClassCastException e) {
                    throw new WrongType(e, "string-ref", 2, objApply22);
                }
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "string-ref", 1, obj);
            }
        } catch (ClassCastException e3) {
            throw new WrongType(e3, "x", -2, objApply2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0087, code lost:
    
        if (r11 != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a9, code lost:
    
        if (kawa.lib.characters.isChar$Eq(gnu.text.Char.make(kawa.lib.strings.stringRef(r9, ((java.lang.Number) r11).intValue())), gnu.kawa.slib.pregexp.Lit46) == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b6, code lost:
    
        r9 = pregexpReverse$Ex(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00bc, code lost:
    
        r9 = kawa.lib.misc.string$To$Symbol(kawa.lib.strings.list$To$String((gnu.lists.LList) r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c6, code lost:
    
        if (r1 == java.lang.Boolean.FALSE) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        r9 = gnu.lists.LList.list2(gnu.kawa.slib.pregexp.Lit17, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00db, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e3, code lost:
    
        throw new gnu.mapping.WrongType(r10, "list->string", 1, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:?, code lost:
    
        return pregexpError$V(new java.lang.Object[]{gnu.kawa.slib.pregexp.Lit45});
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:?, code lost:
    
        return gnu.lists.LList.list2(r9, gnu.kawa.functions.AddOp.$Pl.apply2(r10, gnu.kawa.slib.pregexp.Lit16));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object pregexpReadPosixCharClass(java.lang.Object r9, java.lang.Object r10, java.lang.Object r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.slib.pregexp.pregexpReadPosixCharClass(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static Object pregexpReadClusterType(Object obj, Object obj2, Object obj3) throws Throwable {
        char cStringRef;
        try {
            try {
                if (Scheme.isEqv.apply2(Char.make(strings.stringRef((CharSequence) obj, ((Number) obj2).intValue())), Lit47) == Boolean.FALSE) {
                    return LList.list2(Lit63, obj2);
                }
                Object objApply2 = AddOp.$Pl.apply2(obj2, Lit8);
                try {
                    try {
                        char cStringRef2 = strings.stringRef((CharSequence) obj, ((Number) objApply2).intValue());
                        if (Scheme.isEqv.apply2(Char.make(cStringRef2), Lit44) != Boolean.FALSE) {
                            return LList.list2(LList.Empty, AddOp.$Pl.apply2(objApply2, Lit8));
                        }
                        if (Scheme.isEqv.apply2(Char.make(cStringRef2), Lit48) != Boolean.FALSE) {
                            return LList.list2(Lit49, AddOp.$Pl.apply2(objApply2, Lit8));
                        }
                        if (Scheme.isEqv.apply2(Char.make(cStringRef2), Lit50) != Boolean.FALSE) {
                            return LList.list2(Lit51, AddOp.$Pl.apply2(objApply2, Lit8));
                        }
                        if (Scheme.isEqv.apply2(Char.make(cStringRef2), Lit52) != Boolean.FALSE) {
                            return LList.list2(Lit53, AddOp.$Pl.apply2(objApply2, Lit8));
                        }
                        if (Scheme.isEqv.apply2(Char.make(cStringRef2), Lit54) != Boolean.FALSE) {
                            try {
                                CharSequence charSequence = (CharSequence) obj;
                                Object objApply22 = AddOp.$Pl.apply2(objApply2, Lit8);
                                try {
                                    char cStringRef3 = strings.stringRef(charSequence, ((Number) objApply22).intValue());
                                    return LList.list2(Scheme.isEqv.apply2(Char.make(cStringRef3), Lit48) != Boolean.FALSE ? Lit55 : Scheme.isEqv.apply2(Char.make(cStringRef3), Lit50) != Boolean.FALSE ? Lit56 : pregexpError$V(new Object[]{Lit57}), AddOp.$Pl.apply2(objApply2, Lit16));
                                } catch (ClassCastException e) {
                                    throw new WrongType(e, "string-ref", 2, objApply22);
                                }
                            } catch (ClassCastException e2) {
                                throw new WrongType(e2, "string-ref", 1, obj);
                            }
                        }
                        LList lListCons = LList.Empty;
                        Boolean bool = Boolean.FALSE;
                        while (true) {
                            try {
                                try {
                                    cStringRef = strings.stringRef((CharSequence) obj, ((Number) objApply2).intValue());
                                    if (Scheme.isEqv.apply2(Char.make(cStringRef), Lit58) == Boolean.FALSE) {
                                        if (Scheme.isEqv.apply2(Char.make(cStringRef), Lit59) == Boolean.FALSE) {
                                            if (Scheme.isEqv.apply2(Char.make(cStringRef), Lit62) == Boolean.FALSE) {
                                                break;
                                            }
                                            $Stpregexp$Mnspace$Mnsensitive$Qu$St = bool;
                                            objApply2 = AddOp.$Pl.apply2(objApply2, Lit8);
                                            bool = Boolean.FALSE;
                                        } else {
                                            objApply2 = AddOp.$Pl.apply2(objApply2, Lit8);
                                            lListCons = lists.cons(bool != Boolean.FALSE ? Lit60 : Lit61, lListCons);
                                            bool = Boolean.FALSE;
                                        }
                                    } else {
                                        objApply2 = AddOp.$Pl.apply2(objApply2, Lit8);
                                        bool = Boolean.TRUE;
                                    }
                                } catch (ClassCastException e3) {
                                    throw new WrongType(e3, "string-ref", 2, objApply2);
                                }
                            } catch (ClassCastException e4) {
                                throw new WrongType(e4, "string-ref", 1, obj);
                            }
                        }
                        return Scheme.isEqv.apply2(Char.make(cStringRef), Lit44) != Boolean.FALSE ? LList.list2(lListCons, AddOp.$Pl.apply2(objApply2, Lit8)) : pregexpError$V(new Object[]{Lit57});
                    } catch (ClassCastException e5) {
                        throw new WrongType(e5, "string-ref", 2, objApply2);
                    }
                } catch (ClassCastException e6) {
                    throw new WrongType(e6, "string-ref", 1, obj);
                }
            } catch (ClassCastException e7) {
                throw new WrongType(e7, "string-ref", 2, obj2);
            }
        } catch (ClassCastException e8) {
            throw new WrongType(e8, "string-ref", 1, obj);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0060, code lost:
    
        if (r6 != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0066, code lost:
    
        if (kawa.lib.lists.isNull(r2) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0075, code lost:
    
        r4 = kawa.lib.lists.cdr.apply1(r2);
        r1 = gnu.lists.LList.list2(kawa.lib.lists.car.apply1(r2), r1);
        r2 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0092, code lost:
    
        return pregexpError$V(new java.lang.Object[]{gnu.kawa.slib.pregexp.Lit64});
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:?, code lost:
    
        return gnu.lists.LList.list2(r1, gnu.kawa.functions.AddOp.$Pl.apply2(r5, gnu.kawa.slib.pregexp.Lit8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004e, code lost:
    
        if (kawa.lib.characters.isChar$Eq(gnu.text.Char.make(kawa.lib.strings.stringRef((java.lang.CharSequence) r4, ((java.lang.Number) r5).intValue())), gnu.kawa.slib.pregexp.Lit6) != false) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object pregexpReadSubpattern(java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "string-ref"
            java.lang.Object r1 = gnu.kawa.slib.pregexp.$Stpregexp$Mnspace$Mnsensitive$Qu$St
            java.lang.Object r5 = pregexpReadClusterType(r4, r5, r6)
            gnu.expr.GenericProc r2 = kawa.lib.lists.car
            java.lang.Object r2 = r2.apply1(r5)
            gnu.expr.GenericProc r3 = kawa.lib.lists.cadr
            java.lang.Object r5 = r3.apply1(r5)
            java.lang.Object r5 = pregexpReadPattern(r4, r5, r6)
            gnu.kawa.slib.pregexp.$Stpregexp$Mnspace$Mnsensitive$Qu$St = r1
            gnu.expr.GenericProc r1 = kawa.lib.lists.car
            java.lang.Object r1 = r1.apply1(r5)
            gnu.expr.GenericProc r3 = kawa.lib.lists.cadr
            java.lang.Object r5 = r3.apply1(r5)
            gnu.kawa.functions.NumberCompare r3 = kawa.standard.Scheme.numLss
            java.lang.Object r6 = r3.apply2(r5, r6)
            r3 = r6
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.lang.ClassCastException -> L93
            boolean r6 = r3.booleanValue()     // Catch: java.lang.ClassCastException -> L93
            r3 = 1
            if (r6 == 0) goto L60
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: java.lang.ClassCastException -> L59
            r6 = r5
            java.lang.Number r6 = (java.lang.Number) r6     // Catch: java.lang.ClassCastException -> L51
            int r6 = r6.intValue()     // Catch: java.lang.ClassCastException -> L51
            char r4 = kawa.lib.strings.stringRef(r4, r6)
            gnu.text.Char r4 = gnu.text.Char.make(r4)
            gnu.text.Char r6 = gnu.kawa.slib.pregexp.Lit6
            boolean r4 = kawa.lib.characters.isChar$Eq(r4, r6)
            if (r4 == 0) goto L87
            goto L62
        L51:
            r4 = move-exception
            gnu.mapping.WrongType r6 = new gnu.mapping.WrongType
            r1 = 2
            r6.<init>(r4, r0, r1, r5)
            throw r6
        L59:
            r5 = move-exception
            gnu.mapping.WrongType r6 = new gnu.mapping.WrongType
            r6.<init>(r5, r0, r3, r4)
            throw r6
        L60:
            if (r6 == 0) goto L87
        L62:
            boolean r4 = kawa.lib.lists.isNull(r2)
            if (r4 == 0) goto L75
            gnu.kawa.functions.AddOp r4 = gnu.kawa.functions.AddOp.$Pl
            gnu.math.IntNum r6 = gnu.kawa.slib.pregexp.Lit8
            java.lang.Object r4 = r4.apply2(r5, r6)
            gnu.lists.Pair r4 = gnu.lists.LList.list2(r1, r4)
            goto L92
        L75:
            gnu.expr.GenericProc r4 = kawa.lib.lists.cdr
            java.lang.Object r4 = r4.apply1(r2)
            gnu.expr.GenericProc r6 = kawa.lib.lists.car
            java.lang.Object r6 = r6.apply1(r2)
            gnu.lists.Pair r1 = gnu.lists.LList.list2(r6, r1)
            r2 = r4
            goto L62
        L87:
            java.lang.Object[] r4 = new java.lang.Object[r3]
            r5 = 0
            gnu.mapping.SimpleSymbol r6 = gnu.kawa.slib.pregexp.Lit64
            r4[r5] = r6
            java.lang.Object r4 = pregexpError$V(r4)
        L92:
            return r4
        L93:
            r4 = move-exception
            gnu.mapping.WrongType r5 = new gnu.mapping.WrongType
            r0 = -2
            java.lang.String r1 = "x"
            r5.<init>(r4, r1, r0, r6)
            goto L9f
        L9e:
            throw r5
        L9f:
            goto L9e
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.slib.pregexp.pregexpReadSubpattern(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object pregexpWrapQuantifierIfAny(java.lang.Object r10, java.lang.Object r11, java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.slib.pregexp.pregexpWrapQuantifierIfAny(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object pregexpReadNums(java.lang.Object r10, java.lang.Object r11, java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.slib.pregexp.pregexpReadNums(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static Object pregexpInvertCharList(Object obj) throws Throwable {
        Object objApply1 = lists.car.apply1(obj);
        try {
            ((Pair) objApply1).setCar(Lit79);
            return obj;
        } catch (ClassCastException e) {
            throw new WrongType(e, "set-car!", 1, objApply1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0120 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object pregexpReadCharList(java.lang.Object r9, java.lang.Object r10, java.lang.Object r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.slib.pregexp.pregexpReadCharList(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static Object pregexpStringMatch(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) throws Throwable {
        try {
            int iStringLength = strings.stringLength((CharSequence) obj);
            if (Scheme.numGrt.apply2(Integer.valueOf(iStringLength), obj4) != Boolean.FALSE) {
                return Scheme.applyToArgs.apply1(obj6);
            }
            Object objApply2 = Lit73;
            while (Scheme.numGEq.apply2(objApply2, Integer.valueOf(iStringLength)) == Boolean.FALSE) {
                if (Scheme.numGEq.apply2(obj3, obj4) != Boolean.FALSE) {
                    return Scheme.applyToArgs.apply1(obj6);
                }
                try {
                    try {
                        try {
                            try {
                                if (characters.isChar$Eq(Char.make(strings.stringRef((CharSequence) obj, ((Number) objApply2).intValue())), Char.make(strings.stringRef((CharSequence) obj2, ((Number) obj3).intValue())))) {
                                    objApply2 = AddOp.$Pl.apply2(objApply2, Lit8);
                                    obj3 = AddOp.$Pl.apply2(obj3, Lit8);
                                } else {
                                    return Scheme.applyToArgs.apply1(obj6);
                                }
                            } catch (ClassCastException e) {
                                throw new WrongType(e, "string-ref", 2, obj3);
                            }
                        } catch (ClassCastException e2) {
                            throw new WrongType(e2, "string-ref", 1, obj2);
                        }
                    } catch (ClassCastException e3) {
                        throw new WrongType(e3, "string-ref", 2, objApply2);
                    }
                } catch (ClassCastException e4) {
                    throw new WrongType(e4, "string-ref", 1, obj);
                }
            }
            return Scheme.applyToArgs.apply2(obj5, obj3);
        } catch (ClassCastException e5) {
            throw new WrongType(e5, "string-length", 1, obj);
        }
    }

    public static boolean isPregexpCharWord(Object obj) {
        try {
            boolean zIsCharAlphabetic = unicode.isCharAlphabetic((Char) obj);
            if (zIsCharAlphabetic) {
                return zIsCharAlphabetic;
            }
            try {
                boolean zIsCharNumeric = unicode.isCharNumeric((Char) obj);
                if (zIsCharNumeric) {
                    return zIsCharNumeric;
                }
                try {
                    return characters.isChar$Eq((Char) obj, Lit84);
                } catch (ClassCastException e) {
                    throw new WrongType(e, "char=?", 1, obj);
                }
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "char-numeric?", 1, obj);
            }
        } catch (ClassCastException e3) {
            throw new WrongType(e3, "char-alphabetic?", 1, obj);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0031, code lost:
    
        if (r9 != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0018, code lost:
    
        if (r2 != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:?, code lost:
    
        return java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:?, code lost:
    
        return java.lang.Boolean.FALSE;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object isPregexpAtWordBoundary(java.lang.Object r7, java.lang.Object r8, java.lang.Object r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.slib.pregexp.isPregexpAtWordBoundary(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // gnu.expr.ModuleBody
    public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
        int i = moduleMethod.selector;
        if (i == 33) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i == 34) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i != 47) {
            return super.match2(moduleMethod, obj, obj2, callContext);
        }
        callContext.value1 = obj;
        callContext.value2 = obj2;
        callContext.proc = moduleMethod;
        callContext.pc = 2;
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x015b, code lost:
    
        if (kawa.lib.rnrs.unicode.isCharWhitespace((gnu.text.Char) r11) != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x016c, code lost:
    
        if (r10 != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x01f2, code lost:
    
        if (kawa.lib.rnrs.unicode.isCharNumeric((gnu.text.Char) r11) != false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0203, code lost:
    
        if (r12 != 0) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x020d, code lost:
    
        if (r12 != 0) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0217, code lost:
    
        if (r10 != false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
    
        if (r12 != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x027e, code lost:
    
        if (r12 != false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0291, code lost:
    
        if (r12 != false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x029c, code lost:
    
        if (kawa.lib.characters.isChar$Eq((gnu.text.Char) r11, gnu.kawa.slib.pregexp.Lit84) != false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x02c9, code lost:
    
        if (r12 != false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x02de, code lost:
    
        if (r12 != false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
    
        if (kawa.lib.rnrs.unicode.isCharNumeric((gnu.text.Char) r11) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x02ec, code lost:
    
        if (r12 != false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x02fa, code lost:
    
        if (r12 != false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0308, code lost:
    
        if (r12 != false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0316, code lost:
    
        if (r12 != false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0321, code lost:
    
        if (kawa.lib.rnrs.unicode.isCharCi$Eq((gnu.text.Char) r11, gnu.kawa.slib.pregexp.Lit98) != false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:?, code lost:
    
        return java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:?, code lost:
    
        return java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:?, code lost:
    
        return java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:?, code lost:
    
        return java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:?, code lost:
    
        return java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:?, code lost:
    
        return java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:?, code lost:
    
        return java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:?, code lost:
    
        return java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:?, code lost:
    
        return java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:?, code lost:
    
        return java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:?, code lost:
    
        return java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:?, code lost:
    
        return java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c5, code lost:
    
        if (r12 != false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d9, code lost:
    
        if (kawa.lib.characters.isChar$Eq(r11, (gnu.text.Char) r12) != false) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object isPregexpCheckIfInCharClass(java.lang.Object r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 864
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.slib.pregexp.isPregexpCheckIfInCharClass(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static Object pregexpListRef(Object obj, Object obj2) throws Throwable {
        Object objApply2 = Lit73;
        while (!lists.isNull(obj)) {
            if (Scheme.numEqu.apply2(objApply2, obj2) != Boolean.FALSE) {
                return lists.car.apply1(obj);
            }
            obj = lists.cdr.apply1(obj);
            objApply2 = AddOp.$Pl.apply2(objApply2, Lit8);
        }
        return Boolean.FALSE;
    }

    public static Object pregexpMakeBackrefList(Object obj) {
        return lambda1sub(obj);
    }

    public static Object lambda1sub(Object obj) throws Throwable {
        if (!lists.isPair(obj)) {
            return LList.Empty;
        }
        Object objApply1 = lists.car.apply1(obj);
        Object objLambda1sub = lambda1sub(lists.cdr.apply1(obj));
        return Scheme.isEqv.apply2(objApply1, Lit100) != Boolean.FALSE ? lists.cons(lists.cons(obj, Boolean.FALSE), objLambda1sub) : append.append$V(new Object[]{lambda1sub(objApply1), objLambda1sub});
    }

    /* compiled from: pregexp.scm */
    public class frame extends ModuleBody {
        Object backrefs;
        Object case$Mnsensitive$Qu;
        Procedure identity;
        Object n;
        Object s;
        Object sn;
        Object start;

        public frame() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 15, pregexp.Lit112, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:460");
            this.identity = moduleMethod;
        }

        public static Object lambda2identity(Object obj) {
            return obj;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            return moduleMethod.selector == 15 ? lambda2identity(obj) : super.apply1(moduleMethod, obj);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            if (moduleMethod.selector != 15) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }

        static Boolean lambda4() {
            return Boolean.FALSE;
        }

        /* JADX WARN: Code restructure failed: missing block: B:198:0x056d, code lost:
        
            r1.old = r8.case$Mnsensitive$Qu;
            r8.case$Mnsensitive$Qu = kawa.standard.Scheme.isEqv.apply2(kawa.lib.lists.car.apply1(r1.re$1), gnu.kawa.slib.pregexp.Lit60);
         */
        /* JADX WARN: Code restructure failed: missing block: B:258:?, code lost:
        
            return kawa.standard.Scheme.applyToArgs.apply2(r1.sk, gnu.kawa.functions.AddOp.$Pl.apply2(r1.i, gnu.kawa.slib.pregexp.Lit8));
         */
        /* JADX WARN: Code restructure failed: missing block: B:259:?, code lost:
        
            return kawa.standard.Scheme.applyToArgs.apply1(r1.fk);
         */
        /* JADX WARN: Code restructure failed: missing block: B:285:?, code lost:
        
            return lambda3sub(kawa.lib.lists.cadr.apply1(r1.re$1), r1.i, r1.lambda$Fn11, r1.lambda$Fn12);
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0116, code lost:
        
            if (r8.case$Mnsensitive$Qu == java.lang.Boolean.FALSE) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0118, code lost:
        
            r9 = kawa.lib.characters.char$Eq$Qu;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x011b, code lost:
        
            r9 = kawa.lib.rnrs.unicode.char$Mnci$Eq$Qu;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x011d, code lost:
        
            r0 = r8.s;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x011f, code lost:
        
            r0 = (java.lang.CharSequence) r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0121, code lost:
        
            r12 = r1.i;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x013a, code lost:
        
            if (r9.apply2(gnu.text.Char.make(kawa.lib.strings.stringRef(r0, ((java.lang.Number) r12).intValue())), r1.re$1) == java.lang.Boolean.FALSE) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x015a, code lost:
        
            r9 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0160, code lost:
        
            throw new gnu.mapping.WrongType(r9, "string-ref", 2, r12);
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x0161, code lost:
        
            r9 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0167, code lost:
        
            throw new gnu.mapping.WrongType(r9, "string-ref", 1, r0);
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:109:0x027e  */
        /* JADX WARN: Removed duplicated region for block: B:201:0x05a3  */
        /* JADX WARN: Removed duplicated region for block: B:221:0x0609  */
        /* JADX WARN: Removed duplicated region for block: B:222:0x0614  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x01d6  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x01fe A[ADDED_TO_REGION] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object lambda3sub(java.lang.Object r9, java.lang.Object r10, java.lang.Object r11, java.lang.Object r12) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 1590
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.slib.pregexp.frame.lambda3sub(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
        }
    }

    public static Object pregexpMatchPositionsAux(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) throws Throwable {
        frame frameVar = new frame();
        frameVar.s = obj2;
        frameVar.sn = obj3;
        frameVar.start = obj4;
        frameVar.n = obj5;
        Procedure procedure = frameVar.identity;
        Object objPregexpMakeBackrefList = pregexpMakeBackrefList(obj);
        frameVar.case$Mnsensitive$Qu = Boolean.TRUE;
        frameVar.backrefs = objPregexpMakeBackrefList;
        frameVar.identity = procedure;
        frameVar.lambda3sub(obj, obj6, frameVar.identity, lambda$Fn1);
        Object obj7 = frameVar.backrefs;
        Object objMake = LList.Empty;
        while (obj7 != LList.Empty) {
            try {
                Pair pair = (Pair) obj7;
                Object cdr = pair.getCdr();
                objMake = Pair.make(lists.cdr.apply1(pair.getCar()), objMake);
                obj7 = cdr;
            } catch (ClassCastException e) {
                throw new WrongType(e, "arg0", -2, obj7);
            }
        }
        LList lListReverseInPlace = LList.reverseInPlace(objMake);
        Object objApply1 = lists.car.apply1(lListReverseInPlace);
        return objApply1 != Boolean.FALSE ? lListReverseInPlace : objApply1;
    }

    @Override // gnu.expr.ModuleBody
    public int match0(ModuleMethod moduleMethod, CallContext callContext) {
        switch (moduleMethod.selector) {
            case 36:
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            case 37:
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            case 38:
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            case 39:
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            case 40:
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            case 41:
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            default:
                return super.match0(moduleMethod, callContext);
        }
    }

    /* compiled from: pregexp.scm */
    public class frame0 extends ModuleBody {
        boolean could$Mnloop$Mninfinitely$Qu;
        Object fk;
        Object i;
        final ModuleMethod lambda$Fn11;
        final ModuleMethod lambda$Fn12;
        final ModuleMethod lambda$Fn2;
        final ModuleMethod lambda$Fn3;
        final ModuleMethod lambda$Fn4;
        final ModuleMethod lambda$Fn5;
        boolean maximal$Qu;
        Object old;
        Object p;
        Object q;
        Object re;
        Object re$1;
        Object sk;
        frame staticLink;

        public frame0() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 9, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:513");
            this.lambda$Fn2 = moduleMethod;
            ModuleMethod moduleMethod2 = new ModuleMethod(this, 10, null, 0);
            moduleMethod2.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:514");
            this.lambda$Fn3 = moduleMethod2;
            ModuleMethod moduleMethod3 = new ModuleMethod(this, 11, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod3.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:541");
            this.lambda$Fn4 = moduleMethod3;
            ModuleMethod moduleMethod4 = new ModuleMethod(this, 12, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod4.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:545");
            this.lambda$Fn5 = moduleMethod4;
            ModuleMethod moduleMethod5 = new ModuleMethod(this, 13, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod5.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:587");
            this.lambda$Fn11 = moduleMethod5;
            ModuleMethod moduleMethod6 = new ModuleMethod(this, 14, null, 0);
            moduleMethod6.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:590");
            this.lambda$Fn12 = moduleMethod6;
        }

        public Object lambda5loupOneOfChars(Object obj) {
            frame1 frame1Var = new frame1();
            frame1Var.staticLink = this;
            frame1Var.chars = obj;
            return lists.isNull(frame1Var.chars) ? Scheme.applyToArgs.apply1(this.fk) : this.staticLink.lambda3sub(lists.car.apply1(frame1Var.chars), this.i, this.sk, frame1Var.lambda$Fn13);
        }

        Object lambda9(Object obj) {
            return Scheme.applyToArgs.apply1(this.fk);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 9:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 10:
                default:
                    return super.match1(moduleMethod, obj, callContext);
                case 11:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 12:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 13:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
            }
        }

        Object lambda10() {
            return Scheme.applyToArgs.apply2(this.sk, AddOp.$Pl.apply2(this.i, pregexp.Lit8));
        }

        @Override // gnu.expr.ModuleBody
        public int match0(ModuleMethod moduleMethod, CallContext callContext) {
            int i = moduleMethod.selector;
            if (i == 10) {
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            }
            if (i != 14) {
                return super.match0(moduleMethod, callContext);
            }
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }

        public Object lambda6loupSeq(Object obj, Object obj2) {
            frame2 frame2Var = new frame2();
            frame2Var.staticLink = this;
            frame2Var.res = obj;
            return lists.isNull(frame2Var.res) ? Scheme.applyToArgs.apply2(this.sk, obj2) : this.staticLink.lambda3sub(lists.car.apply1(frame2Var.res), obj2, frame2Var.lambda$Fn14, this.fk);
        }

        public Object lambda7loupOr(Object obj) {
            frame3 frame3Var = new frame3();
            frame3Var.staticLink = this;
            frame3Var.res = obj;
            return lists.isNull(frame3Var.res) ? Scheme.applyToArgs.apply1(this.fk) : this.staticLink.lambda3sub(lists.car.apply1(frame3Var.res), this.i, frame3Var.lambda$Fn15, frame3Var.lambda$Fn16);
        }

        Object lambda11(Object obj) {
            return Scheme.applyToArgs.apply2(this.sk, obj);
        }

        Object lambda12(Object obj) throws Throwable {
            Object objAssv = lists.assv(this.re$1, this.staticLink.backrefs);
            try {
                ((Pair) objAssv).setCdr(lists.cons(this.i, obj));
                return Scheme.applyToArgs.apply2(this.sk, obj);
            } catch (ClassCastException e) {
                throw new WrongType(e, "set-cdr!", 1, objAssv);
            }
        }

        static Boolean lambda13() {
            return Boolean.FALSE;
        }

        static Boolean lambda14() {
            return Boolean.FALSE;
        }

        static Boolean lambda15() {
            return Boolean.FALSE;
        }

        static Boolean lambda16() {
            return Boolean.FALSE;
        }

        static Boolean lambda17() {
            return Boolean.FALSE;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            switch (moduleMethod.selector) {
                case 9:
                    return lambda9(obj);
                case 10:
                default:
                    return super.apply1(moduleMethod, obj);
                case 11:
                    return lambda11(obj);
                case 12:
                    return lambda12(obj);
                case 13:
                    return lambda18(obj);
            }
        }

        Object lambda18(Object obj) {
            this.staticLink.case$Mnsensitive$Qu = this.old;
            return Scheme.applyToArgs.apply2(this.sk, obj);
        }

        @Override // gnu.expr.ModuleBody
        public Object apply0(ModuleMethod moduleMethod) {
            int i = moduleMethod.selector;
            if (i != 10) {
                return i != 14 ? super.apply0(moduleMethod) : lambda19();
            }
            return lambda10();
        }

        Object lambda19() {
            this.staticLink.case$Mnsensitive$Qu = this.old;
            return Scheme.applyToArgs.apply1(this.fk);
        }

        public Object lambda8loupP(Object obj, Object obj2) {
            frame4 frame4Var = new frame4();
            frame4Var.staticLink = this;
            frame4Var.k = obj;
            frame4Var.i = obj2;
            if (Scheme.numLss.apply2(frame4Var.k, this.p) != Boolean.FALSE) {
                return this.staticLink.lambda3sub(this.re, frame4Var.i, frame4Var.lambda$Fn17, this.fk);
            }
            frame4Var.q = this.q != Boolean.FALSE ? AddOp.$Mn.apply2(this.q, this.p) : this.q;
            return frame4Var.lambda24loupQ(pregexp.Lit73, frame4Var.i);
        }
    }

    /* compiled from: pregexp.scm */
    public class frame1 extends ModuleBody {
        Object chars;
        final ModuleMethod lambda$Fn13;
        frame0 staticLink;

        public frame1() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 1, null, 0);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:508");
            this.lambda$Fn13 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply0(ModuleMethod moduleMethod) {
            return moduleMethod.selector == 1 ? lambda20() : super.apply0(moduleMethod);
        }

        @Override // gnu.expr.ModuleBody
        public int match0(ModuleMethod moduleMethod, CallContext callContext) {
            if (moduleMethod.selector != 1) {
                return super.match0(moduleMethod, callContext);
            }
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }

        Object lambda20() {
            return this.staticLink.lambda5loupOneOfChars(lists.cdr.apply1(this.chars));
        }
    }

    /* compiled from: pregexp.scm */
    public class frame2 extends ModuleBody {
        final ModuleMethod lambda$Fn14;
        Object res;
        frame0 staticLink;

        public frame2() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 2, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:519");
            this.lambda$Fn14 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            return moduleMethod.selector == 2 ? lambda21(obj) : super.apply1(moduleMethod, obj);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            if (moduleMethod.selector != 2) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }

        Object lambda21(Object obj) {
            return this.staticLink.lambda6loupSeq(lists.cdr.apply1(this.res), obj);
        }
    }

    /* compiled from: pregexp.scm */
    public class frame3 extends ModuleBody {
        final ModuleMethod lambda$Fn15;
        final ModuleMethod lambda$Fn16;
        Object res;
        frame0 staticLink;

        public frame3() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 3, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:526");
            this.lambda$Fn15 = moduleMethod;
            ModuleMethod moduleMethod2 = new ModuleMethod(this, 4, null, 0);
            moduleMethod2.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:529");
            this.lambda$Fn16 = moduleMethod2;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            return moduleMethod.selector == 3 ? lambda22(obj) : super.apply1(moduleMethod, obj);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            if (moduleMethod.selector != 3) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }

        Object lambda22(Object obj) throws Throwable {
            Object objApply2 = Scheme.applyToArgs.apply2(this.staticLink.sk, obj);
            return objApply2 != Boolean.FALSE ? objApply2 : this.staticLink.lambda7loupOr(lists.cdr.apply1(this.res));
        }

        @Override // gnu.expr.ModuleBody
        public Object apply0(ModuleMethod moduleMethod) {
            return moduleMethod.selector == 4 ? lambda23() : super.apply0(moduleMethod);
        }

        Object lambda23() {
            return this.staticLink.lambda7loupOr(lists.cdr.apply1(this.res));
        }

        @Override // gnu.expr.ModuleBody
        public int match0(ModuleMethod moduleMethod, CallContext callContext) {
            if (moduleMethod.selector != 4) {
                return super.match0(moduleMethod, callContext);
            }
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }
    }

    @Override // gnu.expr.ModuleBody
    public Object apply0(ModuleMethod moduleMethod) {
        switch (moduleMethod.selector) {
            case 36:
                return frame.lambda4();
            case 37:
                return frame0.lambda13();
            case 38:
                return frame0.lambda14();
            case 39:
                return frame0.lambda15();
            case 40:
                return frame0.lambda16();
            case 41:
                return frame0.lambda17();
            default:
                return super.apply0(moduleMethod);
        }
    }

    /* compiled from: pregexp.scm */
    public class frame4 extends ModuleBody {
        Object i;
        Object k;
        final ModuleMethod lambda$Fn17;
        Object q;
        frame0 staticLink;

        public frame4() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 8, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:602");
            this.lambda$Fn17 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            return moduleMethod.selector == 8 ? lambda25(obj) : super.apply1(moduleMethod, obj);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            if (moduleMethod.selector != 8) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }

        Object lambda25(Object obj) {
            if (!this.staticLink.could$Mnloop$Mninfinitely$Qu ? this.staticLink.could$Mnloop$Mninfinitely$Qu : Scheme.numEqu.apply2(obj, this.i) != Boolean.FALSE) {
                pregexp.pregexpError$V(new Object[]{pregexp.Lit101, pregexp.Lit110});
            }
            return this.staticLink.lambda8loupP(AddOp.$Pl.apply2(this.k, pregexp.Lit8), obj);
        }

        public Object lambda24loupQ(Object obj, Object obj2) {
            frame5 frame5Var = new frame5();
            frame5Var.staticLink = this;
            frame5Var.k = obj;
            frame5Var.i = obj2;
            frame5Var.fk = frame5Var.fk;
            if (this.q == Boolean.FALSE ? this.q != Boolean.FALSE : Scheme.numGEq.apply2(frame5Var.k, this.q) != Boolean.FALSE) {
                return frame5Var.lambda26fk();
            }
            if (this.staticLink.maximal$Qu) {
                return this.staticLink.staticLink.lambda3sub(this.staticLink.re, frame5Var.i, frame5Var.lambda$Fn18, frame5Var.fk);
            }
            Object objLambda26fk = frame5Var.lambda26fk();
            return objLambda26fk != Boolean.FALSE ? objLambda26fk : this.staticLink.staticLink.lambda3sub(this.staticLink.re, frame5Var.i, frame5Var.lambda$Fn19, frame5Var.fk);
        }
    }

    /* compiled from: pregexp.scm */
    public class frame5 extends ModuleBody {
        Procedure fk;
        Object i;
        Object k;
        final ModuleMethod lambda$Fn18;
        final ModuleMethod lambda$Fn19;
        frame4 staticLink;

        public frame5() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 5, pregexp.Lit111, 0);
            moduleMethod.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:612");
            this.fk = moduleMethod;
            ModuleMethod moduleMethod2 = new ModuleMethod(this, 6, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod2.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:617");
            this.lambda$Fn18 = moduleMethod2;
            ModuleMethod moduleMethod3 = new ModuleMethod(this, 7, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod3.setProperty("source-location", "/u2/home/jis/ai2-kawa/gnu/kawa/slib/pregexp.scm:628");
            this.lambda$Fn19 = moduleMethod3;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply0(ModuleMethod moduleMethod) {
            return moduleMethod.selector == 5 ? lambda26fk() : super.apply0(moduleMethod);
        }

        @Override // gnu.expr.ModuleBody
        public int match0(ModuleMethod moduleMethod, CallContext callContext) {
            if (moduleMethod.selector != 5) {
                return super.match0(moduleMethod, callContext);
            }
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }

        public Object lambda26fk() {
            return Scheme.applyToArgs.apply2(this.staticLink.staticLink.sk, this.i);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            int i = moduleMethod.selector;
            if (i == 6) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i != 7) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }

        Object lambda27(Object obj) {
            if (!this.staticLink.staticLink.could$Mnloop$Mninfinitely$Qu ? this.staticLink.staticLink.could$Mnloop$Mninfinitely$Qu : Scheme.numEqu.apply2(obj, this.i) != Boolean.FALSE) {
                pregexp.pregexpError$V(new Object[]{pregexp.Lit101, pregexp.Lit110});
            }
            Object objLambda24loupQ = this.staticLink.lambda24loupQ(AddOp.$Pl.apply2(this.k, pregexp.Lit8), obj);
            return objLambda24loupQ != Boolean.FALSE ? objLambda24loupQ : lambda26fk();
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            int i = moduleMethod.selector;
            if (i != 6) {
                return i != 7 ? super.apply1(moduleMethod, obj) : lambda28(obj);
            }
            return lambda27(obj);
        }

        Object lambda28(Object obj) {
            return this.staticLink.lambda24loupQ(AddOp.$Pl.apply2(this.k, pregexp.Lit8), obj);
        }
    }

    @Override // gnu.expr.ModuleBody
    public Object apply4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4) {
        return moduleMethod.selector == 43 ? pregexpReplaceAux(obj, obj2, obj3, obj4) : super.apply4(moduleMethod, obj, obj2, obj3, obj4);
    }

    @Override // gnu.expr.ModuleBody
    public int match4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4, CallContext callContext) {
        if (moduleMethod.selector != 43) {
            return super.match4(moduleMethod, obj, obj2, obj3, obj4, callContext);
        }
        callContext.value1 = obj;
        callContext.value2 = obj2;
        callContext.value3 = obj3;
        callContext.value4 = obj4;
        callContext.proc = moduleMethod;
        callContext.pc = 4;
        return 0;
    }

    public static Object pregexpReplaceAux(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        Object objApply1;
        Object objApply2 = Lit73;
        Object objStringAppend = "";
        while (Scheme.numGEq.apply2(objApply2, obj3) == Boolean.FALSE) {
            try {
                try {
                    char cStringRef = strings.stringRef((CharSequence) obj2, ((Number) objApply2).intValue());
                    if (characters.isChar$Eq(Char.make(cStringRef), Lit19)) {
                        Object objPregexpReadEscapedNumber = pregexpReadEscapedNumber(obj2, objApply2, obj3);
                        if (objPregexpReadEscapedNumber != Boolean.FALSE) {
                            objApply1 = lists.car.apply1(objPregexpReadEscapedNumber);
                        } else {
                            try {
                                CharSequence charSequence = (CharSequence) obj2;
                                Object objApply22 = AddOp.$Pl.apply2(objApply2, Lit8);
                                try {
                                    objApply1 = characters.isChar$Eq(Char.make(strings.stringRef(charSequence, ((Number) objApply22).intValue())), Lit113) ? Lit73 : Boolean.FALSE;
                                } catch (ClassCastException e) {
                                    throw new WrongType(e, "string-ref", 2, objApply22);
                                }
                            } catch (ClassCastException e2) {
                                throw new WrongType(e2, "string-ref", 1, obj2);
                            }
                        }
                        if (objPregexpReadEscapedNumber != Boolean.FALSE) {
                            objApply2 = lists.cadr.apply1(objPregexpReadEscapedNumber);
                        } else {
                            objApply2 = objApply1 != Boolean.FALSE ? AddOp.$Pl.apply2(objApply2, Lit16) : AddOp.$Pl.apply2(objApply2, Lit8);
                        }
                        if (objApply1 == Boolean.FALSE) {
                            try {
                                try {
                                    char cStringRef2 = strings.stringRef((CharSequence) obj2, ((Number) objApply2).intValue());
                                    objApply2 = AddOp.$Pl.apply2(objApply2, Lit8);
                                    if (!characters.isChar$Eq(Char.make(cStringRef2), Lit11)) {
                                        objStringAppend = strings.stringAppend(objStringAppend, strings.$make$string$(Char.make(cStringRef2)));
                                    }
                                } catch (ClassCastException e3) {
                                    throw new WrongType(e3, "string-ref", 2, objApply2);
                                }
                            } catch (ClassCastException e4) {
                                throw new WrongType(e4, "string-ref", 1, obj2);
                            }
                        } else {
                            Object objPregexpListRef = pregexpListRef(obj4, objApply1);
                            if (objPregexpListRef != Boolean.FALSE) {
                                Object[] objArr = new Object[2];
                                objArr[0] = objStringAppend;
                                try {
                                    CharSequence charSequence2 = (CharSequence) obj;
                                    Object objApply12 = lists.car.apply1(objPregexpListRef);
                                    try {
                                        int iIntValue = ((Number) objApply12).intValue();
                                        Object objApply13 = lists.cdr.apply1(objPregexpListRef);
                                        try {
                                            objArr[1] = strings.substring(charSequence2, iIntValue, ((Number) objApply13).intValue());
                                            objStringAppend = strings.stringAppend(objArr);
                                        } catch (ClassCastException e5) {
                                            throw new WrongType(e5, "substring", 3, objApply13);
                                        }
                                    } catch (ClassCastException e6) {
                                        throw new WrongType(e6, "substring", 2, objApply12);
                                    }
                                } catch (ClassCastException e7) {
                                    throw new WrongType(e7, "substring", 1, obj);
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        objApply2 = AddOp.$Pl.apply2(objApply2, Lit8);
                        objStringAppend = strings.stringAppend(objStringAppend, strings.$make$string$(Char.make(cStringRef)));
                    }
                } catch (ClassCastException e8) {
                    throw new WrongType(e8, "string-ref", 2, objApply2);
                }
            } catch (ClassCastException e9) {
                throw new WrongType(e9, "string-ref", 1, obj2);
            }
        }
        return objStringAppend;
    }

    public static Pair pregexp(Object obj) {
        $Stpregexp$Mnspace$Mnsensitive$Qu$St = Boolean.TRUE;
        try {
            return LList.list2(Lit100, lists.car.apply1(pregexpReadPattern(obj, Lit73, Integer.valueOf(strings.stringLength((CharSequence) obj)))));
        } catch (ClassCastException e) {
            throw new WrongType(e, "string-length", 1, obj);
        }
    }

    public static Object pregexpMatchPositions$V(Object obj, Object obj2, Object[] objArr) throws Throwable {
        Object objApply1;
        LList lListMakeList = LList.makeList(objArr, 0);
        if (strings.isString(obj)) {
            obj = pregexp(obj);
        } else if (!lists.isPair(obj)) {
            pregexpError$V(new Object[]{Lit114, Lit115, obj});
        }
        try {
            int iStringLength = strings.stringLength((CharSequence) obj2);
            if (lists.isNull(lListMakeList)) {
                objApply1 = Lit73;
            } else {
                objApply1 = lists.car.apply1(lListMakeList);
                Object objApply12 = lists.cdr.apply1(lListMakeList);
                try {
                    lListMakeList = (LList) objApply12;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "opt-args", -2, objApply12);
                }
            }
            Object objValueOf = lists.isNull(lListMakeList) ? Integer.valueOf(iStringLength) : lists.car.apply1(lListMakeList);
            Object objApply2 = objApply1;
            while (true) {
                Object objApply22 = Scheme.numLEq.apply2(objApply2, objValueOf);
                try {
                    boolean zBooleanValue = ((Boolean) objApply22).booleanValue();
                    if (!zBooleanValue) {
                        return zBooleanValue ? Boolean.TRUE : Boolean.FALSE;
                    }
                    Object objPregexpMatchPositionsAux = pregexpMatchPositionsAux(obj, obj2, Integer.valueOf(iStringLength), objApply1, objValueOf, objApply2);
                    if (objPregexpMatchPositionsAux != Boolean.FALSE) {
                        return objPregexpMatchPositionsAux;
                    }
                    objApply2 = AddOp.$Pl.apply2(objApply2, Lit8);
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "x", -2, objApply22);
                }
            }
        } catch (ClassCastException e3) {
            throw new WrongType(e3, "string-length", 1, obj2);
        }
    }

    public static Object pregexpMatch$V(Object obj, Object obj2, Object[] objArr) throws Throwable {
        Object objApply4 = Scheme.apply.apply4(pregexp$Mnmatch$Mnpositions, obj, obj2, LList.makeList(objArr, 0));
        if (objApply4 == Boolean.FALSE) {
            return objApply4;
        }
        Object objMake = LList.Empty;
        while (objApply4 != LList.Empty) {
            try {
                Pair pair = (Pair) objApply4;
                Object cdr = pair.getCdr();
                Object car = pair.getCar();
                if (car != Boolean.FALSE) {
                    try {
                        CharSequence charSequence = (CharSequence) obj2;
                        Object objApply1 = lists.car.apply1(car);
                        try {
                            int iIntValue = ((Number) objApply1).intValue();
                            Object objApply12 = lists.cdr.apply1(car);
                            try {
                                car = strings.substring(charSequence, iIntValue, ((Number) objApply12).intValue());
                            } catch (ClassCastException e) {
                                throw new WrongType(e, "substring", 3, objApply12);
                            }
                        } catch (ClassCastException e2) {
                            throw new WrongType(e2, "substring", 2, objApply1);
                        }
                    } catch (ClassCastException e3) {
                        throw new WrongType(e3, "substring", 1, obj2);
                    }
                }
                objMake = Pair.make(car, objMake);
                objApply4 = cdr;
            } catch (ClassCastException e4) {
                throw new WrongType(e4, "arg0", -2, objApply4);
            }
        }
        return LList.reverseInPlace(objMake);
    }

    @Override // gnu.expr.ModuleBody
    public Object applyN(ModuleMethod moduleMethod, Object[] objArr) {
        int i = moduleMethod.selector;
        if (i == 17) {
            return pregexpError$V(objArr);
        }
        if (i == 30) {
            return pregexpStringMatch(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]);
        }
        if (i == 42) {
            return pregexpMatchPositionsAux(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]);
        }
        if (i == 45) {
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            int length = objArr.length - 2;
            Object[] objArr2 = new Object[length];
            while (true) {
                length--;
                if (length < 0) {
                    return pregexpMatchPositions$V(obj, obj2, objArr2);
                }
                objArr2[length] = objArr[length + 2];
            }
        } else {
            if (i != 46) {
                return super.applyN(moduleMethod, objArr);
            }
            Object obj3 = objArr[0];
            Object obj4 = objArr[1];
            int length2 = objArr.length - 2;
            Object[] objArr3 = new Object[length2];
            while (true) {
                length2--;
                if (length2 < 0) {
                    return pregexpMatch$V(obj3, obj4, objArr3);
                }
                objArr3[length2] = objArr[length2 + 2];
            }
        }
    }

    @Override // gnu.expr.ModuleBody
    public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) {
        int i = moduleMethod.selector;
        if (i == 33) {
            return isPregexpCheckIfInCharClass(obj, obj2);
        }
        if (i != 34) {
            return i != 47 ? super.apply2(moduleMethod, obj, obj2) : pregexpSplit(obj, obj2);
        }
        return pregexpListRef(obj, obj2);
    }

    public static Object pregexpSplit(Object obj, Object obj2) throws Throwable {
        Object objValueOf;
        Boolean bool;
        try {
            int iStringLength = strings.stringLength((CharSequence) obj2);
            Object obj3 = Lit73;
            LList lListCons = LList.Empty;
            Boolean bool2 = Boolean.FALSE;
            while (Scheme.numGEq.apply2(obj3, Integer.valueOf(iStringLength)) == Boolean.FALSE) {
                Object objPregexpMatchPositions$V = pregexpMatchPositions$V(obj, obj2, new Object[]{obj3, Integer.valueOf(iStringLength)});
                if (objPregexpMatchPositions$V == Boolean.FALSE) {
                    objValueOf = Integer.valueOf(iStringLength);
                    try {
                        try {
                            lListCons = lists.cons(strings.substring((CharSequence) obj2, ((Number) obj3).intValue(), iStringLength), lListCons);
                            bool = Boolean.FALSE;
                        } catch (ClassCastException e) {
                            throw new WrongType(e, "substring", 2, obj3);
                        }
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "substring", 1, obj2);
                    }
                } else {
                    Object objApply1 = lists.car.apply1(objPregexpMatchPositions$V);
                    Object objApply12 = lists.car.apply1(objApply1);
                    Object objApply13 = lists.cdr.apply1(objApply1);
                    if (Scheme.numEqu.apply2(objApply12, objApply13) != Boolean.FALSE) {
                        objValueOf = AddOp.$Pl.apply2(objApply13, Lit8);
                        try {
                            CharSequence charSequence = (CharSequence) obj2;
                            try {
                                int iIntValue = ((Number) obj3).intValue();
                                Object objApply2 = AddOp.$Pl.apply2(objApply12, Lit8);
                                try {
                                    lListCons = lists.cons(strings.substring(charSequence, iIntValue, ((Number) objApply2).intValue()), lListCons);
                                    bool = Boolean.TRUE;
                                } catch (ClassCastException e3) {
                                    throw new WrongType(e3, "substring", 3, objApply2);
                                }
                            } catch (ClassCastException e4) {
                                throw new WrongType(e4, "substring", 2, obj3);
                            }
                        } catch (ClassCastException e5) {
                            throw new WrongType(e5, "substring", 1, obj2);
                        }
                    } else {
                        Object objApply22 = Scheme.numEqu.apply2(objApply12, obj3);
                        try {
                            boolean zBooleanValue = ((Boolean) objApply22).booleanValue();
                            if (!zBooleanValue ? zBooleanValue : bool2 != Boolean.FALSE) {
                                bool2 = Boolean.FALSE;
                            } else {
                                try {
                                    try {
                                        try {
                                            lListCons = lists.cons(strings.substring((CharSequence) obj2, ((Number) obj3).intValue(), ((Number) objApply12).intValue()), lListCons);
                                            bool2 = Boolean.FALSE;
                                        } catch (ClassCastException e6) {
                                            throw new WrongType(e6, "substring", 3, objApply12);
                                        }
                                    } catch (ClassCastException e7) {
                                        throw new WrongType(e7, "substring", 2, obj3);
                                    }
                                } catch (ClassCastException e8) {
                                    throw new WrongType(e8, "substring", 1, obj2);
                                }
                            }
                            obj3 = objApply13;
                        } catch (ClassCastException e9) {
                            throw new WrongType(e9, "x", -2, objApply22);
                        }
                    }
                }
                Object obj4 = objValueOf;
                bool2 = bool;
                obj3 = obj4;
            }
            return pregexpReverse$Ex(lListCons);
        } catch (ClassCastException e10) {
            throw new WrongType(e10, "string-length", 1, obj2);
        }
    }

    public static Object pregexpReplace(Object obj, Object obj2, Object obj3) throws Throwable {
        try {
            int iStringLength = strings.stringLength((CharSequence) obj2);
            Object objPregexpMatchPositions$V = pregexpMatchPositions$V(obj, obj2, new Object[]{Lit73, Integer.valueOf(iStringLength)});
            if (objPregexpMatchPositions$V == Boolean.FALSE) {
                return obj2;
            }
            try {
                int iStringLength2 = strings.stringLength((CharSequence) obj3);
                Object objApply1 = lists.caar.apply1(objPregexpMatchPositions$V);
                Object objApply12 = lists.cdar.apply1(objPregexpMatchPositions$V);
                Object[] objArr = new Object[3];
                try {
                    try {
                        objArr[0] = strings.substring((CharSequence) obj2, 0, ((Number) objApply1).intValue());
                        objArr[1] = pregexpReplaceAux(obj2, obj3, Integer.valueOf(iStringLength2), objPregexpMatchPositions$V);
                        try {
                            try {
                                objArr[2] = strings.substring((CharSequence) obj2, ((Number) objApply12).intValue(), iStringLength);
                                return strings.stringAppend(objArr);
                            } catch (ClassCastException e) {
                                throw new WrongType(e, "substring", 2, objApply12);
                            }
                        } catch (ClassCastException e2) {
                            throw new WrongType(e2, "substring", 1, obj2);
                        }
                    } catch (ClassCastException e3) {
                        throw new WrongType(e3, "substring", 3, objApply1);
                    }
                } catch (ClassCastException e4) {
                    throw new WrongType(e4, "substring", 1, obj2);
                }
            } catch (ClassCastException e5) {
                throw new WrongType(e5, "string-length", 1, obj3);
            }
        } catch (ClassCastException e6) {
            throw new WrongType(e6, "string-length", 1, obj2);
        }
    }

    @Override // gnu.expr.ModuleBody
    public Object apply3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3) {
        int i = moduleMethod.selector;
        if (i == 29) {
            return pregexpReadCharList(obj, obj2, obj3);
        }
        if (i == 32) {
            return isPregexpAtWordBoundary(obj, obj2, obj3);
        }
        if (i == 48) {
            return pregexpReplace(obj, obj2, obj3);
        }
        if (i != 49) {
            switch (i) {
                case 18:
                    return pregexpReadPattern(obj, obj2, obj3);
                case 19:
                    return pregexpReadBranch(obj, obj2, obj3);
                case 20:
                    return pregexpReadPiece(obj, obj2, obj3);
                case 21:
                    return pregexpReadEscapedNumber(obj, obj2, obj3);
                case 22:
                    return pregexpReadEscapedChar(obj, obj2, obj3);
                case 23:
                    return pregexpReadPosixCharClass(obj, obj2, obj3);
                case 24:
                    return pregexpReadClusterType(obj, obj2, obj3);
                case 25:
                    return pregexpReadSubpattern(obj, obj2, obj3);
                case 26:
                    return pregexpWrapQuantifierIfAny(obj, obj2, obj3);
                case 27:
                    return pregexpReadNums(obj, obj2, obj3);
                default:
                    return super.apply3(moduleMethod, obj, obj2, obj3);
            }
        }
        return pregexpReplace$St(obj, obj2, obj3);
    }

    public static Object pregexpReplace$St(Object obj, Object obj2, Object obj3) throws Throwable {
        if (strings.isString(obj)) {
            obj = pregexp(obj);
        }
        try {
            int iStringLength = strings.stringLength((CharSequence) obj2);
            try {
                int iStringLength2 = strings.stringLength((CharSequence) obj3);
                Object obj4 = Lit73;
                Object objStringAppend = "";
                while (Scheme.numGEq.apply2(obj4, Integer.valueOf(iStringLength)) == Boolean.FALSE) {
                    Object objPregexpMatchPositions$V = pregexpMatchPositions$V(obj, obj2, new Object[]{obj4, Integer.valueOf(iStringLength)});
                    if (objPregexpMatchPositions$V == Boolean.FALSE) {
                        if (Scheme.numEqu.apply2(obj4, Lit73) == Boolean.FALSE) {
                            Object[] objArr = new Object[2];
                            objArr[0] = objStringAppend;
                            try {
                                try {
                                    objArr[1] = strings.substring((CharSequence) obj2, ((Number) obj4).intValue(), iStringLength);
                                    obj2 = strings.stringAppend(objArr);
                                } catch (ClassCastException e) {
                                    throw new WrongType(e, "substring", 2, obj4);
                                }
                            } catch (ClassCastException e2) {
                                throw new WrongType(e2, "substring", 1, obj2);
                            }
                        }
                        return obj2;
                    }
                    Object objApply1 = lists.cdar.apply1(objPregexpMatchPositions$V);
                    Object[] objArr2 = new Object[3];
                    objArr2[0] = objStringAppend;
                    try {
                        CharSequence charSequence = (CharSequence) obj2;
                        try {
                            int iIntValue = ((Number) obj4).intValue();
                            Object objApply12 = lists.caar.apply1(objPregexpMatchPositions$V);
                            try {
                                objArr2[1] = strings.substring(charSequence, iIntValue, ((Number) objApply12).intValue());
                                objArr2[2] = pregexpReplaceAux(obj2, obj3, Integer.valueOf(iStringLength2), objPregexpMatchPositions$V);
                                objStringAppend = strings.stringAppend(objArr2);
                                obj4 = objApply1;
                            } catch (ClassCastException e3) {
                                throw new WrongType(e3, "substring", 3, objApply12);
                            }
                        } catch (ClassCastException e4) {
                            throw new WrongType(e4, "substring", 2, obj4);
                        }
                    } catch (ClassCastException e5) {
                        throw new WrongType(e5, "substring", 1, obj2);
                    }
                }
                return objStringAppend;
            } catch (ClassCastException e6) {
                throw new WrongType(e6, "string-length", 1, obj3);
            }
        } catch (ClassCastException e7) {
            throw new WrongType(e7, "string-length", 1, obj2);
        }
    }

    @Override // gnu.expr.ModuleBody
    public Object apply1(ModuleMethod moduleMethod, Object obj) {
        int i = moduleMethod.selector;
        if (i == 16) {
            return pregexpReverse$Ex(obj);
        }
        if (i == 28) {
            return pregexpInvertCharList(obj);
        }
        if (i == 31) {
            return isPregexpCharWord(obj) ? Boolean.TRUE : Boolean.FALSE;
        }
        if (i == 35) {
            return pregexpMakeBackrefList(obj);
        }
        if (i != 44) {
            return i != 50 ? super.apply1(moduleMethod, obj) : pregexpQuote(obj);
        }
        return pregexp(obj);
    }

    public static Object pregexpQuote(Object obj) throws Throwable {
        Pair pairCons;
        try {
            Object objValueOf = Integer.valueOf(strings.stringLength((CharSequence) obj) - 1);
            LList lList = LList.Empty;
            while (Scheme.numLss.apply2(objValueOf, Lit73) == Boolean.FALSE) {
                Object objApply2 = AddOp.$Mn.apply2(objValueOf, Lit8);
                try {
                    try {
                        char cStringRef = strings.stringRef((CharSequence) obj, ((Number) objValueOf).intValue());
                        if (lists.memv(Char.make(cStringRef), Lit116) != Boolean.FALSE) {
                            pairCons = lists.cons(Lit19, lists.cons(Char.make(cStringRef), lList));
                        } else {
                            pairCons = lists.cons(Char.make(cStringRef), lList);
                        }
                        lList = pairCons;
                        objValueOf = objApply2;
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "string-ref", 2, objValueOf);
                    }
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "string-ref", 1, obj);
                }
            }
            try {
                return strings.list$To$String(lList);
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "list->string", 1, lList);
            }
        } catch (ClassCastException e4) {
            throw new WrongType(e4, "string-length", 1, obj);
        }
    }
}
