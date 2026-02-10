package com.google.youngandroid;

import android.content.Context;
import android.os.Handler;
import android.text.format.Formatter;
import androidx.fragment.app.FragmentTransaction;
import com.google.appinventor.components.common.ComponentConstants;
import com.google.appinventor.components.common.OptionList;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.common.YaVersion;
import com.google.appinventor.components.runtime.Clock;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.ComponentContainer;
import com.google.appinventor.components.runtime.EventDispatcher;
import com.google.appinventor.components.runtime.Form;
import com.google.appinventor.components.runtime.OptionHelper;
import com.google.appinventor.components.runtime.errors.PermissionException;
import com.google.appinventor.components.runtime.errors.StopBlocksExecution;
import com.google.appinventor.components.runtime.errors.YailRuntimeError;
import com.google.appinventor.components.runtime.util.AssetFetcher;
import com.google.appinventor.components.runtime.util.Continuation;
import com.google.appinventor.components.runtime.util.ContinuationUtil;
import com.google.appinventor.components.runtime.util.CsvUtil;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import com.google.appinventor.components.runtime.util.JavaStringUtils;
import com.google.appinventor.components.runtime.util.PropertyUtil;
import com.google.appinventor.components.runtime.util.RetValManager;
import com.google.appinventor.components.runtime.util.TypeUtil;
import com.google.appinventor.components.runtime.util.YailDictionary;
import com.google.appinventor.components.runtime.util.YailList;
import com.google.appinventor.components.runtime.util.YailNumberToString;
import com.google.appinventor.components.runtime.util.YailObject;
import com.google.firebase.messaging.Constants;
import com.onesignal.OneSignalDbContract;
import gnu.bytecode.ClassType;
import gnu.expr.ModuleBody;
import gnu.expr.ModuleInfo;
import gnu.expr.ModuleMethod;
import gnu.expr.Special;
import gnu.kawa.functions.AddOp;
import gnu.kawa.functions.Apply;
import gnu.kawa.functions.Arithmetic;
import gnu.kawa.functions.BitwiseOp;
import gnu.kawa.functions.CallCC;
import gnu.kawa.functions.DivideOp;
import gnu.kawa.functions.Format;
import gnu.kawa.functions.GetNamedPart;
import gnu.kawa.functions.IsEqual;
import gnu.kawa.functions.MultiplyOp;
import gnu.kawa.functions.NumberCompare;
import gnu.kawa.lispexpr.LangObjType;
import gnu.kawa.lispexpr.LispLanguage;
import gnu.kawa.reflect.InstanceOf;
import gnu.kawa.reflect.Invoke;
import gnu.kawa.reflect.SlotGet;
import gnu.kawa.reflect.SlotSet;
import gnu.lists.Consumer;
import gnu.lists.FString;
import gnu.lists.LList;
import gnu.lists.Pair;
import gnu.lists.PairWithPosition;
import gnu.mapping.CallContext;
import gnu.mapping.Environment;
import gnu.mapping.Location;
import gnu.mapping.Procedure;
import gnu.mapping.SimpleSymbol;
import gnu.mapping.Symbol;
import gnu.mapping.ThreadLocation;
import gnu.mapping.UnboundLocationException;
import gnu.mapping.Values;
import gnu.mapping.WrongType;
import gnu.math.DFloNum;
import gnu.math.IntNum;
import gnu.math.Numeric;
import gnu.math.RealNum;
import gnu.text.Char;
import java.lang.reflect.InvocationTargetException;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.regex.Pattern;
import kawa.lang.Macro;
import kawa.lang.Quote;
import kawa.lang.SyntaxForms;
import kawa.lang.SyntaxPattern;
import kawa.lang.SyntaxRule;
import kawa.lang.SyntaxRules;
import kawa.lang.SyntaxTemplate;
import kawa.lang.TemplateScope;
import kawa.lib.lists;
import kawa.lib.misc;
import kawa.lib.numbers;
import kawa.lib.ports;
import kawa.lib.strings;
import kawa.lib.thread;
import kawa.standard.Scheme;
import kawa.standard.expt;
import kawa.standard.syntax_case;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* compiled from: runtime5309383982059515266.scm */
/* loaded from: classes2.dex */
public class runtime extends ModuleBody implements Runnable {
    public static final ModuleMethod $Pcset$Mnand$Mncoerce$Mnproperty$Ex;
    public static final ModuleMethod $Pcset$Mnsubform$Mnlayout$Mnproperty$Ex;
    public static Object $Stalpha$Mnopaque$St;
    public static Object $Stcolor$Mnalpha$Mnposition$St;
    public static Object $Stcolor$Mnblue$Mnposition$St;
    public static Object $Stcolor$Mngreen$Mnposition$St;
    public static Object $Stcolor$Mnred$Mnposition$St;
    public static Boolean $Stdebug$St;
    public static final ModuleMethod $Stformat$Mninexact$St;
    public static Object $Stinit$Mnthunk$Mnenvironment$St;
    public static String $Stjava$Mnexception$Mnmessage$St;
    public static final Macro $Stlist$Mnfor$Mnruntime$St;
    public static Object $Stmax$Mncolor$Mncomponent$St;
    public static Object $Stnon$Mncoercible$Mnvalue$St;
    public static IntNum $Stnum$Mnconnections$St;
    public static DFloNum $Stpi$St;
    public static Random $Strandom$Mnnumber$Mngenerator$St;
    public static IntNum $Strepl$Mnport$St;
    public static String $Strepl$Mnserver$Mnaddress$St;
    public static Boolean $Strun$Mntelnet$Mnrepl$St;
    public static Object $Sttest$Mnenvironment$St;
    public static Object $Sttest$Mnglobal$Mnvar$Mnenvironment$St;
    public static Boolean $Sttesting$St;
    public static String $Stthe$Mnempty$Mnstring$Mnprinted$Mnrep$St;
    public static Object $Stthe$Mnnull$Mnvalue$Mnprinted$Mnrep$St;
    public static Object $Stthe$Mnnull$Mnvalue$St;
    public static Object $Stthis$Mnform$St;
    public static Object $Stthis$Mnis$Mnthe$Mnrepl$St;
    public static Object $Stui$Mnhandler$St;
    public static final ModuleMethod $Styail$Mnbreak$St;
    public static SimpleSymbol $Styail$Mnlist$St;
    public static final runtime $instance;
    public static final Class AssetFetcher;
    public static final Class ContinuationUtil;
    public static final Class CsvUtil;
    public static final Class Double;
    public static Object ERROR_DIVISION_BY_ZERO;
    public static final Class Float;
    public static final Class Integer;
    public static final Class JavaCollection;
    public static final Class JavaIterator;
    public static final Class JavaMap;
    public static final Class JavaStringUtils;
    public static final Class KawaEnvironment;
    static final SimpleSymbol Lit0;
    static final SimpleSymbol Lit1;
    static final SimpleSymbol Lit10;
    static final SimpleSymbol Lit100;
    static final SyntaxRules Lit101;
    static final SimpleSymbol Lit102;
    static final SyntaxPattern Lit103;
    static final SyntaxTemplate Lit104;
    static final SyntaxTemplate Lit105;
    static final SyntaxTemplate Lit106;
    static final SimpleSymbol Lit107;
    static final SyntaxTemplate Lit108;
    static final SyntaxTemplate Lit109;
    static final SimpleSymbol Lit11;
    static final SyntaxTemplate Lit110;
    static final SimpleSymbol Lit111;
    static final SyntaxPattern Lit112;
    static final SyntaxTemplate Lit113;
    static final SyntaxTemplate Lit114;
    static final SimpleSymbol Lit115;
    static final SyntaxTemplate Lit116;
    static final SyntaxTemplate Lit117;
    static final SyntaxTemplate Lit118;
    static final SyntaxTemplate Lit119;
    static final SimpleSymbol Lit12;
    static final SimpleSymbol Lit120;
    static final SyntaxRules Lit121;
    static final SimpleSymbol Lit122;
    static final SyntaxRules Lit123;
    static final SimpleSymbol Lit124;
    static final SimpleSymbol Lit125;
    static final SimpleSymbol Lit126;
    static final SimpleSymbol Lit127;
    static final SimpleSymbol Lit128;
    static final SimpleSymbol Lit129;
    static final SimpleSymbol Lit13;
    static final SimpleSymbol Lit130;
    static final SimpleSymbol Lit131;
    static final PairWithPosition Lit132;
    static final PairWithPosition Lit133;
    static final PairWithPosition Lit134;
    static final PairWithPosition Lit135;
    static final PairWithPosition Lit136;
    static final PairWithPosition Lit137;
    static final PairWithPosition Lit138;
    static final SimpleSymbol Lit139;
    static final SimpleSymbol Lit14;
    static final SimpleSymbol Lit140;
    static final PairWithPosition Lit141;
    static final PairWithPosition Lit142;
    static final PairWithPosition Lit143;
    static final PairWithPosition Lit144;
    static final PairWithPosition Lit145;
    static final SimpleSymbol Lit146;
    static final PairWithPosition Lit147;
    static final PairWithPosition Lit148;
    static final PairWithPosition Lit149;
    static final SimpleSymbol Lit15;
    static final PairWithPosition Lit150;
    static final PairWithPosition Lit151;
    static final PairWithPosition Lit152;
    static final PairWithPosition Lit153;
    static final PairWithPosition Lit154;
    static final PairWithPosition Lit155;
    static final PairWithPosition Lit156;
    static final PairWithPosition Lit157;
    static final SimpleSymbol Lit158;
    static final SyntaxRules Lit159;
    static final SimpleSymbol Lit16;
    static final SimpleSymbol Lit160;
    static final SyntaxRules Lit161;
    static final SimpleSymbol Lit162;
    static final SyntaxRules Lit163;
    static final SimpleSymbol Lit17;
    static final DFloNum Lit18;
    static final DFloNum Lit19;
    static final PairWithPosition Lit2;
    static final DFloNum Lit20;
    static final DFloNum Lit21;
    static final SimpleSymbol Lit22;
    static final IntNum Lit23;
    static final IntNum Lit24;
    static final IntNum Lit25;
    static final IntNum Lit26;
    static final DFloNum Lit27;
    static final IntNum Lit28;
    static final DFloNum Lit29;
    static final SimpleSymbol Lit3;
    static final DFloNum Lit30;
    static final IntNum Lit31;
    static final IntNum Lit32;
    static final IntNum Lit33;
    static final IntNum Lit34;
    static final Char Lit35;
    static final Char Lit36;
    static final Char Lit37;
    static final Char Lit38;
    static final DFloNum Lit39;
    static final Class Lit4;
    static final SimpleSymbol Lit40;
    static final SimpleSymbol Lit41;
    static final SimpleSymbol Lit42;
    static final IntNum Lit43;
    static final IntNum Lit44;
    static final SimpleSymbol Lit45;
    static final IntNum Lit46;
    static final IntNum Lit47;
    static final IntNum Lit48;
    static final IntNum Lit49;
    static final SimpleSymbol Lit5;
    static final IntNum Lit50;
    static final SimpleSymbol Lit51;
    static final SimpleSymbol Lit52;
    static final SimpleSymbol Lit53;
    static final SimpleSymbol Lit54;
    static final SimpleSymbol Lit55;
    static final SyntaxPattern Lit56;
    static final SyntaxTemplate Lit57;
    static final SimpleSymbol Lit58;
    static final SyntaxRules Lit59;
    static final SimpleSymbol Lit6;
    static final SimpleSymbol Lit60;
    static final SimpleSymbol Lit61;
    static final SimpleSymbol Lit62;
    static final SimpleSymbol Lit63;
    static final SimpleSymbol Lit64;
    static final SimpleSymbol Lit65;
    static final SyntaxRules Lit66;
    static final SimpleSymbol Lit67;
    static final SimpleSymbol Lit68;
    static final SimpleSymbol Lit69;
    static final SimpleSymbol Lit7;
    static final SimpleSymbol Lit70;
    static final SimpleSymbol Lit71;
    static final SimpleSymbol Lit72;
    static final SimpleSymbol Lit73;
    static final SyntaxRules Lit74;
    static final SimpleSymbol Lit75;
    static final SyntaxRules Lit76;
    static final SimpleSymbol Lit77;
    static final SyntaxRules Lit78;
    static final SimpleSymbol Lit79;
    static final SimpleSymbol Lit8;
    static final SyntaxRules Lit80;
    static final SimpleSymbol Lit81;
    static final SyntaxRules Lit82;
    static final SimpleSymbol Lit83;
    static final SyntaxRules Lit84;
    static final SimpleSymbol Lit85;
    static final SyntaxRules Lit86;
    static final SimpleSymbol Lit87;
    static final SyntaxRules Lit88;
    static final SimpleSymbol Lit89;
    static final SimpleSymbol Lit9;
    static final SyntaxRules Lit90;
    static final SimpleSymbol Lit91;
    static final SimpleSymbol Lit92;
    static final SyntaxPattern Lit93;
    static final SyntaxTemplate Lit94;
    static final SimpleSymbol Lit95;
    static final SyntaxPattern Lit96;
    static final SyntaxTemplate Lit97;
    static final SimpleSymbol Lit98;
    static final SyntaxRules Lit99;
    public static final Class Long;
    public static final Class Pattern;
    public static final Class PermissionException;
    public static final Class Short;
    public static final ClassType SimpleForm;
    public static final Class StopBlocksExecution;
    public static final Class String;
    public static final Class TypeUtil;
    public static final Class YailDictionary;
    public static final Class YailList;
    public static final Class YailNumberToString;
    public static final Class YailRuntimeError;
    public static final ModuleMethod acos$Mndegrees;
    public static final Macro add$Mncomponent;
    public static final ModuleMethod add$Mncomponent$Mnwithin$Mnrepl;
    public static final ModuleMethod add$Mnglobal$Mnvar$Mnto$Mncurrent$Mnform$Mnenvironment;
    public static final ModuleMethod add$Mninit$Mnthunk;
    public static final ModuleMethod add$Mnto$Mncurrent$Mnform$Mnenvironment;
    public static final ModuleMethod all$Mncoercible$Qu;
    public static final ModuleMethod alternate$Mnnumber$Mn$Grstring$Mnbinary;
    public static final Macro and$Mndelayed;
    public static final ModuleMethod android$Mnlog;
    public static final ModuleMethod appinventor$Mnnumber$Mn$Grstring;
    public static final ModuleMethod array$Mn$Grlist;
    public static final ModuleMethod as$Mnnumber;
    public static final ModuleMethod asin$Mndegrees;
    public static final ModuleMethod atan$Mndegrees;
    public static final ModuleMethod atan2$Mndegrees;
    public static final ModuleMethod boolean$Mn$Grstring;
    public static final ModuleMethod call$MnInitialize$Mnof$Mncomponents;
    public static final ModuleMethod call$Mncomponent$Mnmethod;
    public static final ModuleMethod call$Mncomponent$Mnmethod$Mnwith$Mnblocking$Mncontinuation;
    public static final ModuleMethod call$Mncomponent$Mnmethod$Mnwith$Mncontinuation;
    public static final ModuleMethod call$Mncomponent$Mntype$Mnmethod;
    public static final ModuleMethod call$Mncomponent$Mntype$Mnmethod$Mnwith$Mnblocking$Mncontinuation;
    public static final ModuleMethod call$Mncomponent$Mntype$Mnmethod$Mnwith$Mncontinuation;
    public static final ModuleMethod call$Mnwith$Mncoerced$Mnargs;
    public static final ModuleMethod call$Mnyail$Mnprimitive;
    public static final ModuleMethod clarify;
    public static final ModuleMethod clarify1;
    public static final ModuleMethod clear$Mncurrent$Mnform;
    public static final ModuleMethod clear$Mninit$Mnthunks;
    public static Object clip$Mnto$Mnjava$Mnint$Mnrange;
    public static final ModuleMethod close$Mnapplication;
    public static final ModuleMethod close$Mnscreen;
    public static final ModuleMethod close$Mnscreen$Mnwith$Mnplain$Mntext;
    public static final ModuleMethod close$Mnscreen$Mnwith$Mnvalue;
    public static final ModuleMethod coerce$Mnarg;
    public static final ModuleMethod coerce$Mnargs;
    public static final ModuleMethod coerce$Mnto$Mnboolean;
    public static final ModuleMethod coerce$Mnto$Mncomponent;
    public static final ModuleMethod coerce$Mnto$Mncomponent$Mnand$Mnverify;
    public static final ModuleMethod coerce$Mnto$Mncomponent$Mnof$Mntype;
    public static final ModuleMethod coerce$Mnto$Mndictionary;
    public static final ModuleMethod coerce$Mnto$Mnenum;
    public static final ModuleMethod coerce$Mnto$Mninstant;
    public static final ModuleMethod coerce$Mnto$Mnkey;
    public static final ModuleMethod coerce$Mnto$Mnnumber;
    public static final ModuleMethod coerce$Mnto$Mnpair;
    public static final ModuleMethod coerce$Mnto$Mnstring;
    public static final ModuleMethod coerce$Mnto$Mntext;
    public static final ModuleMethod coerce$Mnto$Mnyail$Mnlist;
    public static final ModuleMethod convert$Mnto$Mnstrings$Mnfor$Mncsv;
    public static final ModuleMethod cos$Mndegrees;
    public static final Macro def;
    public static final Macro define$Mnevent;
    public static final Macro define$Mnevent$Mnhelper;
    public static final Macro define$Mnform;
    public static final Macro define$Mnform$Mninternal;
    public static final Macro define$Mngeneric$Mnevent;
    public static final Macro define$Mnrepl$Mnform;
    public static final ModuleMethod degrees$Mn$Grradians;
    public static final ModuleMethod degrees$Mn$Grradians$Mninternal;
    public static final ModuleMethod delete$Mnfrom$Mncurrent$Mnform$Mnenvironment;
    public static final Macro do$Mnafter$Mnform$Mncreation;
    public static final ModuleMethod enum$Mntype$Qu;
    public static final ModuleMethod enum$Qu;
    public static final Class errorMessages;
    public static final Macro foreach;
    public static final Macro foreach$Mnwith$Mnbreak;
    public static final ModuleMethod format$Mnas$Mndecimal;
    public static final Macro forrange;
    public static final Macro forrange$Mnwith$Mnbreak;
    public static final Macro gen$Mnevent$Mnname;
    public static final Macro gen$Mngeneric$Mnevent$Mnname;
    public static final Macro gen$Mnsimple$Mncomponent$Mntype;
    public static final ModuleMethod generate$Mnruntime$Mntype$Mnerror;
    public static final Macro get$Mncomponent;
    public static final ModuleMethod get$Mndisplay$Mnrepresentation;
    public static final ModuleMethod get$Mninit$Mnthunk;
    public static Object get$Mnjson$Mndisplay$Mnrepresentation;
    public static Object get$Mnoriginal$Mndisplay$Mnrepresentation;
    public static final ModuleMethod get$Mnplain$Mnstart$Mntext;
    public static final ModuleMethod get$Mnproperty;
    public static final ModuleMethod get$Mnproperty$Mnand$Mncheck;
    public static final ModuleMethod get$Mnserver$Mnaddress$Mnfrom$Mnwifi;
    public static final ModuleMethod get$Mnstart$Mnvalue;
    public static final Macro get$Mnvar;
    static Numeric highest;
    public static final ModuleMethod in$Mnui;
    public static final ModuleMethod init$Mnruntime;
    public static final ModuleMethod insert$Mnyail$Mnlist$Mnheader;
    public static final ModuleMethod internal$Mnbinary$Mnconvert;
    public static final ModuleMethod is$Mnbase10$Qu;
    public static final ModuleMethod is$Mnbinary$Qu;
    public static final ModuleMethod is$Mncoercible$Qu;
    public static final ModuleMethod is$Mnhexadecimal$Qu;
    public static final ModuleMethod is$Mnnumber$Qu;
    public static final ModuleMethod java$Mncollection$Mn$Grkawa$Mnlist;
    public static final ModuleMethod java$Mncollection$Mn$Gryail$Mnlist;
    public static final ModuleMethod java$Mnmap$Mn$Gryail$Mndictionary;
    public static final ModuleMethod join$Mnstrings;
    public static final ModuleMethod kawa$Mnlist$Mn$Gryail$Mnlist;
    static final ModuleMethod lambda$Fn11;
    static final ModuleMethod lambda$Fn15;
    static final ModuleMethod lambda$Fn8;
    public static final Macro lexical$Mnvalue;
    static final Location loc$component;
    static final Location loc$possible$Mncomponent;
    public static final ModuleMethod lookup$Mncomponent;
    public static final ModuleMethod lookup$Mnglobal$Mnvar$Mnin$Mncurrent$Mnform$Mnenvironment;
    public static final ModuleMethod lookup$Mnin$Mncurrent$Mnform$Mnenvironment;
    static Numeric lowest;
    public static final ModuleMethod make$Mncolor;
    public static final ModuleMethod make$Mndictionary$Mnpair;
    public static final ModuleMethod make$Mndisjunct;
    public static final ModuleMethod make$Mnexact$Mnyail$Mninteger;
    public static final ModuleMethod make$Mnyail$Mndictionary;
    public static final ModuleMethod make$Mnyail$Mnlist;
    public static final ModuleMethod math$Mnconvert$Mnbin$Mndec;
    public static final ModuleMethod math$Mnconvert$Mndec$Mnbin;
    public static final ModuleMethod math$Mnconvert$Mndec$Mnhex;
    public static final ModuleMethod math$Mnconvert$Mnhex$Mndec;
    public static final ModuleMethod open$Mnanother$Mnscreen;
    public static final ModuleMethod open$Mnanother$Mnscreen$Mnwith$Mnstart$Mnvalue;
    public static final Macro or$Mndelayed;
    public static final ModuleMethod padded$Mnstring$Mn$Grnumber;
    public static final ModuleMethod pair$Mnok$Qu;
    public static final ModuleMethod patched$Mnnumber$Mn$Grstring$Mnbinary;
    public static final ModuleMethod process$Mnand$Mndelayed;
    public static final ModuleMethod process$Mnor$Mndelayed;
    public static final Macro process$Mnrepl$Mninput;
    public static final ModuleMethod radians$Mn$Grdegrees;
    public static final ModuleMethod radians$Mn$Grdegrees$Mninternal;
    public static final ModuleMethod random$Mnfraction;
    public static final ModuleMethod random$Mninteger;
    public static final ModuleMethod random$Mnset$Mnseed;
    public static final ModuleMethod remove$Mncomponent;
    public static final ModuleMethod rename$Mncomponent;
    public static final ModuleMethod rename$Mnin$Mncurrent$Mnform$Mnenvironment;
    public static final ModuleMethod reset$Mncurrent$Mnform$Mnenvironment;
    public static final ModuleMethod sanitize$Mnatomic;
    public static final ModuleMethod sanitize$Mncomponent$Mndata;
    public static final ModuleMethod sanitize$Mnreturn$Mnvalue;
    public static final ModuleMethod send$Mnto$Mnblock;
    public static final ModuleMethod set$Mnand$Mncoerce$Mnproperty$Ex;
    public static final ModuleMethod set$Mnand$Mncoerce$Mnproperty$Mnand$Mncheck$Ex;
    public static final ModuleMethod set$Mnform$Mnname;
    public static final Macro set$Mnlexical$Ex;
    public static final ModuleMethod set$Mnthis$Mnform;
    public static final Macro set$Mnvar$Ex;
    public static final ModuleMethod set$Mnyail$Mnlist$Mncontents$Ex;
    public static final ModuleMethod show$Mnarglist$Mnno$Mnparens;
    public static final ModuleMethod signal$Mnruntime$Mnerror;
    public static final ModuleMethod signal$Mnruntime$Mnform$Mnerror;
    public static final String simple$Mncomponent$Mnpackage$Mnname;
    public static final ModuleMethod sin$Mndegrees;
    public static final ModuleMethod split$Mncolor;
    public static final ModuleMethod string$Mncontains;
    public static final ModuleMethod string$Mncontains$Mnall;
    public static final ModuleMethod string$Mncontains$Mnany;
    public static final ModuleMethod string$Mnempty$Qu;
    public static final ModuleMethod string$Mnreplace;
    public static final ModuleMethod string$Mnreplace$Mnall;
    public static final ModuleMethod string$Mnreplace$Mnmappings$Mndictionary;
    public static final ModuleMethod string$Mnreplace$Mnmappings$Mnearliest$Mnoccurrence;
    public static final ModuleMethod string$Mnreplace$Mnmappings$Mnlongest$Mnstring;
    public static final ModuleMethod string$Mnreverse;
    public static final ModuleMethod string$Mnsplit;
    public static final ModuleMethod string$Mnsplit$Mnat$Mnany;
    public static final ModuleMethod string$Mnsplit$Mnat$Mnfirst;
    public static final ModuleMethod string$Mnsplit$Mnat$Mnfirst$Mnof$Mnany;
    public static final ModuleMethod string$Mnsplit$Mnat$Mnspaces;
    public static final ModuleMethod string$Mnstarts$Mnat;
    public static final ModuleMethod string$Mnsubstring;
    public static final ModuleMethod string$Mnto$Mnlower$Mncase;
    public static final ModuleMethod string$Mnto$Mnupper$Mncase;
    public static final ModuleMethod string$Mntrim;
    public static final ModuleMethod symbol$Mnappend;
    public static final ModuleMethod tan$Mndegrees;
    public static final ModuleMethod text$Mndeobfuscate;
    public static final ModuleMethod type$Mn$Grclass;
    public static final ModuleMethod unicode$Mnstring$Mn$Grlist;
    public static final Macro use$Mnjson$Mnformat;

    /* renamed from: while, reason: not valid java name */
    public static final Macro f2051while;
    public static final Macro while$Mnwith$Mnbreak;
    public static final ModuleMethod yail$Mnalist$Mnlookup;
    public static final ModuleMethod yail$Mnatomic$Mnequal$Qu;
    public static final ModuleMethod yail$Mnceiling;
    public static final ModuleMethod yail$Mndictionary$Mnalist$Mnto$Mndict;
    public static final ModuleMethod yail$Mndictionary$Mncombine$Mndicts;
    public static final ModuleMethod yail$Mndictionary$Mncopy;
    public static final ModuleMethod yail$Mndictionary$Mndelete$Mnpair;
    public static final ModuleMethod yail$Mndictionary$Mndict$Mnto$Mnalist;
    public static final ModuleMethod yail$Mndictionary$Mnget$Mnkeys;
    public static final ModuleMethod yail$Mndictionary$Mnget$Mnvalues;
    public static final ModuleMethod yail$Mndictionary$Mnis$Mnkey$Mnin;
    public static final ModuleMethod yail$Mndictionary$Mnlength;
    public static final ModuleMethod yail$Mndictionary$Mnlookup;
    public static final ModuleMethod yail$Mndictionary$Mnrecursive$Mnlookup;
    public static final ModuleMethod yail$Mndictionary$Mnrecursive$Mnset;
    public static final ModuleMethod yail$Mndictionary$Mnset$Mnpair;
    public static final ModuleMethod yail$Mndictionary$Mnwalk;
    public static final ModuleMethod yail$Mndictionary$Qu;
    public static final ModuleMethod yail$Mndivide;
    public static final ModuleMethod yail$Mnequal$Qu;
    public static final ModuleMethod yail$Mnfloor;
    public static final ModuleMethod yail$Mnfor$Mneach;
    public static final ModuleMethod yail$Mnfor$Mnrange;
    public static final ModuleMethod yail$Mnfor$Mnrange$Mnwith$Mnnumeric$Mnchecked$Mnargs;
    public static final ModuleMethod yail$Mnlist$Mn$Grkawa$Mnlist;
    public static final ModuleMethod yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
    public static final ModuleMethod yail$Mnlist$Mnappend$Ex;
    public static final ModuleMethod yail$Mnlist$Mncandidate$Qu;
    public static final ModuleMethod yail$Mnlist$Mncontents;
    public static final ModuleMethod yail$Mnlist$Mncopy;
    public static final ModuleMethod yail$Mnlist$Mnempty$Qu;
    public static final ModuleMethod yail$Mnlist$Mnfrom$Mncsv$Mnrow;
    public static final ModuleMethod yail$Mnlist$Mnfrom$Mncsv$Mntable;
    public static final ModuleMethod yail$Mnlist$Mnget$Mnitem;
    public static final ModuleMethod yail$Mnlist$Mnindex;
    public static final ModuleMethod yail$Mnlist$Mninsert$Mnitem$Ex;
    public static final ModuleMethod yail$Mnlist$Mnjoin$Mnwith$Mnseparator;
    public static final ModuleMethod yail$Mnlist$Mnlength;
    public static final ModuleMethod yail$Mnlist$Mnmember$Qu;
    public static final ModuleMethod yail$Mnlist$Mnpick$Mnrandom;
    public static final ModuleMethod yail$Mnlist$Mnremove$Mnitem$Ex;
    public static final ModuleMethod yail$Mnlist$Mnreverse;
    public static final ModuleMethod yail$Mnlist$Mnset$Mnitem$Ex;
    public static final ModuleMethod yail$Mnlist$Mnto$Mncsv$Mnrow;
    public static final ModuleMethod yail$Mnlist$Mnto$Mncsv$Mntable;
    public static final ModuleMethod yail$Mnlist$Qu;
    public static final ModuleMethod yail$Mnnot;
    public static final ModuleMethod yail$Mnnot$Mnequal$Qu;
    public static final ModuleMethod yail$Mnnumber$Mnrange;
    public static final ModuleMethod yail$Mnround;
    static final SimpleSymbol Lit467 = (SimpleSymbol) new SimpleSymbol("add-to-components").readResolve();
    static final SimpleSymbol Lit466 = (SimpleSymbol) new SimpleSymbol("init-components").readResolve();
    static final SimpleSymbol Lit465 = (SimpleSymbol) new SimpleSymbol("init-global-variables").readResolve();
    static final SimpleSymbol Lit464 = (SimpleSymbol) new SimpleSymbol("components").readResolve();
    static final SimpleSymbol Lit463 = (SimpleSymbol) new SimpleSymbol("create-components").readResolve();
    static final SimpleSymbol Lit462 = (SimpleSymbol) new SimpleSymbol("reverse").readResolve();
    static final SimpleSymbol Lit461 = (SimpleSymbol) new SimpleSymbol("*the-null-value*").readResolve();
    static final SimpleSymbol Lit460 = (SimpleSymbol) new SimpleSymbol("register-events").readResolve();
    static final SimpleSymbol Lit459 = (SimpleSymbol) new SimpleSymbol("symbols").readResolve();
    static final SimpleSymbol Lit458 = (SimpleSymbol) new SimpleSymbol("symbol->string").readResolve();
    static final SimpleSymbol Lit457 = (SimpleSymbol) new SimpleSymbol("field").readResolve();
    static final SimpleSymbol Lit456 = (SimpleSymbol) new SimpleSymbol("cadddr").readResolve();
    static final SimpleSymbol Lit455 = (SimpleSymbol) new SimpleSymbol("caddr").readResolve();
    static final SimpleSymbol Lit454 = (SimpleSymbol) new SimpleSymbol("component-descriptors").readResolve();
    static final SimpleSymbol Lit453 = (SimpleSymbol) new SimpleSymbol("component-object").readResolve();
    static final SimpleSymbol Lit452 = (SimpleSymbol) new SimpleSymbol("component-container").readResolve();
    static final SimpleSymbol Lit451 = (SimpleSymbol) new SimpleSymbol("cadr").readResolve();
    static final SimpleSymbol Lit450 = (SimpleSymbol) new SimpleSymbol("component-info").readResolve();
    static final SimpleSymbol Lit449 = (SimpleSymbol) new SimpleSymbol("var-val-pairs").readResolve();
    static final SimpleSymbol Lit448 = (SimpleSymbol) new SimpleSymbol("add-to-global-var-environment").readResolve();
    static final SimpleSymbol Lit447 = (SimpleSymbol) new SimpleSymbol("var-val").readResolve();
    static final SimpleSymbol Lit446 = (SimpleSymbol) new SimpleSymbol("car").readResolve();
    static final SimpleSymbol Lit445 = (SimpleSymbol) new SimpleSymbol("for-each").readResolve();
    static final SimpleSymbol Lit444 = (SimpleSymbol) new SimpleSymbol("events").readResolve();
    static final SimpleSymbol Lit443 = (SimpleSymbol) new SimpleSymbol("event-info").readResolve();
    static final SimpleSymbol Lit442 = (SimpleSymbol) new SimpleSymbol("registerEventForDelegation").readResolve();
    static final SimpleSymbol Lit441 = (SimpleSymbol) new SimpleSymbol("SimpleEventDispatcher").readResolve();
    static final SimpleSymbol Lit440 = (SimpleSymbol) new SimpleSymbol("define-alias").readResolve();
    static final SimpleSymbol Lit439 = (SimpleSymbol) new SimpleSymbol("componentName").readResolve();
    static final SimpleSymbol Lit438 = (SimpleSymbol) new SimpleSymbol("lookup-handler").readResolve();
    static final SimpleSymbol Lit437 = (SimpleSymbol) new SimpleSymbol("java.lang.Throwable").readResolve();
    static final SimpleSymbol Lit436 = (SimpleSymbol) new SimpleSymbol("getPermissionNeeded").readResolve();
    static final SimpleSymbol Lit435 = (SimpleSymbol) new SimpleSymbol("PermissionDenied").readResolve();
    static final SimpleSymbol Lit434 = (SimpleSymbol) new SimpleSymbol("equal?").readResolve();
    static final SimpleSymbol Lit433 = (SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.errors.PermissionException").readResolve();
    static final SimpleSymbol Lit432 = (SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.errors.StopBlocksExecution").readResolve();
    static final SimpleSymbol Lit431 = (SimpleSymbol) new SimpleSymbol("notAlreadyHandled").readResolve();
    static final SimpleSymbol Lit430 = (SimpleSymbol) new SimpleSymbol("apply").readResolve();
    static final SimpleSymbol Lit429 = (SimpleSymbol) new SimpleSymbol("try-catch").readResolve();
    static final SimpleSymbol Lit428 = (SimpleSymbol) new SimpleSymbol("handler-symbol").readResolve();
    static final SimpleSymbol Lit427 = (SimpleSymbol) new SimpleSymbol("get-simple-name").readResolve();
    static final SimpleSymbol Lit426 = (SimpleSymbol) new SimpleSymbol("string-append").readResolve();
    static final SimpleSymbol Lit425 = (SimpleSymbol) new SimpleSymbol("string->symbol").readResolve();
    static final SimpleSymbol Lit424 = (SimpleSymbol) new SimpleSymbol("void").readResolve();
    static final SimpleSymbol Lit423 = (SimpleSymbol) new SimpleSymbol("java.lang.Object[]").readResolve();
    static final SimpleSymbol Lit422 = (SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.Component").readResolve();
    static final SimpleSymbol Lit421 = (SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.HandlesEventDispatching").readResolve();
    static final SimpleSymbol Lit420 = (SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.EventDispatcher").readResolve();
    static final SimpleSymbol Lit419 = (SimpleSymbol) new SimpleSymbol("printStackTrace").readResolve();
    static final SimpleSymbol Lit418 = (SimpleSymbol) new SimpleSymbol("process-exception").readResolve();
    static final SimpleSymbol Lit417 = (SimpleSymbol) new SimpleSymbol("and").readResolve();
    static final SimpleSymbol Lit416 = (SimpleSymbol) new SimpleSymbol("exception").readResolve();
    static final SimpleSymbol Lit415 = (SimpleSymbol) new SimpleSymbol("args").readResolve();
    static final SimpleSymbol Lit414 = (SimpleSymbol) new SimpleSymbol("handler").readResolve();
    static final SimpleSymbol Lit413 = (SimpleSymbol) new SimpleSymbol("eventName").readResolve();
    static final SimpleSymbol Lit412 = (SimpleSymbol) new SimpleSymbol("componentObject").readResolve();
    static final SimpleSymbol Lit411 = (SimpleSymbol) new SimpleSymbol("lookup-in-form-environment").readResolve();
    static final SimpleSymbol Lit410 = (SimpleSymbol) new SimpleSymbol("eq?").readResolve();
    static final SimpleSymbol Lit409 = (SimpleSymbol) new SimpleSymbol("registeredObject").readResolve();
    static final SimpleSymbol Lit408 = (SimpleSymbol) new SimpleSymbol("is-bound-in-form-environment").readResolve();
    static final SimpleSymbol Lit407 = (SimpleSymbol) new SimpleSymbol("registeredComponentName").readResolve();
    static final SimpleSymbol Lit406 = (SimpleSymbol) new SimpleSymbol("java.lang.String").readResolve();
    static final SimpleSymbol Lit405 = (SimpleSymbol) new SimpleSymbol("as").readResolve();
    static final SimpleSymbol Lit404 = (SimpleSymbol) new SimpleSymbol("YailRuntimeError").readResolve();
    static final SimpleSymbol Lit403 = (SimpleSymbol) new SimpleSymbol(GetNamedPart.INSTANCEOF_METHOD_NAME).readResolve();
    static final SimpleSymbol Lit402 = (SimpleSymbol) new SimpleSymbol("getMessage").readResolve();
    static final SimpleSymbol Lit401 = (SimpleSymbol) new SimpleSymbol("send-error").readResolve();
    static final SimpleSymbol Lit400 = (SimpleSymbol) new SimpleSymbol("ex").readResolve();
    static final SimpleSymbol Lit399 = (SimpleSymbol) new SimpleSymbol("this").readResolve();
    static final SimpleSymbol Lit398 = (SimpleSymbol) new SimpleSymbol("when").readResolve();
    static final SimpleSymbol Lit397 = (SimpleSymbol) new SimpleSymbol(Constants.IPC_BUNDLE_KEY_SEND_ERROR).readResolve();
    static final SimpleSymbol Lit396 = (SimpleSymbol) new SimpleSymbol("thunk").readResolve();
    static final SimpleSymbol Lit395 = (SimpleSymbol) new SimpleSymbol("form-do-after-creation").readResolve();
    static final SimpleSymbol Lit394 = (SimpleSymbol) new SimpleSymbol("add-to-form-do-after-creation").readResolve();
    static final SimpleSymbol Lit393 = (SimpleSymbol) new SimpleSymbol("val-thunk").readResolve();
    static final SimpleSymbol Lit392 = (SimpleSymbol) new SimpleSymbol("var").readResolve();
    static final SimpleSymbol Lit391 = (SimpleSymbol) new SimpleSymbol("global-vars-to-create").readResolve();
    static final SimpleSymbol Lit390 = (SimpleSymbol) new SimpleSymbol("init-thunk").readResolve();
    static final SimpleSymbol Lit389 = (SimpleSymbol) new SimpleSymbol("component-type").readResolve();
    static final SimpleSymbol Lit388 = (SimpleSymbol) new SimpleSymbol("container-name").readResolve();
    static final SimpleSymbol Lit387 = (SimpleSymbol) new SimpleSymbol("components-to-create").readResolve();
    static final SimpleSymbol Lit386 = (SimpleSymbol) new SimpleSymbol("set!").readResolve();
    static final SimpleSymbol Lit385 = (SimpleSymbol) new SimpleSymbol("event-name").readResolve();
    static final SimpleSymbol Lit384 = (SimpleSymbol) new SimpleSymbol("component-name").readResolve();
    static final SimpleSymbol Lit383 = (SimpleSymbol) new SimpleSymbol("cons").readResolve();
    static final SimpleSymbol Lit382 = (SimpleSymbol) new SimpleSymbol("events-to-register").readResolve();
    static final SimpleSymbol Lit381 = (SimpleSymbol) new SimpleSymbol("add-to-events").readResolve();
    static final SimpleSymbol Lit380 = (SimpleSymbol) new SimpleSymbol("gnu.lists.LList").readResolve();
    static final SimpleSymbol Lit379 = (SimpleSymbol) new SimpleSymbol("global-var-environment").readResolve();
    static final SimpleSymbol Lit378 = (SimpleSymbol) new SimpleSymbol("format").readResolve();
    static final SimpleSymbol Lit377 = (SimpleSymbol) new SimpleSymbol("make").readResolve();
    static final SimpleSymbol Lit376 = (SimpleSymbol) new SimpleSymbol("isBound").readResolve();
    static final SimpleSymbol Lit375 = (SimpleSymbol) new SimpleSymbol("default-value").readResolve();
    static final SimpleSymbol Lit374 = (SimpleSymbol) new SimpleSymbol("gnu.mapping.Symbol").readResolve();
    static final SimpleSymbol Lit373 = (SimpleSymbol) new SimpleSymbol("form-environment").readResolve();
    static final SimpleSymbol Lit372 = (SimpleSymbol) new SimpleSymbol("name").readResolve();
    static final SimpleSymbol Lit371 = (SimpleSymbol) new SimpleSymbol("android-log-form").readResolve();
    static final SimpleSymbol Lit370 = (SimpleSymbol) new SimpleSymbol("add-to-form-environment").readResolve();
    static final SimpleSymbol Lit369 = (SimpleSymbol) new SimpleSymbol("gnu.mapping.Environment").readResolve();
    static final SimpleSymbol Lit368 = (SimpleSymbol) new SimpleSymbol(OneSignalDbContract.NotificationTable.COLUMN_NAME_MESSAGE).readResolve();
    static final SimpleSymbol Lit367 = (SimpleSymbol) new SimpleSymbol("*debug-form*").readResolve();
    static final SimpleSymbol Lit366 = (SimpleSymbol) new SimpleSymbol("icicle").readResolve();
    static final SimpleSymbol Lit365 = (SimpleSymbol) new SimpleSymbol("onCreate").readResolve();
    static final SimpleSymbol Lit364 = (SimpleSymbol) new SimpleSymbol("::").readResolve();
    static final SimpleSymbol Lit363 = (SimpleSymbol) new SimpleSymbol("object").readResolve();
    static final SimpleSymbol Lit362 = (SimpleSymbol) new SimpleSymbol("*").readResolve();
    static final SimpleSymbol Lit361 = (SimpleSymbol) new SimpleSymbol("define").readResolve();
    static final SimpleSymbol Lit360 = (SimpleSymbol) new SimpleSymbol("add-to-global-vars").readResolve();
    static final SimpleSymbol Lit359 = (SimpleSymbol) new SimpleSymbol(LispLanguage.quote_sym).readResolve();
    static final SimpleSymbol Lit358 = (SimpleSymbol) new SimpleSymbol("*this-is-the-repl*").readResolve();
    static final SimpleSymbol Lit357 = (SimpleSymbol) new SimpleSymbol("delay").readResolve();
    static final SimpleSymbol Lit356 = (SimpleSymbol) new SimpleSymbol("proc").readResolve();
    static final SimpleSymbol Lit355 = (SimpleSymbol) new SimpleSymbol("*yail-loop*").readResolve();
    static final SimpleSymbol Lit354 = (SimpleSymbol) new SimpleSymbol("begin").readResolve();
    static final SimpleSymbol Lit353 = (SimpleSymbol) new SimpleSymbol("let").readResolve();
    static final SimpleSymbol Lit352 = (SimpleSymbol) new SimpleSymbol("lambda").readResolve();
    static final SimpleSymbol Lit351 = (SimpleSymbol) new SimpleSymbol("call-with-current-continuation").readResolve();
    static final SimpleSymbol Lit350 = (SimpleSymbol) new SimpleSymbol("loop").readResolve();
    static final SimpleSymbol Lit349 = (SimpleSymbol) new SimpleSymbol("if").readResolve();
    static final SimpleSymbol Lit348 = (SimpleSymbol) new SimpleSymbol(LispLanguage.quasiquote_sym).readResolve();
    static final SimpleSymbol Lit347 = (SimpleSymbol) new SimpleSymbol("$lookup$").readResolve();
    static final SimpleSymbol Lit346 = (SimpleSymbol) new SimpleSymbol("_").readResolve();
    static final SimpleSymbol Lit345 = (SimpleSymbol) new SimpleSymbol("clarify1").readResolve();
    static final SimpleSymbol Lit344 = (SimpleSymbol) new SimpleSymbol("clarify").readResolve();
    static final SimpleSymbol Lit343 = (SimpleSymbol) new SimpleSymbol("set-this-form").readResolve();
    static final SimpleSymbol Lit342 = (SimpleSymbol) new SimpleSymbol("init-runtime").readResolve();
    static final SimpleSymbol Lit341 = (SimpleSymbol) new SimpleSymbol("rename-component").readResolve();
    static final SimpleSymbol Lit340 = (SimpleSymbol) new SimpleSymbol("remove-component").readResolve();
    static final SimpleSymbol Lit339 = (SimpleSymbol) new SimpleSymbol("set-form-name").readResolve();
    static final SimpleSymbol Lit338 = (SimpleSymbol) new SimpleSymbol("clear-current-form").readResolve();
    static final SimpleSymbol Lit337 = (SimpleSymbol) new SimpleSymbol("send-to-block").readResolve();
    static final SimpleSymbol Lit336 = (SimpleSymbol) new SimpleSymbol("in-ui").readResolve();
    static final SyntaxRules Lit335 = new SyntaxRules(new Object[]{Lit346}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\f\u000f\b", new Object[0], 2), "\u0001\u0001", "\u0011\u0018\u0004\t\u0003\b\u0011\u0018\f\b\u000b", new Object[]{Lit336, Lit357}, 0)}, 2);
    static final SimpleSymbol Lit334 = (SimpleSymbol) new SimpleSymbol("process-repl-input").readResolve();
    static final SimpleSymbol Lit333 = (SimpleSymbol) new SimpleSymbol("get-server-address-from-wifi").readResolve();
    static final SimpleSymbol Lit332 = (SimpleSymbol) new SimpleSymbol("close-screen-with-plain-text").readResolve();
    static final SimpleSymbol Lit331 = (SimpleSymbol) new SimpleSymbol("get-plain-start-text").readResolve();
    static final SimpleSymbol Lit330 = (SimpleSymbol) new SimpleSymbol("close-screen-with-value").readResolve();
    static final SimpleSymbol Lit329 = (SimpleSymbol) new SimpleSymbol("get-start-value").readResolve();
    static final SimpleSymbol Lit328 = (SimpleSymbol) new SimpleSymbol("open-another-screen-with-start-value").readResolve();
    static final SimpleSymbol Lit327 = (SimpleSymbol) new SimpleSymbol("open-another-screen").readResolve();
    static final SimpleSymbol Lit326 = (SimpleSymbol) new SimpleSymbol("close-application").readResolve();
    static final SimpleSymbol Lit325 = (SimpleSymbol) new SimpleSymbol("close-screen").readResolve();
    static final SimpleSymbol Lit324 = (SimpleSymbol) new SimpleSymbol("split-color").readResolve();
    static final SimpleSymbol Lit323 = (SimpleSymbol) new SimpleSymbol("make-color").readResolve();
    static final SimpleSymbol Lit322 = (SimpleSymbol) new SimpleSymbol("make-exact-yail-integer").readResolve();
    static final SimpleSymbol Lit321 = (SimpleSymbol) new SimpleSymbol("string-replace-mappings-earliest-occurrence").readResolve();
    static final SimpleSymbol Lit320 = (SimpleSymbol) new SimpleSymbol("string-replace-mappings-longest-string").readResolve();
    static final SimpleSymbol Lit319 = (SimpleSymbol) new SimpleSymbol("string-replace-mappings-dictionary").readResolve();
    static final SimpleSymbol Lit318 = (SimpleSymbol) new SimpleSymbol("text-deobfuscate").readResolve();
    static final SimpleSymbol Lit317 = (SimpleSymbol) new SimpleSymbol("string-empty?").readResolve();
    static final SimpleSymbol Lit316 = (SimpleSymbol) new SimpleSymbol("string-replace-all").readResolve();
    static final SimpleSymbol Lit315 = (SimpleSymbol) new SimpleSymbol("string-trim").readResolve();
    static final SimpleSymbol Lit314 = (SimpleSymbol) new SimpleSymbol("string-substring").readResolve();
    static final SimpleSymbol Lit313 = (SimpleSymbol) new SimpleSymbol("string-split-at-spaces").readResolve();
    static final SimpleSymbol Lit312 = (SimpleSymbol) new SimpleSymbol("string-split-at-any").readResolve();
    static final SimpleSymbol Lit311 = (SimpleSymbol) new SimpleSymbol("string-split").readResolve();
    static final SimpleSymbol Lit310 = (SimpleSymbol) new SimpleSymbol("string-split-at-first-of-any").readResolve();
    static final SimpleSymbol Lit309 = (SimpleSymbol) new SimpleSymbol("string-split-at-first").readResolve();
    static final SimpleSymbol Lit308 = (SimpleSymbol) new SimpleSymbol("string-contains-all").readResolve();
    static final SimpleSymbol Lit307 = (SimpleSymbol) new SimpleSymbol("string-contains-any").readResolve();
    static final SimpleSymbol Lit306 = (SimpleSymbol) new SimpleSymbol("string-contains").readResolve();
    static final SimpleSymbol Lit305 = (SimpleSymbol) new SimpleSymbol("string-starts-at").readResolve();
    static final SimpleSymbol Lit304 = (SimpleSymbol) new SimpleSymbol("array->list").readResolve();
    static final SimpleSymbol Lit303 = (SimpleSymbol) new SimpleSymbol("make-disjunct").readResolve();
    static final SimpleSymbol Lit302 = (SimpleSymbol) new SimpleSymbol("yail-dictionary?").readResolve();
    static final SimpleSymbol Lit301 = (SimpleSymbol) new SimpleSymbol("yail-dictionary-combine-dicts").readResolve();
    static final SimpleSymbol Lit300 = (SimpleSymbol) new SimpleSymbol("yail-dictionary-copy").readResolve();
    static final SimpleSymbol Lit299 = (SimpleSymbol) new SimpleSymbol("yail-dictionary-dict-to-alist").readResolve();
    static final SimpleSymbol Lit298 = (SimpleSymbol) new SimpleSymbol("yail-dictionary-alist-to-dict").readResolve();
    static final SimpleSymbol Lit297 = (SimpleSymbol) new SimpleSymbol("yail-dictionary-length").readResolve();
    static final SimpleSymbol Lit296 = (SimpleSymbol) new SimpleSymbol("yail-dictionary-is-key-in").readResolve();
    static final SimpleSymbol Lit295 = (SimpleSymbol) new SimpleSymbol("yail-dictionary-get-values").readResolve();
    static final SimpleSymbol Lit294 = (SimpleSymbol) new SimpleSymbol("yail-dictionary-get-keys").readResolve();
    static final SimpleSymbol Lit293 = (SimpleSymbol) new SimpleSymbol("yail-dictionary-recursive-set").readResolve();
    static final SimpleSymbol Lit292 = (SimpleSymbol) new SimpleSymbol("yail-dictionary-walk").readResolve();
    static final SimpleSymbol Lit291 = (SimpleSymbol) new SimpleSymbol("yail-dictionary-recursive-lookup").readResolve();
    static final SimpleSymbol Lit290 = (SimpleSymbol) new SimpleSymbol("yail-dictionary-lookup").readResolve();
    static final SimpleSymbol Lit289 = (SimpleSymbol) new SimpleSymbol("yail-dictionary-delete-pair").readResolve();
    static final SimpleSymbol Lit288 = (SimpleSymbol) new SimpleSymbol("yail-dictionary-set-pair").readResolve();
    static final SimpleSymbol Lit287 = (SimpleSymbol) new SimpleSymbol("make-dictionary-pair").readResolve();
    static final SimpleSymbol Lit286 = (SimpleSymbol) new SimpleSymbol("make-yail-dictionary").readResolve();
    static final SimpleSymbol Lit285 = (SimpleSymbol) new SimpleSymbol("yail-list-join-with-separator").readResolve();
    static final SimpleSymbol Lit284 = (SimpleSymbol) new SimpleSymbol("pair-ok?").readResolve();
    static final SimpleSymbol Lit283 = (SimpleSymbol) new SimpleSymbol("yail-alist-lookup").readResolve();
    static final SimpleSymbol Lit282 = (SimpleSymbol) new SimpleSymbol("yail-number-range").readResolve();
    static final SimpleSymbol Lit281 = (SimpleSymbol) new SimpleSymbol("yail-for-range-with-numeric-checked-args").readResolve();
    static final SimpleSymbol Lit280 = (SimpleSymbol) new SimpleSymbol("yail-for-range").readResolve();
    static final SimpleSymbol Lit279 = (SimpleSymbol) new SimpleSymbol("yail-for-each").readResolve();
    static final SimpleSymbol Lit278 = (SimpleSymbol) new SimpleSymbol("yail-list-pick-random").readResolve();
    static final SimpleSymbol Lit277 = (SimpleSymbol) new SimpleSymbol("yail-list-member?").readResolve();
    static final SimpleSymbol Lit276 = (SimpleSymbol) new SimpleSymbol("yail-list-add-to-list!").readResolve();
    static final SimpleSymbol Lit275 = (SimpleSymbol) new SimpleSymbol("yail-list-append!").readResolve();
    static final SimpleSymbol Lit274 = (SimpleSymbol) new SimpleSymbol("yail-list-insert-item!").readResolve();
    static final SimpleSymbol Lit273 = (SimpleSymbol) new SimpleSymbol("yail-list-remove-item!").readResolve();
    static final SimpleSymbol Lit272 = (SimpleSymbol) new SimpleSymbol("yail-list-set-item!").readResolve();
    static final SimpleSymbol Lit271 = (SimpleSymbol) new SimpleSymbol("yail-list-get-item").readResolve();
    static final SimpleSymbol Lit270 = (SimpleSymbol) new SimpleSymbol("yail-list-index").readResolve();
    static final SimpleSymbol Lit269 = (SimpleSymbol) new SimpleSymbol("yail-list-length").readResolve();
    static final SimpleSymbol Lit268 = (SimpleSymbol) new SimpleSymbol("yail-list-from-csv-row").readResolve();
    static final SimpleSymbol Lit267 = (SimpleSymbol) new SimpleSymbol("yail-list-from-csv-table").readResolve();
    static final SimpleSymbol Lit266 = (SimpleSymbol) new SimpleSymbol("convert-to-strings-for-csv").readResolve();
    static final SimpleSymbol Lit265 = (SimpleSymbol) new SimpleSymbol("yail-list-to-csv-row").readResolve();
    static final SimpleSymbol Lit264 = (SimpleSymbol) new SimpleSymbol("yail-list-to-csv-table").readResolve();
    static final SimpleSymbol Lit263 = (SimpleSymbol) new SimpleSymbol("yail-list-reverse").readResolve();
    static final SimpleSymbol Lit262 = (SimpleSymbol) new SimpleSymbol("yail-list-copy").readResolve();
    static final SimpleSymbol Lit261 = (SimpleSymbol) new SimpleSymbol("make-yail-list").readResolve();
    static final SimpleSymbol Lit260 = (SimpleSymbol) new SimpleSymbol("yail-list-empty?").readResolve();
    static final SimpleSymbol Lit259 = (SimpleSymbol) new SimpleSymbol("yail-list->kawa-list").readResolve();
    static final SimpleSymbol Lit258 = (SimpleSymbol) new SimpleSymbol("kawa-list->yail-list").readResolve();
    static final SimpleSymbol Lit257 = (SimpleSymbol) new SimpleSymbol("insert-yail-list-header").readResolve();
    static final SimpleSymbol Lit256 = (SimpleSymbol) new SimpleSymbol("set-yail-list-contents!").readResolve();
    static final SimpleSymbol Lit255 = (SimpleSymbol) new SimpleSymbol("yail-list-contents").readResolve();
    static final SimpleSymbol Lit254 = (SimpleSymbol) new SimpleSymbol("yail-list-candidate?").readResolve();
    static final SimpleSymbol Lit253 = (SimpleSymbol) new SimpleSymbol("yail-list?").readResolve();
    static final SimpleSymbol Lit252 = (SimpleSymbol) new SimpleSymbol("internal-binary-convert").readResolve();
    static final SimpleSymbol Lit251 = (SimpleSymbol) new SimpleSymbol("alternate-number->string-binary").readResolve();
    static final SimpleSymbol Lit250 = (SimpleSymbol) new SimpleSymbol("patched-number->string-binary").readResolve();
    static final SimpleSymbol Lit249 = (SimpleSymbol) new SimpleSymbol("math-convert-dec-bin").readResolve();
    static final SimpleSymbol Lit248 = (SimpleSymbol) new SimpleSymbol("math-convert-bin-dec").readResolve();
    static final SimpleSymbol Lit247 = (SimpleSymbol) new SimpleSymbol("math-convert-hex-dec").readResolve();
    static final SimpleSymbol Lit246 = (SimpleSymbol) new SimpleSymbol("math-convert-dec-hex").readResolve();
    static final SimpleSymbol Lit245 = (SimpleSymbol) new SimpleSymbol("is-binary?").readResolve();
    static final SimpleSymbol Lit244 = (SimpleSymbol) new SimpleSymbol("is-hexadecimal?").readResolve();
    static final SimpleSymbol Lit243 = (SimpleSymbol) new SimpleSymbol("is-base10?").readResolve();
    static final SimpleSymbol Lit242 = (SimpleSymbol) new SimpleSymbol("is-number?").readResolve();
    static final SimpleSymbol Lit241 = (SimpleSymbol) new SimpleSymbol("format-as-decimal").readResolve();
    static final SimpleSymbol Lit240 = (SimpleSymbol) new SimpleSymbol("string-reverse").readResolve();
    static final SimpleSymbol Lit239 = (SimpleSymbol) new SimpleSymbol("unicode-string->list").readResolve();
    static final SimpleSymbol Lit238 = (SimpleSymbol) new SimpleSymbol("string-to-lower-case").readResolve();
    static final SimpleSymbol Lit237 = (SimpleSymbol) new SimpleSymbol("string-to-upper-case").readResolve();
    static final SimpleSymbol Lit236 = (SimpleSymbol) new SimpleSymbol("atan2-degrees").readResolve();
    static final SimpleSymbol Lit235 = (SimpleSymbol) new SimpleSymbol("atan-degrees").readResolve();
    static final SimpleSymbol Lit234 = (SimpleSymbol) new SimpleSymbol("acos-degrees").readResolve();
    static final SimpleSymbol Lit233 = (SimpleSymbol) new SimpleSymbol("asin-degrees").readResolve();
    static final SimpleSymbol Lit232 = (SimpleSymbol) new SimpleSymbol("tan-degrees").readResolve();
    static final SimpleSymbol Lit231 = (SimpleSymbol) new SimpleSymbol("cos-degrees").readResolve();
    static final SimpleSymbol Lit230 = (SimpleSymbol) new SimpleSymbol("sin-degrees").readResolve();
    static final SimpleSymbol Lit229 = (SimpleSymbol) new SimpleSymbol("radians->degrees").readResolve();
    static final SimpleSymbol Lit228 = (SimpleSymbol) new SimpleSymbol("degrees->radians").readResolve();
    static final SimpleSymbol Lit227 = (SimpleSymbol) new SimpleSymbol("radians->degrees-internal").readResolve();
    static final SimpleSymbol Lit226 = (SimpleSymbol) new SimpleSymbol("degrees->radians-internal").readResolve();
    static final SimpleSymbol Lit225 = (SimpleSymbol) new SimpleSymbol("yail-divide").readResolve();
    static final SimpleSymbol Lit224 = (SimpleSymbol) new SimpleSymbol("random-integer").readResolve();
    static final SimpleSymbol Lit223 = (SimpleSymbol) new SimpleSymbol("random-fraction").readResolve();
    static final SimpleSymbol Lit222 = (SimpleSymbol) new SimpleSymbol("random-set-seed").readResolve();
    static final SimpleSymbol Lit221 = (SimpleSymbol) new SimpleSymbol("yail-round").readResolve();
    static final SimpleSymbol Lit220 = (SimpleSymbol) new SimpleSymbol("yail-ceiling").readResolve();
    static final SimpleSymbol Lit219 = (SimpleSymbol) new SimpleSymbol("yail-floor").readResolve();
    static final SimpleSymbol Lit218 = (SimpleSymbol) new SimpleSymbol("process-or-delayed").readResolve();
    static final SimpleSymbol Lit217 = (SimpleSymbol) new SimpleSymbol("process-and-delayed").readResolve();
    static final SimpleSymbol Lit216 = (SimpleSymbol) new SimpleSymbol("yail-not-equal?").readResolve();
    static final SimpleSymbol Lit215 = (SimpleSymbol) new SimpleSymbol("as-number").readResolve();
    static final SimpleSymbol Lit214 = (SimpleSymbol) new SimpleSymbol("yail-atomic-equal?").readResolve();
    static final SimpleSymbol Lit213 = (SimpleSymbol) new SimpleSymbol("yail-equal?").readResolve();
    static final SimpleSymbol Lit212 = (SimpleSymbol) new SimpleSymbol("appinventor-number->string").readResolve();
    static final SimpleSymbol Lit211 = (SimpleSymbol) new SimpleSymbol("*format-inexact*").readResolve();
    static final SimpleSymbol Lit210 = (SimpleSymbol) new SimpleSymbol("padded-string->number").readResolve();
    static final SimpleSymbol Lit209 = (SimpleSymbol) new SimpleSymbol("boolean->string").readResolve();
    static final SimpleSymbol Lit208 = (SimpleSymbol) new SimpleSymbol("all-coercible?").readResolve();
    static final SimpleSymbol Lit207 = (SimpleSymbol) new SimpleSymbol("is-coercible?").readResolve();
    static final SimpleSymbol Lit206 = (SimpleSymbol) new SimpleSymbol("coerce-to-boolean").readResolve();
    static final SimpleSymbol Lit205 = (SimpleSymbol) new SimpleSymbol("coerce-to-dictionary").readResolve();
    static final SimpleSymbol Lit204 = (SimpleSymbol) new SimpleSymbol("coerce-to-pair").readResolve();
    static final SimpleSymbol Lit203 = (SimpleSymbol) new SimpleSymbol("coerce-to-yail-list").readResolve();
    static final SimpleSymbol Lit202 = (SimpleSymbol) new SimpleSymbol("string-replace").readResolve();
    static final SimpleSymbol Lit201 = (SimpleSymbol) new SimpleSymbol("join-strings").readResolve();
    static final SimpleSymbol Lit200 = (SimpleSymbol) new SimpleSymbol("get-display-representation").readResolve();
    static final SimpleSymbol Lit199 = (SimpleSymbol) new SimpleSymbol("coerce-to-string").readResolve();
    static final SyntaxRules Lit198 = new SyntaxRules(new Object[]{Lit346}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\b", new Object[0], 0), "", "\u0018\u0004", new Object[]{PairWithPosition.make(Lit349, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("*testing*").readResolve(), PairWithPosition.make(Boolean.TRUE, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(Lit362, Pair.make(Pair.make(Lit348, Pair.make((SimpleSymbol) new SimpleSymbol("ShowListsAsJson").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 6283275), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make((SimpleSymbol) new SimpleSymbol("SimpleForm").readResolve(), Pair.make(Pair.make(Lit348, Pair.make((SimpleSymbol) new SimpleSymbol("getActiveForm").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 6283294), LList.Empty, "/tmp/runtime5309383982059515266.scm", 6283293), LList.Empty, "/tmp/runtime5309383982059515266.scm", 6283293), "/tmp/runtime5309383982059515266.scm", 6283274), LList.Empty, "/tmp/runtime5309383982059515266.scm", 6283274), "/tmp/runtime5309383982059515266.scm", 6279188), "/tmp/runtime5309383982059515266.scm", 6279178), "/tmp/runtime5309383982059515266.scm", 6279174)}, 0)}, 0);
    static final SimpleSymbol Lit197 = (SimpleSymbol) new SimpleSymbol("use-json-format").readResolve();
    static final SimpleSymbol Lit196 = (SimpleSymbol) new SimpleSymbol("coerce-to-key").readResolve();
    static final SimpleSymbol Lit195 = (SimpleSymbol) new SimpleSymbol("coerce-to-number").readResolve();
    static final SimpleSymbol Lit194 = (SimpleSymbol) new SimpleSymbol("type->class").readResolve();
    static final SimpleSymbol Lit193 = (SimpleSymbol) new SimpleSymbol("coerce-to-component-of-type").readResolve();
    static final SimpleSymbol Lit192 = (SimpleSymbol) new SimpleSymbol("coerce-to-component").readResolve();
    static final SimpleSymbol Lit191 = (SimpleSymbol) new SimpleSymbol("coerce-to-instant").readResolve();
    static final SimpleSymbol Lit190 = (SimpleSymbol) new SimpleSymbol("coerce-to-text").readResolve();
    static final SimpleSymbol Lit189 = (SimpleSymbol) new SimpleSymbol("coerce-to-enum").readResolve();
    static final SimpleSymbol Lit188 = (SimpleSymbol) new SimpleSymbol("enum?").readResolve();
    static final SimpleSymbol Lit187 = (SimpleSymbol) new SimpleSymbol("enum-type?").readResolve();
    static final SimpleSymbol Lit186 = (SimpleSymbol) new SimpleSymbol("coerce-arg").readResolve();
    static final SimpleSymbol Lit185 = (SimpleSymbol) new SimpleSymbol("coerce-args").readResolve();
    static final SimpleSymbol Lit184 = (SimpleSymbol) new SimpleSymbol("show-arglist-no-parens").readResolve();
    static final SimpleSymbol Lit183 = (SimpleSymbol) new SimpleSymbol("generate-runtime-type-error").readResolve();
    static final SimpleSymbol Lit182 = (SimpleSymbol) new SimpleSymbol("%set-subform-layout-property!").readResolve();
    static final SimpleSymbol Lit181 = (SimpleSymbol) new SimpleSymbol("%set-and-coerce-property!").readResolve();
    static final SimpleSymbol Lit180 = (SimpleSymbol) new SimpleSymbol("call-with-coerced-args").readResolve();
    static final SimpleSymbol Lit179 = (SimpleSymbol) new SimpleSymbol("yail-not").readResolve();
    static final SimpleSymbol Lit178 = (SimpleSymbol) new SimpleSymbol("signal-runtime-form-error").readResolve();
    static final SimpleSymbol Lit177 = (SimpleSymbol) new SimpleSymbol("signal-runtime-error").readResolve();
    static final SimpleSymbol Lit176 = (SimpleSymbol) new SimpleSymbol("sanitize-atomic").readResolve();
    static final SimpleSymbol Lit175 = (SimpleSymbol) new SimpleSymbol("java-map->yail-dictionary").readResolve();
    static final SimpleSymbol Lit174 = (SimpleSymbol) new SimpleSymbol("java-collection->kawa-list").readResolve();
    static final SimpleSymbol Lit173 = (SimpleSymbol) new SimpleSymbol("java-collection->yail-list").readResolve();
    static final SimpleSymbol Lit172 = (SimpleSymbol) new SimpleSymbol("sanitize-return-value").readResolve();
    static final SimpleSymbol Lit171 = (SimpleSymbol) new SimpleSymbol("sanitize-component-data").readResolve();
    static final SimpleSymbol Lit170 = (SimpleSymbol) new SimpleSymbol("call-yail-primitive").readResolve();
    static final SimpleSymbol Lit169 = (SimpleSymbol) new SimpleSymbol("call-component-type-method-with-blocking-continuation").readResolve();
    static final SimpleSymbol Lit168 = (SimpleSymbol) new SimpleSymbol("call-component-type-method-with-continuation").readResolve();
    static final SimpleSymbol Lit167 = (SimpleSymbol) new SimpleSymbol("call-component-type-method").readResolve();
    static final SimpleSymbol Lit166 = (SimpleSymbol) new SimpleSymbol("call-component-method-with-blocking-continuation").readResolve();
    static final SimpleSymbol Lit165 = (SimpleSymbol) new SimpleSymbol("call-component-method-with-continuation").readResolve();
    static final SimpleSymbol Lit164 = (SimpleSymbol) new SimpleSymbol("call-component-method").readResolve();

    public runtime() {
        ModuleInfo.register(this);
    }

    public static void androidLog(Object obj) {
    }

    public static Object lookupGlobalVarInCurrentFormEnvironment(Symbol symbol) {
        return lookupGlobalVarInCurrentFormEnvironment(symbol, Boolean.FALSE);
    }

    public static Object lookupInCurrentFormEnvironment(Symbol symbol) {
        return lookupInCurrentFormEnvironment(symbol, Boolean.FALSE);
    }

    @Override // gnu.expr.ModuleBody
    public final void run(CallContext callContext) throws Throwable {
        Consumer consumer = callContext.consumer;
        $Stdebug$St = Boolean.FALSE;
        $Stthis$Mnis$Mnthe$Mnrepl$St = Boolean.FALSE;
        $Sttesting$St = Boolean.FALSE;
        $Stinit$Mnthunk$Mnenvironment$St = Environment.make("init-thunk-environment");
        $Sttest$Mnenvironment$St = Environment.make("test-env");
        $Sttest$Mnglobal$Mnvar$Mnenvironment$St = Environment.make("test-global-var-env");
        $Stthe$Mnnull$Mnvalue$St = null;
        $Stthe$Mnnull$Mnvalue$Mnprinted$Mnrep$St = "*nothing*";
        $Stthe$Mnempty$Mnstring$Mnprinted$Mnrep$St = "*empty-string*";
        $Stnon$Mncoercible$Mnvalue$St = Lit2;
        $Stjava$Mnexception$Mnmessage$St = "An internal system error occurred: ";
        get$Mnoriginal$Mndisplay$Mnrepresentation = lambda$Fn8;
        get$Mnjson$Mndisplay$Mnrepresentation = lambda$Fn11;
        $Strandom$Mnnumber$Mngenerator$St = new Random();
        Object objApply2 = AddOp.$Mn.apply2(expt.expt(Lit25, Lit26), Lit23);
        try {
            highest = (Numeric) objApply2;
            Object objApply1 = AddOp.$Mn.apply1(highest);
            try {
                lowest = (Numeric) objApply1;
                clip$Mnto$Mnjava$Mnint$Mnrange = lambda$Fn15;
                ERROR_DIVISION_BY_ZERO = Integer.valueOf(ErrorMessages.ERROR_DIVISION_BY_ZERO);
                $Stpi$St = Lit27;
                $Styail$Mnlist$St = Lit40;
                $Stmax$Mncolor$Mncomponent$St = numbers.exact(Lit43);
                $Stcolor$Mnalpha$Mnposition$St = numbers.exact(Lit46);
                $Stcolor$Mnred$Mnposition$St = numbers.exact(Lit47);
                $Stcolor$Mngreen$Mnposition$St = numbers.exact(Lit44);
                $Stcolor$Mnblue$Mnposition$St = numbers.exact(Lit24);
                $Stalpha$Mnopaque$St = numbers.exact(Lit43);
                $Strun$Mntelnet$Mnrepl$St = Boolean.TRUE;
                $Stnum$Mnconnections$St = Lit23;
                $Strepl$Mnserver$Mnaddress$St = "NONE";
                $Strepl$Mnport$St = Lit50;
                $Stui$Mnhandler$St = null;
                $Stthis$Mnform$St = null;
            } catch (ClassCastException e) {
                throw new WrongType(e, "lowest", -2, objApply1);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "highest", -2, objApply2);
        }
    }

    @Override // gnu.expr.ModuleBody
    public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
        switch (moduleMethod.selector) {
            case 15:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 16:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 17:
            case 18:
            case 19:
            case 21:
            case 23:
            case 24:
            case 26:
            case 27:
            case 28:
            case 33:
            case 35:
            case 37:
            case 38:
            case 40:
            case 41:
            case 42:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 59:
            case 60:
            case 62:
            case 63:
            case 64:
            case 65:
            case 67:
            case 68:
            case 71:
            case 75:
            case 83:
            case 84:
            case 95:
            case 96:
            case 98:
            case 99:
            case 100:
            case 105:
            case 106:
            case 108:
            case 119:
            case 124:
            case 139:
            case 144:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
            case ComponentConstants.TEXTBOX_PREFERRED_WIDTH /* 160 */:
            case 162:
            case 163:
            case 164:
            case 165:
            case 166:
            case 168:
            case 169:
            case 170:
            case 171:
            case 172:
            case 173:
            case 174:
            case 175:
            case 176:
            case 179:
            case 184:
            case 188:
            case FullScreenVideoUtil.FULLSCREEN_VIDEO_DIALOG_FLAG /* 189 */:
            case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SEEK /* 190 */:
            case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PLAY /* 191 */:
            case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE /* 192 */:
            case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_STOP /* 193 */:
            case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SOURCE /* 194 */:
            case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN /* 195 */:
            case 197:
            case 199:
            case ErrorMessages.ERROR_CAMERA_NO_IMAGE_RETURNED /* 201 */:
            case ErrorMessages.ERROR_NO_CAMERA_PERMISSION /* 202 */:
            case 203:
            case 204:
            case 208:
            case 209:
            case 211:
            case 212:
            case 214:
            case 216:
            case 217:
            case 218:
            case 219:
            case 222:
            case 223:
            case 224:
            default:
                return super.match1(moduleMethod, obj, callContext);
            case 20:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 22:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 25:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 29:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 30:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 31:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 32:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 34:
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 36:
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 39:
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 43:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 53:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 55:
                if (!(obj instanceof Collection)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 56:
                if (!(obj instanceof Collection)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 57:
                if (!(obj instanceof Map)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 58:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 61:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 66:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 69:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 70:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 72:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 73:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 74:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 76:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 77:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 78:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 79:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 80:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 81:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 82:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 85:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 86:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 87:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 88:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 89:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 90:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 91:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 92:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 93:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 94:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 97:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 101:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 102:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 103:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 104:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 107:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 109:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 110:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 111:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 112:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 113:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 114:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 115:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 116:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 117:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 118:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 120:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 121:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 122:
                if (!(obj instanceof CharSequence)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 123:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 125:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 126:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case WorkQueueKt.MASK /* 127 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 128:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 129:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 130:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 131:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 132:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 133:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 134:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 135:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 136:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 137:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 138:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 140:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 141:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 142:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 143:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 145:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 146:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 147:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 148:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 149:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 150:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 151:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 152:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 161:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 167:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 177:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 178:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 180:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 181:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 182:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 183:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 185:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 186:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 187:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_DURATION /* 196 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 198:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 200:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 205:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 206:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 207:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 210:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case YaVersion.YOUNG_ANDROID_VERSION /* 213 */:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 215:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 220:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 221:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 225:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            case 226:
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
        }
    }

    static {
        Object[] objArr = {Lit346};
        SyntaxPattern syntaxPattern = new SyntaxPattern("\f\u0018\f\u0007\f\u000f\r\u0017\u0010\b\b", new Object[0], 3);
        SimpleSymbol simpleSymbol = Lit350;
        Lit163 = new SyntaxRules(objArr, new SyntaxRule[]{new SyntaxRule(syntaxPattern, "\u0001\u0001\u0003", "\u0011\u0018\u0004\b\u0011\u0018\f\u0011\b\u0003\b\u0011\u0018\u0014\u0011\u0018\u001c\t\u0010\b\u0011\u0018$\t\u000bA\u0011\u0018,\u0011\u0015\u0013\u00184\u0018<", new Object[]{Lit351, Lit352, Lit353, simpleSymbol, Lit349, Lit354, PairWithPosition.make(PairWithPosition.make(simpleSymbol, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3940355), LList.Empty, "/tmp/runtime5309383982059515266.scm", 3940355), PairWithPosition.make(Lit461, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3944456)}, 1)}, 3);
        Lit162 = (SimpleSymbol) new SimpleSymbol("while-with-break").readResolve();
        Lit161 = new SyntaxRules(new Object[]{Lit346}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\f\u000f\f\u0017\f\u001f\f'\f/\b", new Object[0], 6), "\u0001\u0001\u0001\u0001\u0001\u0001", "\u0011\u0018\u0004\b\u0011\u0018\f\u0011\b\u0003\b\u0011\u0018\u0014A\u0011\u0018\f\u0011\b\u000b\b\u0013\t\u001b\t#\b+", new Object[]{Lit351, Lit352, Lit280}, 0)}, 6);
        Lit160 = (SimpleSymbol) new SimpleSymbol("forrange-with-break").readResolve();
        Lit159 = new SyntaxRules(new Object[]{Lit346}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\f\u000f\f\u0017\f\u001f\b", new Object[0], 4), "\u0001\u0001\u0001\u0001", "\u0011\u0018\u0004\b\u0011\u0018\f\u0011\b\u0003\b\u0011\u0018\u0014i\b\u0011\u0018\u001c\b\u0011\u0018\f\u0011\b\u000b\b\u0013\b\u0011\u0018$\u0011\u0018\u001c\b\u001b", new Object[]{Lit351, Lit352, Lit353, Lit356, Lit279}, 0)}, 4);
        Lit158 = (SimpleSymbol) new SimpleSymbol("foreach-with-break").readResolve();
        SimpleSymbol simpleSymbol2 = Lit351;
        SimpleSymbol simpleSymbol3 = (SimpleSymbol) new SimpleSymbol("cont").readResolve();
        Lit45 = simpleSymbol3;
        Lit157 = PairWithPosition.make(PairWithPosition.make(simpleSymbol2, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3760166), "/tmp/runtime5309383982059515266.scm", 3760134), LList.Empty, "/tmp/runtime5309383982059515266.scm", 3760134);
        Lit156 = PairWithPosition.make(null, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3756056);
        Lit155 = PairWithPosition.make(PairWithPosition.make(Lit355, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3751967), LList.Empty, "/tmp/runtime5309383982059515266.scm", 3751967);
        Lit154 = PairWithPosition.make(Lit354, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3747871);
        Lit153 = PairWithPosition.make(Lit354, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3747864);
        Lit152 = PairWithPosition.make(Lit349, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3743764);
        Lit151 = PairWithPosition.make(Lit353, PairWithPosition.make(Lit355, PairWithPosition.make(LList.Empty, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3739683), "/tmp/runtime5309383982059515266.scm", 3739671), "/tmp/runtime5309383982059515266.scm", 3739666);
        SimpleSymbol simpleSymbol4 = (SimpleSymbol) new SimpleSymbol("*yail-break*").readResolve();
        Lit139 = simpleSymbol4;
        Lit150 = PairWithPosition.make(simpleSymbol4, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3735576);
        Lit149 = PairWithPosition.make(Lit352, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3735568);
        Lit148 = PairWithPosition.make(Lit45, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3735562);
        Lit147 = PairWithPosition.make(Lit353, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3735556);
        Lit146 = (SimpleSymbol) new SimpleSymbol("while").readResolve();
        Lit145 = PairWithPosition.make(Lit352, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3682327);
        Lit144 = PairWithPosition.make(Lit280, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3682311);
        Lit143 = PairWithPosition.make(Lit139, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3678221);
        Lit142 = PairWithPosition.make(Lit352, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3678213);
        Lit141 = PairWithPosition.make(Lit351, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3674116);
        Lit140 = (SimpleSymbol) new SimpleSymbol("forrange").readResolve();
        Lit138 = PairWithPosition.make(Lit279, PairWithPosition.make(Lit356, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3604504), "/tmp/runtime5309383982059515266.scm", 3604489);
        Lit137 = PairWithPosition.make(Lit352, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3600403);
        Lit136 = PairWithPosition.make(Lit356, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3600397);
        Lit135 = PairWithPosition.make(Lit353, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3600391);
        Lit134 = PairWithPosition.make(Lit139, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3596301);
        Lit133 = PairWithPosition.make(Lit352, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3596293);
        Lit132 = PairWithPosition.make(Lit351, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3592196);
        Lit131 = (SimpleSymbol) new SimpleSymbol("foreach").readResolve();
        Lit130 = (SimpleSymbol) new SimpleSymbol("reset-current-form-environment").readResolve();
        Lit129 = (SimpleSymbol) new SimpleSymbol("lookup-global-var-in-current-form-environment").readResolve();
        Lit128 = (SimpleSymbol) new SimpleSymbol("add-global-var-to-current-form-environment").readResolve();
        Lit127 = (SimpleSymbol) new SimpleSymbol("rename-in-current-form-environment").readResolve();
        Lit126 = (SimpleSymbol) new SimpleSymbol("delete-from-current-form-environment").readResolve();
        Lit125 = (SimpleSymbol) new SimpleSymbol("lookup-in-current-form-environment").readResolve();
        Lit124 = (SimpleSymbol) new SimpleSymbol("add-to-current-form-environment").readResolve();
        Lit123 = new SyntaxRules(new Object[]{Lit346}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\r\u0007\u0000\b\b", new Object[0], 1), "\u0003", "\u0011\u0018\u0004\u0011\u0018\f1\u0011\u0018\u0014\b\u0005\u0003\b\u0011\u0018\u001c\b\u0011\u0018$\b\u0011\u0018\u0014\b\u0005\u0003", new Object[]{Lit349, Lit358, Lit354, Lit394, Lit357}, 1)}, 1);
        Lit122 = (SimpleSymbol) new SimpleSymbol("do-after-form-creation").readResolve();
        Lit121 = new SyntaxRules(new Object[]{Lit346}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018<\f\u0007\r\u000f\b\b\b\r\u0017\u0010\b\b", new Object[0], 3), "\u0001\u0003\u0003", "\u0011\u0018\u0004\b\u0011\u0018\f\u0011\u0018\u0014¡\u0011\u0018\u001c)\u0011\u0018$\b\u0003\b\u0011\u0018,\u0019\b\r\u000b\b\u0015\u0013\b\u0011\u00184)\u0011\u0018$\b\u0003\b\u0011\u0018,\t\u0010\b\u0011\u0018,\u0019\b\r\u000b\b\u0015\u0013", new Object[]{Lit354, Lit349, Lit358, Lit128, Lit359, Lit352, Lit360}, 1), new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\f\u000f\b", new Object[0], 2), "\u0001\u0001", "\u0011\u0018\u0004\b\u0011\u0018\f\u0011\u0018\u0014Y\u0011\u0018\u001c)\u0011\u0018$\b\u0003\b\u000b\b\u0011\u0018,)\u0011\u0018$\b\u0003\b\u0011\u00184\t\u0010\b\u000b", new Object[]{Lit354, Lit349, Lit358, Lit128, Lit359, Lit360, Lit352}, 0)}, 3);
        Lit120 = (SimpleSymbol) new SimpleSymbol("def").readResolve();
        Lit119 = new SyntaxTemplate("\u0001\u0001\u0001\u0001\u0000", "\u0010", new Object[0], 0);
        Lit118 = new SyntaxTemplate("\u0001\u0001\u0001\u0001\u0000", "\t\u001b\b\"", new Object[0], 0);
        Lit117 = new SyntaxTemplate("\u0001\u0001\u0001\u0001\u0000", "\u0013", new Object[0], 0);
        Lit116 = new SyntaxTemplate("\u0001\u0001\u0001\u0001\u0000", "\u000b", new Object[0], 0);
        Lit115 = (SimpleSymbol) new SimpleSymbol("any$").readResolve();
        SimpleSymbol simpleSymbol5 = (SimpleSymbol) new SimpleSymbol("define-event-helper").readResolve();
        Lit98 = simpleSymbol5;
        Lit114 = new SyntaxTemplate("\u0001\u0001\u0001\u0001\u0000", "\u0018\u0004", new Object[]{PairWithPosition.make(simpleSymbol5, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3063820)}, 0);
        Lit113 = new SyntaxTemplate("\u0001\u0001\u0001\u0001\u0000", "\u0018\u0004", new Object[]{PairWithPosition.make(Lit354, LList.Empty, "/tmp/runtime5309383982059515266.scm", 3059722)}, 0);
        Lit112 = new SyntaxPattern("\f\u0007\f\u000f\f\u0017\f\u001f#", new Object[0], 5);
        Lit111 = (SimpleSymbol) new SimpleSymbol("define-generic-event").readResolve();
        Lit110 = new SyntaxTemplate("\u0001\u0001\u0001\u0001\u0000", "\b\u0011\u0018\u0004\u0011\u0018\f\u0091\u0011\u0018\u0014\u0011\u0018\u001c)\u0011\u0018$\b\u000b\b\u0011\u0018$\b\u0013\b\u0011\u0018,)\u0011\u0018$\b\u000b\b\u0011\u0018$\b\u0013", new Object[]{Lit349, Lit358, PairWithPosition.make(Lit347, Pair.make(Lit420, Pair.make(Pair.make(Lit348, Pair.make(Lit442, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 3014673), PairWithPosition.make(Lit405, PairWithPosition.make(Lit421, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("*this-form*").readResolve(), LList.Empty, "/tmp/runtime5309383982059515266.scm", 3018839), "/tmp/runtime5309383982059515266.scm", 3018773), "/tmp/runtime5309383982059515266.scm", 3018769), Lit359, Lit381}, 0);
        Lit109 = new SyntaxTemplate("\u0001\u0001\u0001\u0001\u0000", "\t\u001b\b\"", new Object[0], 0);
        Lit108 = new SyntaxTemplate("\u0001\u0001\u0001\u0001\u0000", "\u0013", new Object[0], 0);
        Lit107 = (SimpleSymbol) new SimpleSymbol("$").readResolve();
        Lit106 = new SyntaxTemplate("\u0001\u0001\u0001\u0001\u0000", "\u000b", new Object[0], 0);
        Lit105 = new SyntaxTemplate("\u0001\u0001\u0001\u0001\u0000", "\u0018\u0004", new Object[]{PairWithPosition.make(Lit98, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2990092)}, 0);
        Lit104 = new SyntaxTemplate("\u0001\u0001\u0001\u0001\u0000", "\u0018\u0004", new Object[]{PairWithPosition.make(Lit354, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2985994)}, 0);
        Lit103 = new SyntaxPattern("\f\u0007\f\u000f\f\u0017\f\u001f#", new Object[0], 5);
        Lit102 = (SimpleSymbol) new SimpleSymbol("define-event").readResolve();
        Object[] objArr2 = {Lit346};
        SyntaxPattern syntaxPattern2 = new SyntaxPattern("\f\u0018\r\u0007\u0000\b\b", new Object[0], 1);
        SimpleSymbol simpleSymbol6 = (SimpleSymbol) new SimpleSymbol("list").readResolve();
        Lit8 = simpleSymbol6;
        Lit101 = new SyntaxRules(objArr2, new SyntaxRule[]{new SyntaxRule(syntaxPattern2, "\u0003", "\u0011\u0018\u0004\b\u0005\u0003", new Object[]{simpleSymbol6}, 1)}, 1);
        Lit100 = (SimpleSymbol) new SimpleSymbol("*list-for-runtime*").readResolve();
        Lit99 = new SyntaxRules(new Object[]{Lit346}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007,\r\u000f\b\b\b,\r\u0017\u0010\b\b\b", new Object[0], 3), "\u0001\u0003\u0003", "\u0011\u0018\u0004Ù\u0011\u0018\f)\t\u0003\b\r\u000b\b\u0011\u0018\u0014Q\b\r\t\u000b\b\u0011\u0018\u001c\b\u000b\b\u0015\u0013\b\u0011\u0018$\u0011\u0018,Y\u0011\u00184)\u0011\u0018<\b\u0003\b\u0003\b\u0011\u0018D)\u0011\u0018<\b\u0003\b\u0003", new Object[]{Lit354, Lit361, Lit353, Lit171, Lit349, Lit358, Lit124, Lit359, Lit370}, 1)}, 3);
        SimpleSymbol simpleSymbol7 = (SimpleSymbol) new SimpleSymbol("symbol-append").readResolve();
        Lit91 = simpleSymbol7;
        Lit97 = new SyntaxTemplate("\u0001\u0001\u0001", "\u0011\u0018\u0004\u0011\u0018\f\t\u000b\u0011\u0018\u0014\b\u0013", new Object[]{simpleSymbol7, PairWithPosition.make(Lit359, PairWithPosition.make(Lit115, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2756660), "/tmp/runtime5309383982059515266.scm", 2756660), PairWithPosition.make(Lit359, PairWithPosition.make(Lit107, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2756681), "/tmp/runtime5309383982059515266.scm", 2756681)}, 0);
        Lit96 = new SyntaxPattern("\f\u0007\f\u000f\f\u0017\b", new Object[0], 3);
        Lit95 = (SimpleSymbol) new SimpleSymbol("gen-generic-event-name").readResolve();
        Lit94 = new SyntaxTemplate("\u0001\u0001\u0001", "\u0011\u0018\u0004\t\u000b\u0011\u0018\f\b\u0013", new Object[]{Lit91, PairWithPosition.make(Lit359, PairWithPosition.make(Lit107, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2723907), "/tmp/runtime5309383982059515266.scm", 2723907)}, 0);
        Lit93 = new SyntaxPattern("\f\u0007\f\u000f\f\u0017\b", new Object[0], 3);
        Lit92 = (SimpleSymbol) new SimpleSymbol("gen-event-name").readResolve();
        Object[] objArr3 = {Lit346};
        SyntaxPattern syntaxPattern3 = new SyntaxPattern("\f\u0018\f\u0007\f\u000f\f\u0017\f\u001f\f'\b", new Object[0], 5);
        SimpleSymbol simpleSymbol8 = Lit369;
        SimpleSymbol simpleSymbol9 = Lit361;
        PairWithPosition pairWithPositionMake = PairWithPosition.make(Lit370, PairWithPosition.make(Lit372, PairWithPosition.make(Lit364, PairWithPosition.make(Lit374, PairWithPosition.make(Lit363, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1351748), "/tmp/runtime5309383982059515266.scm", 1351729), "/tmp/runtime5309383982059515266.scm", 1351726), "/tmp/runtime5309383982059515266.scm", 1351721), "/tmp/runtime5309383982059515266.scm", 1351696);
        PairWithPosition pairWithPositionMake2 = PairWithPosition.make(Lit371, PairWithPosition.make(PairWithPosition.make(Lit378, PairWithPosition.make(Boolean.FALSE, PairWithPosition.make("Adding ~A to env ~A with value ~A", PairWithPosition.make(Lit372, PairWithPosition.make(Lit373, PairWithPosition.make(Lit363, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1355873), "/tmp/runtime5309383982059515266.scm", 1355856), "/tmp/runtime5309383982059515266.scm", 1355851), "/tmp/runtime5309383982059515266.scm", 1355815), "/tmp/runtime5309383982059515266.scm", 1355812), "/tmp/runtime5309383982059515266.scm", 1355804), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1355804), "/tmp/runtime5309383982059515266.scm", 1355786);
        SimpleSymbol simpleSymbol10 = Lit347;
        SimpleSymbol simpleSymbol11 = Lit369;
        SimpleSymbol simpleSymbol12 = Lit348;
        SimpleSymbol simpleSymbol13 = (SimpleSymbol) new SimpleSymbol("put").readResolve();
        Lit0 = simpleSymbol13;
        SimpleSymbol simpleSymbol14 = Lit361;
        PairWithPosition pairWithPositionMake3 = PairWithPosition.make(Lit411, PairWithPosition.make(Lit372, PairWithPosition.make(Lit364, PairWithPosition.make(Lit374, PairWithPosition.make(Special.optional, PairWithPosition.make(PairWithPosition.make(Lit375, PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1368161), "/tmp/runtime5309383982059515266.scm", 1368146), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1368146), "/tmp/runtime5309383982059515266.scm", 1368135), "/tmp/runtime5309383982059515266.scm", 1368116), "/tmp/runtime5309383982059515266.scm", 1368113), "/tmp/runtime5309383982059515266.scm", 1368108), "/tmp/runtime5309383982059515266.scm", 1368080);
        SimpleSymbol simpleSymbol15 = Lit349;
        PairWithPosition pairWithPositionMake4 = PairWithPosition.make(Lit417, PairWithPosition.make(PairWithPosition.make((SimpleSymbol) new SimpleSymbol("not").readResolve(), PairWithPosition.make(PairWithPosition.make(Lit410, PairWithPosition.make(Lit373, PairWithPosition.make(null, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1372206), "/tmp/runtime5309383982059515266.scm", 1372189), "/tmp/runtime5309383982059515266.scm", 1372184), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1372184), "/tmp/runtime5309383982059515266.scm", 1372179), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(Lit369, Pair.make(Pair.make(Lit348, Pair.make(Lit376, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1376276), PairWithPosition.make(Lit373, PairWithPosition.make(Lit372, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1376325), "/tmp/runtime5309383982059515266.scm", 1376308), "/tmp/runtime5309383982059515266.scm", 1376275), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1376275), "/tmp/runtime5309383982059515266.scm", 1372179), "/tmp/runtime5309383982059515266.scm", 1372174);
        SimpleSymbol simpleSymbol16 = Lit347;
        SimpleSymbol simpleSymbol17 = Lit369;
        SimpleSymbol simpleSymbol18 = Lit348;
        SimpleSymbol simpleSymbol19 = (SimpleSymbol) new SimpleSymbol("get").readResolve();
        Lit1 = simpleSymbol19;
        SimpleSymbol simpleSymbol20 = Lit361;
        PairWithPosition pairWithPositionMake5 = PairWithPosition.make(Lit381, PairWithPosition.make(Lit384, PairWithPosition.make(Lit385, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1511470), "/tmp/runtime5309383982059515266.scm", 1511455), "/tmp/runtime5309383982059515266.scm", 1511440);
        SimpleSymbol simpleSymbol21 = Lit386;
        SimpleSymbol simpleSymbol22 = Lit382;
        SimpleSymbol simpleSymbol23 = Lit383;
        SimpleSymbol simpleSymbol24 = Lit361;
        PairWithPosition pairWithPositionMake6 = PairWithPosition.make(Lit394, PairWithPosition.make(Lit396, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1617967), "/tmp/runtime5309383982059515266.scm", 1617936);
        SimpleSymbol simpleSymbol25 = Lit386;
        SimpleSymbol simpleSymbol26 = Lit395;
        SimpleSymbol simpleSymbol27 = Lit398;
        PairWithPosition pairWithPositionMake7 = PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(PairWithPosition.make(Lit399, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1675285), Pair.make(Pair.make(Lit348, Pair.make((SimpleSymbol) new SimpleSymbol("toastAllowed").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1675285), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1675284);
        SimpleSymbol simpleSymbol28 = Lit353;
        PairWithPosition pairWithPositionMake8 = PairWithPosition.make(PairWithPosition.make(Lit368, PairWithPosition.make(PairWithPosition.make(Lit349, PairWithPosition.make(PairWithPosition.make(Lit403, PairWithPosition.make(Lit400, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("java.lang.Error").readResolve(), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1679413), "/tmp/runtime5309383982059515266.scm", 1679410), "/tmp/runtime5309383982059515266.scm", 1679399), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(Lit400, Pair.make(Pair.make(Lit348, Pair.make((SimpleSymbol) new SimpleSymbol("toString").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1679431), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1679430), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(Lit400, Pair.make(Pair.make(Lit348, Pair.make(Lit402, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1679445), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1679444), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1679444), "/tmp/runtime5309383982059515266.scm", 1679430), "/tmp/runtime5309383982059515266.scm", 1679399), "/tmp/runtime5309383982059515266.scm", 1679395), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1679395), "/tmp/runtime5309383982059515266.scm", 1679386), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1679385);
        PairWithPosition pairWithPositionMake9 = PairWithPosition.make(Lit401, PairWithPosition.make(Lit368, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1683490), "/tmp/runtime5309383982059515266.scm", 1683478);
        SimpleSymbol simpleSymbol29 = Lit347;
        SimpleSymbol simpleSymbol30 = Lit361;
        SimpleSymbol simpleSymbol31 = (SimpleSymbol) new SimpleSymbol("dispatchEvent").readResolve();
        SimpleSymbol simpleSymbol32 = Lit412;
        SimpleSymbol simpleSymbol33 = Lit364;
        SimpleSymbol simpleSymbol34 = Lit422;
        SimpleSymbol simpleSymbol35 = Lit407;
        SimpleSymbol simpleSymbol36 = Lit406;
        PairWithPosition pairWithPositionMake10 = PairWithPosition.make(simpleSymbol31, PairWithPosition.make(simpleSymbol32, PairWithPosition.make(simpleSymbol33, PairWithPosition.make(simpleSymbol34, PairWithPosition.make(simpleSymbol35, PairWithPosition.make(simpleSymbol33, PairWithPosition.make(simpleSymbol36, PairWithPosition.make(Lit413, PairWithPosition.make(simpleSymbol33, PairWithPosition.make(simpleSymbol36, PairWithPosition.make(Lit415, PairWithPosition.make(simpleSymbol33, PairWithPosition.make(Lit423, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1740839), "/tmp/runtime5309383982059515266.scm", 1740836), "/tmp/runtime5309383982059515266.scm", 1740831), "/tmp/runtime5309383982059515266.scm", 1736748), "/tmp/runtime5309383982059515266.scm", 1736745), "/tmp/runtime5309383982059515266.scm", 1736735), "/tmp/runtime5309383982059515266.scm", 1732666), "/tmp/runtime5309383982059515266.scm", 1732663), "/tmp/runtime5309383982059515266.scm", 1732639), "/tmp/runtime5309383982059515266.scm", 1728562), "/tmp/runtime5309383982059515266.scm", 1728559), "/tmp/runtime5309383982059515266.scm", 1728543), "/tmp/runtime5309383982059515266.scm", 1728528);
        SimpleSymbol simpleSymbol37 = Lit364;
        SimpleSymbol simpleSymbol38 = (SimpleSymbol) new SimpleSymbol("boolean").readResolve();
        Lit7 = simpleSymbol38;
        SimpleSymbol simpleSymbol39 = Lit353;
        PairWithPosition pairWithPositionMake11 = PairWithPosition.make(PairWithPosition.make(Lit409, PairWithPosition.make(PairWithPosition.make(Lit425, PairWithPosition.make(Lit407, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1765428), "/tmp/runtime5309383982059515266.scm", 1765412), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1765412), "/tmp/runtime5309383982059515266.scm", 1765394), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1765393);
        SimpleSymbol simpleSymbol40 = Lit349;
        PairWithPosition pairWithPositionMake12 = PairWithPosition.make(Lit408, PairWithPosition.make(Lit409, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1769524), "/tmp/runtime5309383982059515266.scm", 1769494);
        SimpleSymbol simpleSymbol41 = Lit349;
        PairWithPosition pairWithPositionMake13 = PairWithPosition.make(Lit410, PairWithPosition.make(PairWithPosition.make(Lit411, PairWithPosition.make(Lit409, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1773627), "/tmp/runtime5309383982059515266.scm", 1773599), PairWithPosition.make(Lit412, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1773645), "/tmp/runtime5309383982059515266.scm", 1773599), "/tmp/runtime5309383982059515266.scm", 1773594);
        SimpleSymbol simpleSymbol42 = Lit353;
        PairWithPosition pairWithPositionMake14 = PairWithPosition.make(PairWithPosition.make(Lit414, PairWithPosition.make(PairWithPosition.make(Lit438, PairWithPosition.make(Lit407, PairWithPosition.make(Lit413, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1777744), "/tmp/runtime5309383982059515266.scm", 1777720), "/tmp/runtime5309383982059515266.scm", 1777704), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1777704), "/tmp/runtime5309383982059515266.scm", 1777695), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1777694);
        SimpleSymbol simpleSymbol43 = Lit429;
        SimpleSymbol simpleSymbol44 = Lit354;
        SimpleSymbol simpleSymbol45 = Lit430;
        SimpleSymbol simpleSymbol46 = Lit414;
        SimpleSymbol simpleSymbol47 = Lit347;
        SimpleSymbol simpleSymbol48 = Lit380;
        SimpleSymbol simpleSymbol49 = Lit348;
        SimpleSymbol simpleSymbol50 = (SimpleSymbol) new SimpleSymbol("makeList").readResolve();
        Lit41 = simpleSymbol50;
        PairWithPosition pairWithPositionMake15 = PairWithPosition.make(simpleSymbol47, Pair.make(simpleSymbol48, Pair.make(Pair.make(simpleSymbol49, Pair.make(simpleSymbol50, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1814580);
        SimpleSymbol simpleSymbol51 = Lit415;
        IntNum intNumMake = IntNum.make(0);
        Lit24 = intNumMake;
        PairWithPosition pairWithPositionMake16 = PairWithPosition.make(simpleSymbol44, PairWithPosition.make(PairWithPosition.make(simpleSymbol45, PairWithPosition.make(simpleSymbol46, PairWithPosition.make(PairWithPosition.make(pairWithPositionMake15, PairWithPosition.make(simpleSymbol51, PairWithPosition.make(intNumMake, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1814610), "/tmp/runtime5309383982059515266.scm", 1814605), "/tmp/runtime5309383982059515266.scm", 1814579), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1814579), "/tmp/runtime5309383982059515266.scm", 1814571), "/tmp/runtime5309383982059515266.scm", 1814564), PairWithPosition.make(Boolean.TRUE, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1818660), "/tmp/runtime5309383982059515266.scm", 1814564), "/tmp/runtime5309383982059515266.scm", 1810466);
        PairWithPosition pairWithPositionMake17 = PairWithPosition.make(Lit416, PairWithPosition.make(Lit432, PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1826852), "/tmp/runtime5309383982059515266.scm", 1822765), "/tmp/runtime5309383982059515266.scm", 1822754);
        SimpleSymbol simpleSymbol52 = Lit416;
        PairWithPosition pairWithPositionMake18 = PairWithPosition.make(simpleSymbol52, PairWithPosition.make(Lit433, PairWithPosition.make(PairWithPosition.make(Lit354, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(simpleSymbol52, Pair.make(Pair.make(Lit348, Pair.make(Lit419, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1863718), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1863717), PairWithPosition.make(PairWithPosition.make(Lit349, PairWithPosition.make(PairWithPosition.make(Lit417, PairWithPosition.make(PairWithPosition.make(Lit410, PairWithPosition.make(PairWithPosition.make(Lit399, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1880115), PairWithPosition.make(Lit412, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1880122), "/tmp/runtime5309383982059515266.scm", 1880115), "/tmp/runtime5309383982059515266.scm", 1880110), PairWithPosition.make(PairWithPosition.make(Lit434, PairWithPosition.make(Lit413, PairWithPosition.make("PermissionNeeded", LList.Empty, "/tmp/runtime5309383982059515266.scm", 1884224), "/tmp/runtime5309383982059515266.scm", 1884214), "/tmp/runtime5309383982059515266.scm", 1884206), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1884206), "/tmp/runtime5309383982059515266.scm", 1880110), "/tmp/runtime5309383982059515266.scm", 1880105), PairWithPosition.make(PairWithPosition.make(Lit418, PairWithPosition.make(Lit416, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1900604), "/tmp/runtime5309383982059515266.scm", 1900585), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(PairWithPosition.make(Lit399, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1904682), Pair.make(Pair.make(Lit348, Pair.make(Lit435, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1904682), PairWithPosition.make(Lit412, PairWithPosition.make(Lit413, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(Lit416, Pair.make(Pair.make(Lit348, Pair.make(Lit436, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1908803), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1908802), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1908802), "/tmp/runtime5309383982059515266.scm", 1904722), "/tmp/runtime5309383982059515266.scm", 1904706), "/tmp/runtime5309383982059515266.scm", 1904681), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1904681), "/tmp/runtime5309383982059515266.scm", 1900585), "/tmp/runtime5309383982059515266.scm", 1880105), "/tmp/runtime5309383982059515266.scm", 1880101), PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1912869), "/tmp/runtime5309383982059515266.scm", 1880101), "/tmp/runtime5309383982059515266.scm", 1863717), "/tmp/runtime5309383982059515266.scm", 1859619), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1859619), "/tmp/runtime5309383982059515266.scm", 1855533), "/tmp/runtime5309383982059515266.scm", 1855522);
        SimpleSymbol simpleSymbol53 = Lit416;
        SimpleSymbol simpleSymbol54 = Lit361;
        SimpleSymbol simpleSymbol55 = (SimpleSymbol) new SimpleSymbol("dispatchGenericEvent").readResolve();
        SimpleSymbol simpleSymbol56 = Lit412;
        SimpleSymbol simpleSymbol57 = Lit364;
        PairWithPosition pairWithPositionMake19 = PairWithPosition.make(simpleSymbol55, PairWithPosition.make(simpleSymbol56, PairWithPosition.make(simpleSymbol57, PairWithPosition.make(Lit422, PairWithPosition.make(Lit413, PairWithPosition.make(simpleSymbol57, PairWithPosition.make(Lit406, PairWithPosition.make(Lit431, PairWithPosition.make(simpleSymbol57, PairWithPosition.make(Lit7, PairWithPosition.make(Lit415, PairWithPosition.make(simpleSymbol57, PairWithPosition.make(Lit423, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1990702), "/tmp/runtime5309383982059515266.scm", 1990699), "/tmp/runtime5309383982059515266.scm", 1990694), "/tmp/runtime5309383982059515266.scm", 1986619), "/tmp/runtime5309383982059515266.scm", 1986616), "/tmp/runtime5309383982059515266.scm", 1986598), "/tmp/runtime5309383982059515266.scm", 1982515), "/tmp/runtime5309383982059515266.scm", 1982512), "/tmp/runtime5309383982059515266.scm", 1982502), "/tmp/runtime5309383982059515266.scm", 1978425), "/tmp/runtime5309383982059515266.scm", 1978422), "/tmp/runtime5309383982059515266.scm", 1978406), "/tmp/runtime5309383982059515266.scm", 1978384);
        SimpleSymbol simpleSymbol58 = Lit364;
        SimpleSymbol simpleSymbol59 = Lit424;
        SimpleSymbol simpleSymbol60 = (SimpleSymbol) new SimpleSymbol("let*").readResolve();
        PairWithPosition pairWithPositionMake20 = PairWithPosition.make(PairWithPosition.make(Lit428, PairWithPosition.make(PairWithPosition.make(Lit425, PairWithPosition.make(PairWithPosition.make(Lit426, PairWithPosition.make("any$", PairWithPosition.make(PairWithPosition.make(Lit427, PairWithPosition.make(Lit412, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2027608), "/tmp/runtime5309383982059515266.scm", 2027591), PairWithPosition.make("$", PairWithPosition.make(Lit413, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2027629), "/tmp/runtime5309383982059515266.scm", 2027625), "/tmp/runtime5309383982059515266.scm", 2027591), "/tmp/runtime5309383982059515266.scm", 2027584), "/tmp/runtime5309383982059515266.scm", 2027569), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2027569), "/tmp/runtime5309383982059515266.scm", 2027553), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2027553), "/tmp/runtime5309383982059515266.scm", 2027537), PairWithPosition.make(PairWithPosition.make(Lit414, PairWithPosition.make(PairWithPosition.make(Lit411, PairWithPosition.make(Lit428, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2031670), "/tmp/runtime5309383982059515266.scm", 2031642), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2031642), "/tmp/runtime5309383982059515266.scm", 2031633), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2031633), "/tmp/runtime5309383982059515266.scm", 2027536);
        SimpleSymbol simpleSymbol61 = Lit349;
        SimpleSymbol simpleSymbol62 = Lit414;
        SimpleSymbol simpleSymbol63 = Lit429;
        SimpleSymbol simpleSymbol64 = Lit354;
        SimpleSymbol simpleSymbol65 = Lit430;
        SimpleSymbol simpleSymbol66 = Lit383;
        PairWithPosition pairWithPositionMake21 = PairWithPosition.make(simpleSymbol64, PairWithPosition.make(PairWithPosition.make(simpleSymbol65, PairWithPosition.make(simpleSymbol62, PairWithPosition.make(PairWithPosition.make(simpleSymbol66, PairWithPosition.make(Lit412, PairWithPosition.make(PairWithPosition.make(simpleSymbol66, PairWithPosition.make(Lit431, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(Lit380, Pair.make(Pair.make(Lit348, Pair.make(Lit41, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 2048081), PairWithPosition.make(Lit415, PairWithPosition.make(Lit24, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2048111), "/tmp/runtime5309383982059515266.scm", 2048106), "/tmp/runtime5309383982059515266.scm", 2048080), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2048080), "/tmp/runtime5309383982059515266.scm", 2048062), "/tmp/runtime5309383982059515266.scm", 2048056), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2048056), "/tmp/runtime5309383982059515266.scm", 2048040), "/tmp/runtime5309383982059515266.scm", 2048034), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2048034), "/tmp/runtime5309383982059515266.scm", 2048026), "/tmp/runtime5309383982059515266.scm", 2048019), PairWithPosition.make(Boolean.TRUE, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2052115), "/tmp/runtime5309383982059515266.scm", 2048019), "/tmp/runtime5309383982059515266.scm", 2043921);
        PairWithPosition pairWithPositionMake22 = PairWithPosition.make(Lit416, PairWithPosition.make(Lit432, PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2060307), "/tmp/runtime5309383982059515266.scm", 2056220), "/tmp/runtime5309383982059515266.scm", 2056209);
        SimpleSymbol simpleSymbol67 = Lit416;
        PairWithPosition pairWithPositionMake23 = PairWithPosition.make(simpleSymbol67, PairWithPosition.make(Lit433, PairWithPosition.make(PairWithPosition.make(Lit354, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(simpleSymbol67, Pair.make(Pair.make(Lit348, Pair.make(Lit419, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 2072597), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2072596), PairWithPosition.make(PairWithPosition.make(Lit349, PairWithPosition.make(PairWithPosition.make(Lit417, PairWithPosition.make(PairWithPosition.make(Lit410, PairWithPosition.make(PairWithPosition.make(Lit399, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2088994), PairWithPosition.make(Lit412, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2089001), "/tmp/runtime5309383982059515266.scm", 2088994), "/tmp/runtime5309383982059515266.scm", 2088989), PairWithPosition.make(PairWithPosition.make(Lit434, PairWithPosition.make(Lit413, PairWithPosition.make("PermissionNeeded", LList.Empty, "/tmp/runtime5309383982059515266.scm", 2093103), "/tmp/runtime5309383982059515266.scm", 2093093), "/tmp/runtime5309383982059515266.scm", 2093085), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2093085), "/tmp/runtime5309383982059515266.scm", 2088989), "/tmp/runtime5309383982059515266.scm", 2088984), PairWithPosition.make(PairWithPosition.make(Lit418, PairWithPosition.make(Lit416, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2109483), "/tmp/runtime5309383982059515266.scm", 2109464), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(PairWithPosition.make(Lit399, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2113561), Pair.make(Pair.make(Lit348, Pair.make(Lit435, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 2113561), PairWithPosition.make(Lit412, PairWithPosition.make(Lit413, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(Lit416, Pair.make(Pair.make(Lit348, Pair.make(Lit436, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 2117658), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2117657), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2117657), "/tmp/runtime5309383982059515266.scm", 2113601), "/tmp/runtime5309383982059515266.scm", 2113585), "/tmp/runtime5309383982059515266.scm", 2113560), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2113560), "/tmp/runtime5309383982059515266.scm", 2109464), "/tmp/runtime5309383982059515266.scm", 2088984), "/tmp/runtime5309383982059515266.scm", 2088980), PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2121748), "/tmp/runtime5309383982059515266.scm", 2088980), "/tmp/runtime5309383982059515266.scm", 2072596), "/tmp/runtime5309383982059515266.scm", 2068498), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2068498), "/tmp/runtime5309383982059515266.scm", 2064412), "/tmp/runtime5309383982059515266.scm", 2064401);
        SimpleSymbol simpleSymbol68 = Lit416;
        SimpleSymbol simpleSymbol69 = Lit361;
        PairWithPosition pairWithPositionMake24 = PairWithPosition.make(Lit466, PairWithPosition.make(Lit454, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2363427), "/tmp/runtime5309383982059515266.scm", 2363410);
        SimpleSymbol simpleSymbol70 = Lit445;
        SimpleSymbol simpleSymbol71 = Lit352;
        PairWithPosition pairWithPositionMake25 = PairWithPosition.make(Lit450, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2371614);
        SimpleSymbol simpleSymbol72 = Lit353;
        PairWithPosition pairWithPositionMake26 = PairWithPosition.make(PairWithPosition.make(Lit384, PairWithPosition.make(PairWithPosition.make(Lit455, PairWithPosition.make(Lit450, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2375733), "/tmp/runtime5309383982059515266.scm", 2375726), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2375726), "/tmp/runtime5309383982059515266.scm", 2375710), PairWithPosition.make(PairWithPosition.make(Lit390, PairWithPosition.make(PairWithPosition.make(Lit456, PairWithPosition.make(Lit450, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2379826), "/tmp/runtime5309383982059515266.scm", 2379818), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2379818), "/tmp/runtime5309383982059515266.scm", 2379806), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2379806), "/tmp/runtime5309383982059515266.scm", 2375709);
        SimpleSymbol simpleSymbol73 = Lit398;
        SimpleSymbol simpleSymbol74 = Lit390;
        Lit90 = new SyntaxRules(objArr3, new SyntaxRule[]{new SyntaxRule(syntaxPattern3, "\u0001\u0001\u0001\u0001\u0001", "\u0011\u0018\u0004)\u0011\u0018\f\b\u0013)\u0011\u0018\u0014\b\u0003)\u0011\u0018\u001c\b\u000b\u0011\u0018$\u0011\u0018,Ñ\u0011\u00184\u0011\u0018<\u0011\u0018D\u0011\u0018L)\u0011\u0018T\b#\b\u0011\u0018\\\t\u0013\u0018d\u0011\u0018l\u0011\u0018tÑ\u0011\u00184\u0011\u0018|\u0011\u0018D\u0011\u0018\u0084\b\u0011\u0018\u008c\b\u0011\u0018\u0094\b\u0011\u0018\u009c\b\u000b\u0011\u0018¤\u0011\u0018¬\u0011\u0018´ā\u0011\u00184\u0011\u0018¼\u0011\u0018D\u0011\u0018\u0084\b\u0011\u0018Ä\b\u0011\u0018ÌI\u0011\u0018\u0094\b\u0011\u0018\u009c\b\u000b\u0018Ô\u0011\u0018Üa\u0011\u00184\t\u000b\u0011\u0018D\t\u0003\u0018ä\u0091\u0011\u00184\u0011\u0018ì\u0011\u0018D\u0011\u0018ô\b\u0011\u0018\u009c\b\u000b\u0011\u0018ü\u0011\u0018Ą\u0011\u0018Č\u0011\u0018Ĕ\u0011\u0018Ĝ\u0011\u0018Ĥ\u0011\u0018Ĭ\u0011\u0018Ĵ\u0011\u0018ļ\u0089\u0011\u00184\u0011\u0018ń\u0011\u0018Ō\b\u0011\u0018Ŕ\t\u001b\u0018Ŝ\u0011\u0018Ť\u0011\u0018Ŭ\u0011\u0018Ŵ\b\u0011\u00184\u0011\u0018ż\u0011\u0018D\u0011\u0018L\u0011\u0018Ƅ\u0011\u0018ƌ\u0011\u0018Ɣ\u0011\u0018Ɯ\u0011\u0018Ƥ\u0011\u0018Ƭ\u0011\u0018ƴ9\u0011\u0018Ƽ\t\u000b\u0018ǄY\u0011\u0018ǌ)\u0011\u0018\u009c\b\u000b\u0018ǔ\u0018ǜ", new Object[]{Lit354, (SimpleSymbol) new SimpleSymbol("module-extends").readResolve(), (SimpleSymbol) new SimpleSymbol("module-name").readResolve(), (SimpleSymbol) new SimpleSymbol("module-static").readResolve(), PairWithPosition.make((SimpleSymbol) new SimpleSymbol("require").readResolve(), PairWithPosition.make((SimpleSymbol) new SimpleSymbol("<com.google.youngandroid.runtime>").readResolve(), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1265681), "/tmp/runtime5309383982059515266.scm", 1265672), PairWithPosition.make(Lit361, PairWithPosition.make(PairWithPosition.make(Lit427, PairWithPosition.make(Lit363, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1273889), "/tmp/runtime5309383982059515266.scm", 1273872), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(Lit362, Pair.make(Pair.make(Lit348, Pair.make((SimpleSymbol) new SimpleSymbol("getSimpleName").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1277963), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(Lit362, Pair.make(Pair.make(Lit348, Pair.make((SimpleSymbol) new SimpleSymbol("getClass").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1277980), PairWithPosition.make(Lit363, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1277991), "/tmp/runtime5309383982059515266.scm", 1277979), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1277979), "/tmp/runtime5309383982059515266.scm", 1277962), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1277962), "/tmp/runtime5309383982059515266.scm", 1273872), "/tmp/runtime5309383982059515266.scm", 1273864), Lit361, PairWithPosition.make(Lit365, PairWithPosition.make(Lit366, PairWithPosition.make(Lit364, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("android.os.Bundle").readResolve(), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1286180), "/tmp/runtime5309383982059515266.scm", 1286177), "/tmp/runtime5309383982059515266.scm", 1286170), "/tmp/runtime5309383982059515266.scm", 1286160), Lit364, Lit424, PairWithPosition.make(Lit347, Pair.make((SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.AppInventorCompatActivity").readResolve(), Pair.make(Pair.make(Lit348, Pair.make((SimpleSymbol) new SimpleSymbol("setClassicModeFromYail").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1294347), (SimpleSymbol) new SimpleSymbol("invoke-special").readResolve(), PairWithPosition.make(PairWithPosition.make(Lit399, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1298472), PairWithPosition.make(PairWithPosition.make(Lit359, PairWithPosition.make(Lit365, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1298480), "/tmp/runtime5309383982059515266.scm", 1298480), PairWithPosition.make(Lit366, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1298489), "/tmp/runtime5309383982059515266.scm", 1298479), "/tmp/runtime5309383982059515266.scm", 1298472), PairWithPosition.make(Lit361, PairWithPosition.make(Lit367, PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1306653), "/tmp/runtime5309383982059515266.scm", 1306640), "/tmp/runtime5309383982059515266.scm", 1306632), PairWithPosition.make(Lit361, PairWithPosition.make(PairWithPosition.make(Lit371, PairWithPosition.make(Lit368, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1314850), "/tmp/runtime5309383982059515266.scm", 1314832), PairWithPosition.make(PairWithPosition.make(Lit398, PairWithPosition.make(Lit367, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make((SimpleSymbol) new SimpleSymbol("android.util.Log").readResolve(), Pair.make(Pair.make(Lit348, Pair.make((SimpleSymbol) new SimpleSymbol("i").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1318942), PairWithPosition.make("YAIL", PairWithPosition.make(Lit368, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1318968), "/tmp/runtime5309383982059515266.scm", 1318961), "/tmp/runtime5309383982059515266.scm", 1318941), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1318941), "/tmp/runtime5309383982059515266.scm", 1318928), "/tmp/runtime5309383982059515266.scm", 1318922), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1318922), "/tmp/runtime5309383982059515266.scm", 1314832), "/tmp/runtime5309383982059515266.scm", 1314824), Lit373, simpleSymbol8, PairWithPosition.make(Lit347, Pair.make(simpleSymbol8, Pair.make(Pair.make(Lit348, Pair.make(Lit377, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1343499), Lit458, Lit359, PairWithPosition.make(simpleSymbol9, PairWithPosition.make(pairWithPositionMake, PairWithPosition.make(pairWithPositionMake2, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(simpleSymbol10, Pair.make(simpleSymbol11, Pair.make(Pair.make(simpleSymbol12, Pair.make(simpleSymbol13, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1359883), PairWithPosition.make(Lit373, PairWithPosition.make(Lit372, PairWithPosition.make(Lit363, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1359933), "/tmp/runtime5309383982059515266.scm", 1359928), "/tmp/runtime5309383982059515266.scm", 1359911), "/tmp/runtime5309383982059515266.scm", 1359882), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1359882), "/tmp/runtime5309383982059515266.scm", 1355786), "/tmp/runtime5309383982059515266.scm", 1351696), "/tmp/runtime5309383982059515266.scm", 1351688), PairWithPosition.make(simpleSymbol14, PairWithPosition.make(pairWithPositionMake3, PairWithPosition.make(PairWithPosition.make(simpleSymbol15, PairWithPosition.make(pairWithPositionMake4, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(simpleSymbol16, Pair.make(simpleSymbol17, Pair.make(Pair.make(simpleSymbol18, Pair.make(simpleSymbol19, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1380367), PairWithPosition.make(Lit373, PairWithPosition.make(Lit372, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1380412), "/tmp/runtime5309383982059515266.scm", 1380395), "/tmp/runtime5309383982059515266.scm", 1380366), PairWithPosition.make(Lit375, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1384462), "/tmp/runtime5309383982059515266.scm", 1380366), "/tmp/runtime5309383982059515266.scm", 1372174), "/tmp/runtime5309383982059515266.scm", 1372170), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1372170), "/tmp/runtime5309383982059515266.scm", 1368080), "/tmp/runtime5309383982059515266.scm", 1368072), PairWithPosition.make(Lit361, PairWithPosition.make(PairWithPosition.make(Lit408, PairWithPosition.make(Lit372, PairWithPosition.make(Lit364, PairWithPosition.make(Lit374, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1392694), "/tmp/runtime5309383982059515266.scm", 1392691), "/tmp/runtime5309383982059515266.scm", 1392686), "/tmp/runtime5309383982059515266.scm", 1392656), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(Lit369, Pair.make(Pair.make(Lit348, Pair.make(Lit376, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1396747), PairWithPosition.make(Lit373, PairWithPosition.make(Lit372, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1396796), "/tmp/runtime5309383982059515266.scm", 1396779), "/tmp/runtime5309383982059515266.scm", 1396746), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1396746), "/tmp/runtime5309383982059515266.scm", 1392656), "/tmp/runtime5309383982059515266.scm", 1392648), Lit379, PairWithPosition.make(Lit347, Pair.make(Lit369, Pair.make(Pair.make(Lit348, Pair.make(Lit377, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1409035), Lit426, PairWithPosition.make("-global-vars", LList.Empty, "/tmp/runtime5309383982059515266.scm", 1417257), PairWithPosition.make(Lit361, PairWithPosition.make(PairWithPosition.make(Lit448, PairWithPosition.make(Lit372, PairWithPosition.make(Lit364, PairWithPosition.make(Lit374, PairWithPosition.make(Lit363, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1425482), "/tmp/runtime5309383982059515266.scm", 1425463), "/tmp/runtime5309383982059515266.scm", 1425460), "/tmp/runtime5309383982059515266.scm", 1425455), "/tmp/runtime5309383982059515266.scm", 1425424), PairWithPosition.make(PairWithPosition.make(Lit371, PairWithPosition.make(PairWithPosition.make(Lit378, PairWithPosition.make(Boolean.FALSE, PairWithPosition.make("Adding ~A to env ~A with value ~A", PairWithPosition.make(Lit372, PairWithPosition.make(Lit379, PairWithPosition.make(Lit363, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1429607), "/tmp/runtime5309383982059515266.scm", 1429584), "/tmp/runtime5309383982059515266.scm", 1429579), "/tmp/runtime5309383982059515266.scm", 1429543), "/tmp/runtime5309383982059515266.scm", 1429540), "/tmp/runtime5309383982059515266.scm", 1429532), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1429532), "/tmp/runtime5309383982059515266.scm", 1429514), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(Lit369, Pair.make(Pair.make(Lit348, Pair.make(Lit0, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1433611), PairWithPosition.make(Lit379, PairWithPosition.make(Lit372, PairWithPosition.make(Lit363, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1433667), "/tmp/runtime5309383982059515266.scm", 1433662), "/tmp/runtime5309383982059515266.scm", 1433639), "/tmp/runtime5309383982059515266.scm", 1433610), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1433610), "/tmp/runtime5309383982059515266.scm", 1429514), "/tmp/runtime5309383982059515266.scm", 1425424), "/tmp/runtime5309383982059515266.scm", 1425416), PairWithPosition.make(null, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1450024), (SimpleSymbol) new SimpleSymbol("form-name-symbol").readResolve(), Lit374, PairWithPosition.make(Lit361, PairWithPosition.make(Lit382, PairWithPosition.make(Lit364, PairWithPosition.make(Lit380, PairWithPosition.make(PairWithPosition.make(Lit359, PairWithPosition.make(LList.Empty, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1474616), "/tmp/runtime5309383982059515266.scm", 1474616), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1474615), "/tmp/runtime5309383982059515266.scm", 1474599), "/tmp/runtime5309383982059515266.scm", 1474596), "/tmp/runtime5309383982059515266.scm", 1474576), "/tmp/runtime5309383982059515266.scm", 1474568), PairWithPosition.make(Lit361, PairWithPosition.make(Lit387, PairWithPosition.make(Lit364, PairWithPosition.make(Lit380, PairWithPosition.make(PairWithPosition.make(Lit359, PairWithPosition.make(LList.Empty, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1495098), "/tmp/runtime5309383982059515266.scm", 1495098), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1495097), "/tmp/runtime5309383982059515266.scm", 1495081), "/tmp/runtime5309383982059515266.scm", 1495078), "/tmp/runtime5309383982059515266.scm", 1495056), "/tmp/runtime5309383982059515266.scm", 1495048), PairWithPosition.make(simpleSymbol20, PairWithPosition.make(pairWithPositionMake5, PairWithPosition.make(PairWithPosition.make(simpleSymbol21, PairWithPosition.make(simpleSymbol22, PairWithPosition.make(PairWithPosition.make(simpleSymbol23, PairWithPosition.make(PairWithPosition.make(simpleSymbol23, PairWithPosition.make(Lit384, PairWithPosition.make(Lit385, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1519659), "/tmp/runtime5309383982059515266.scm", 1519644), "/tmp/runtime5309383982059515266.scm", 1519638), PairWithPosition.make(Lit382, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1523734), "/tmp/runtime5309383982059515266.scm", 1519638), "/tmp/runtime5309383982059515266.scm", 1519632), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1519632), "/tmp/runtime5309383982059515266.scm", 1515536), "/tmp/runtime5309383982059515266.scm", 1515530), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1515530), "/tmp/runtime5309383982059515266.scm", 1511440), "/tmp/runtime5309383982059515266.scm", 1511432), PairWithPosition.make(Lit361, PairWithPosition.make(PairWithPosition.make(Lit467, PairWithPosition.make(Lit388, PairWithPosition.make(Lit389, PairWithPosition.make(Lit384, PairWithPosition.make(Lit390, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1540176), "/tmp/runtime5309383982059515266.scm", 1540161), "/tmp/runtime5309383982059515266.scm", 1540146), "/tmp/runtime5309383982059515266.scm", 1540131), "/tmp/runtime5309383982059515266.scm", 1540112), PairWithPosition.make(PairWithPosition.make(Lit386, PairWithPosition.make(Lit387, PairWithPosition.make(PairWithPosition.make(Lit383, PairWithPosition.make(PairWithPosition.make(Lit8, PairWithPosition.make(Lit388, PairWithPosition.make(Lit389, PairWithPosition.make(Lit384, PairWithPosition.make(Lit390, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1548361), "/tmp/runtime5309383982059515266.scm", 1548346), "/tmp/runtime5309383982059515266.scm", 1548331), "/tmp/runtime5309383982059515266.scm", 1548316), "/tmp/runtime5309383982059515266.scm", 1548310), PairWithPosition.make(Lit387, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1552406), "/tmp/runtime5309383982059515266.scm", 1548310), "/tmp/runtime5309383982059515266.scm", 1548304), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1548304), "/tmp/runtime5309383982059515266.scm", 1544208), "/tmp/runtime5309383982059515266.scm", 1544202), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1544202), "/tmp/runtime5309383982059515266.scm", 1540112), "/tmp/runtime5309383982059515266.scm", 1540104), PairWithPosition.make(Lit361, PairWithPosition.make(Lit391, PairWithPosition.make(Lit364, PairWithPosition.make(Lit380, PairWithPosition.make(PairWithPosition.make(Lit359, PairWithPosition.make(LList.Empty, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1564731), "/tmp/runtime5309383982059515266.scm", 1564731), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1564730), "/tmp/runtime5309383982059515266.scm", 1564714), "/tmp/runtime5309383982059515266.scm", 1564711), "/tmp/runtime5309383982059515266.scm", 1564688), "/tmp/runtime5309383982059515266.scm", 1564680), PairWithPosition.make(Lit361, PairWithPosition.make(PairWithPosition.make(Lit360, PairWithPosition.make(Lit392, PairWithPosition.make(Lit393, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1577000), "/tmp/runtime5309383982059515266.scm", 1576996), "/tmp/runtime5309383982059515266.scm", 1576976), PairWithPosition.make(PairWithPosition.make(Lit386, PairWithPosition.make(Lit391, PairWithPosition.make(PairWithPosition.make(Lit383, PairWithPosition.make(PairWithPosition.make(Lit8, PairWithPosition.make(Lit392, PairWithPosition.make(Lit393, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1585184), "/tmp/runtime5309383982059515266.scm", 1585180), "/tmp/runtime5309383982059515266.scm", 1585174), PairWithPosition.make(Lit391, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1589270), "/tmp/runtime5309383982059515266.scm", 1585174), "/tmp/runtime5309383982059515266.scm", 1585168), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1585168), "/tmp/runtime5309383982059515266.scm", 1581072), "/tmp/runtime5309383982059515266.scm", 1581066), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1581066), "/tmp/runtime5309383982059515266.scm", 1576976), "/tmp/runtime5309383982059515266.scm", 1576968), PairWithPosition.make(Lit361, PairWithPosition.make(Lit395, PairWithPosition.make(Lit364, PairWithPosition.make(Lit380, PairWithPosition.make(PairWithPosition.make(Lit359, PairWithPosition.make(LList.Empty, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1609788), "/tmp/runtime5309383982059515266.scm", 1609788), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1609787), "/tmp/runtime5309383982059515266.scm", 1609771), "/tmp/runtime5309383982059515266.scm", 1609768), "/tmp/runtime5309383982059515266.scm", 1609744), "/tmp/runtime5309383982059515266.scm", 1609736), PairWithPosition.make(simpleSymbol24, PairWithPosition.make(pairWithPositionMake6, PairWithPosition.make(PairWithPosition.make(simpleSymbol25, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(PairWithPosition.make(Lit383, PairWithPosition.make(Lit396, PairWithPosition.make(simpleSymbol26, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1630230), "/tmp/runtime5309383982059515266.scm", 1626134), "/tmp/runtime5309383982059515266.scm", 1626128), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1626128), "/tmp/runtime5309383982059515266.scm", 1622032), "/tmp/runtime5309383982059515266.scm", 1622026), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1622026), "/tmp/runtime5309383982059515266.scm", 1617936), "/tmp/runtime5309383982059515266.scm", 1617928), PairWithPosition.make(Lit361, PairWithPosition.make(PairWithPosition.make(Lit401, PairWithPosition.make(Lit397, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1638428), "/tmp/runtime5309383982059515266.scm", 1638416), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make((SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.util.RetValManager").readResolve(), Pair.make(Pair.make(Lit348, Pair.make((SimpleSymbol) new SimpleSymbol("sendError").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1642507), PairWithPosition.make(Lit397, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1642578), "/tmp/runtime5309383982059515266.scm", 1642506), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1642506), "/tmp/runtime5309383982059515266.scm", 1638416), "/tmp/runtime5309383982059515266.scm", 1638408), PairWithPosition.make(Lit418, PairWithPosition.make(Lit400, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1650723), "/tmp/runtime5309383982059515266.scm", 1650704), PairWithPosition.make(Lit440, PairWithPosition.make(Lit404, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("<com.google.appinventor.components.runtime.errors.YailRuntimeError>").readResolve(), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1654825), "/tmp/runtime5309383982059515266.scm", 1654808), "/tmp/runtime5309383982059515266.scm", 1654794), Lit349, PairWithPosition.make(PairWithPosition.make(simpleSymbol27, PairWithPosition.make(pairWithPositionMake7, PairWithPosition.make(PairWithPosition.make(simpleSymbol28, PairWithPosition.make(pairWithPositionMake8, PairWithPosition.make(pairWithPositionMake9, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(simpleSymbol29, Pair.make(PairWithPosition.make(PairWithPosition.make(simpleSymbol29, Pair.make((SimpleSymbol) new SimpleSymbol("android.widget.Toast").readResolve(), Pair.make(Pair.make(Lit348, Pair.make((SimpleSymbol) new SimpleSymbol("makeText").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1687576), PairWithPosition.make(PairWithPosition.make(Lit399, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1687606), PairWithPosition.make(Lit368, PairWithPosition.make(IntNum.make(5), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1687621), "/tmp/runtime5309383982059515266.scm", 1687613), "/tmp/runtime5309383982059515266.scm", 1687606), "/tmp/runtime5309383982059515266.scm", 1687575), Pair.make(Pair.make(Lit348, Pair.make((SimpleSymbol) new SimpleSymbol("show").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1687575), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1687574), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1687574), "/tmp/runtime5309383982059515266.scm", 1683478), "/tmp/runtime5309383982059515266.scm", 1679385), "/tmp/runtime5309383982059515266.scm", 1679380), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1679380), "/tmp/runtime5309383982059515266.scm", 1675284), "/tmp/runtime5309383982059515266.scm", 1675278), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make((SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.util.RuntimeErrorAlert").readResolve(), Pair.make(Pair.make(Lit348, Pair.make((SimpleSymbol) new SimpleSymbol("alert").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1695759), PairWithPosition.make(PairWithPosition.make(Lit399, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1699855), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(Lit400, Pair.make(Pair.make(Lit348, Pair.make(Lit402, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1703952), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1703951), PairWithPosition.make(PairWithPosition.make(Lit349, PairWithPosition.make(PairWithPosition.make(Lit403, PairWithPosition.make(Lit400, PairWithPosition.make(Lit404, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1708065), "/tmp/runtime5309383982059515266.scm", 1708062), "/tmp/runtime5309383982059515266.scm", 1708051), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(PairWithPosition.make(Lit405, PairWithPosition.make(Lit404, PairWithPosition.make(Lit400, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1708105), "/tmp/runtime5309383982059515266.scm", 1708088), "/tmp/runtime5309383982059515266.scm", 1708084), Pair.make(Pair.make(Lit348, Pair.make((SimpleSymbol) new SimpleSymbol("getErrorType").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1708084), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1708083), PairWithPosition.make("Runtime Error", LList.Empty, "/tmp/runtime5309383982059515266.scm", 1708123), "/tmp/runtime5309383982059515266.scm", 1708083), "/tmp/runtime5309383982059515266.scm", 1708051), "/tmp/runtime5309383982059515266.scm", 1708047), PairWithPosition.make("End Application", LList.Empty, "/tmp/runtime5309383982059515266.scm", 1712143), "/tmp/runtime5309383982059515266.scm", 1708047), "/tmp/runtime5309383982059515266.scm", 1703951), "/tmp/runtime5309383982059515266.scm", 1699855), "/tmp/runtime5309383982059515266.scm", 1695758), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1695758), "/tmp/runtime5309383982059515266.scm", 1675278), PairWithPosition.make(simpleSymbol30, PairWithPosition.make(pairWithPositionMake10, PairWithPosition.make(simpleSymbol37, PairWithPosition.make(simpleSymbol38, PairWithPosition.make(PairWithPosition.make(simpleSymbol39, PairWithPosition.make(pairWithPositionMake11, PairWithPosition.make(PairWithPosition.make(simpleSymbol40, PairWithPosition.make(pairWithPositionMake12, PairWithPosition.make(PairWithPosition.make(simpleSymbol41, PairWithPosition.make(pairWithPositionMake13, PairWithPosition.make(PairWithPosition.make(simpleSymbol42, PairWithPosition.make(pairWithPositionMake14, PairWithPosition.make(PairWithPosition.make(simpleSymbol43, PairWithPosition.make(pairWithPositionMake16, PairWithPosition.make(pairWithPositionMake17, PairWithPosition.make(pairWithPositionMake18, PairWithPosition.make(PairWithPosition.make(simpleSymbol53, PairWithPosition.make(Lit437, PairWithPosition.make(PairWithPosition.make(Lit354, PairWithPosition.make(PairWithPosition.make(Lit371, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(simpleSymbol53, Pair.make(Pair.make(Lit348, Pair.make(Lit402, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1925176), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1925175), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1925175), "/tmp/runtime5309383982059515266.scm", 1925157), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(Lit416, Pair.make(Pair.make(Lit348, Pair.make(Lit419, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1933350), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1933349), PairWithPosition.make(PairWithPosition.make(Lit418, PairWithPosition.make(Lit416, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1937464), "/tmp/runtime5309383982059515266.scm", 1937445), PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1941541), "/tmp/runtime5309383982059515266.scm", 1937445), "/tmp/runtime5309383982059515266.scm", 1933349), "/tmp/runtime5309383982059515266.scm", 1925157), "/tmp/runtime5309383982059515266.scm", 1921059), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1921059), "/tmp/runtime5309383982059515266.scm", 1916973), "/tmp/runtime5309383982059515266.scm", 1916962), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1916962), "/tmp/runtime5309383982059515266.scm", 1855522), "/tmp/runtime5309383982059515266.scm", 1822754), "/tmp/runtime5309383982059515266.scm", 1810466), "/tmp/runtime5309383982059515266.scm", 1806369), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1806369), "/tmp/runtime5309383982059515266.scm", 1777694), "/tmp/runtime5309383982059515266.scm", 1777689), PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1945625), "/tmp/runtime5309383982059515266.scm", 1777689), "/tmp/runtime5309383982059515266.scm", 1773594), "/tmp/runtime5309383982059515266.scm", 1773590), PairWithPosition.make(PairWithPosition.make(Lit354, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(Lit420, Pair.make(Pair.make(Lit348, Pair.make((SimpleSymbol) new SimpleSymbol("unregisterEventForDelegation").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 1957913), PairWithPosition.make(PairWithPosition.make(Lit405, PairWithPosition.make(Lit421, PairWithPosition.make(PairWithPosition.make(Lit399, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1962080), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1962080), "/tmp/runtime5309383982059515266.scm", 1962014), "/tmp/runtime5309383982059515266.scm", 1962010), PairWithPosition.make(Lit407, PairWithPosition.make(Lit413, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1966130), "/tmp/runtime5309383982059515266.scm", 1966106), "/tmp/runtime5309383982059515266.scm", 1962010), "/tmp/runtime5309383982059515266.scm", 1957912), PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1970200), "/tmp/runtime5309383982059515266.scm", 1957912), "/tmp/runtime5309383982059515266.scm", 1953814), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1953814), "/tmp/runtime5309383982059515266.scm", 1773590), "/tmp/runtime5309383982059515266.scm", 1769494), "/tmp/runtime5309383982059515266.scm", 1769490), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1769490), "/tmp/runtime5309383982059515266.scm", 1765393), "/tmp/runtime5309383982059515266.scm", 1765388), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1765388), "/tmp/runtime5309383982059515266.scm", 1740862), "/tmp/runtime5309383982059515266.scm", 1740859), "/tmp/runtime5309383982059515266.scm", 1728528), "/tmp/runtime5309383982059515266.scm", 1728520), PairWithPosition.make(simpleSymbol54, PairWithPosition.make(pairWithPositionMake19, PairWithPosition.make(simpleSymbol58, PairWithPosition.make(simpleSymbol59, PairWithPosition.make(PairWithPosition.make(simpleSymbol60, PairWithPosition.make(pairWithPositionMake20, PairWithPosition.make(PairWithPosition.make(simpleSymbol61, PairWithPosition.make(simpleSymbol62, PairWithPosition.make(PairWithPosition.make(simpleSymbol63, PairWithPosition.make(pairWithPositionMake21, PairWithPosition.make(pairWithPositionMake22, PairWithPosition.make(pairWithPositionMake23, PairWithPosition.make(PairWithPosition.make(simpleSymbol68, PairWithPosition.make(Lit437, PairWithPosition.make(PairWithPosition.make(Lit354, PairWithPosition.make(PairWithPosition.make(Lit371, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(simpleSymbol68, Pair.make(Pair.make(Lit348, Pair.make(Lit402, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 2134055), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2134054), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2134054), "/tmp/runtime5309383982059515266.scm", 2134036), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(Lit416, Pair.make(Pair.make(Lit348, Pair.make(Lit419, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 2142229), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2142228), PairWithPosition.make(PairWithPosition.make(Lit418, PairWithPosition.make(Lit416, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2146343), "/tmp/runtime5309383982059515266.scm", 2146324), PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2150420), "/tmp/runtime5309383982059515266.scm", 2146324), "/tmp/runtime5309383982059515266.scm", 2142228), "/tmp/runtime5309383982059515266.scm", 2134036), "/tmp/runtime5309383982059515266.scm", 2129938), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2129938), "/tmp/runtime5309383982059515266.scm", 2125852), "/tmp/runtime5309383982059515266.scm", 2125841), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2125841), "/tmp/runtime5309383982059515266.scm", 2064401), "/tmp/runtime5309383982059515266.scm", 2056209), "/tmp/runtime5309383982059515266.scm", 2043921), "/tmp/runtime5309383982059515266.scm", 2039824), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2039824), "/tmp/runtime5309383982059515266.scm", 2035728), "/tmp/runtime5309383982059515266.scm", 2035724), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2035724), "/tmp/runtime5309383982059515266.scm", 2027536), "/tmp/runtime5309383982059515266.scm", 2027530), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2027530), "/tmp/runtime5309383982059515266.scm", 1990725), "/tmp/runtime5309383982059515266.scm", 1990722), "/tmp/runtime5309383982059515266.scm", 1978384), "/tmp/runtime5309383982059515266.scm", 1978376), PairWithPosition.make(Lit361, PairWithPosition.make(PairWithPosition.make(Lit438, PairWithPosition.make(Lit439, PairWithPosition.make(Lit413, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2158638), "/tmp/runtime5309383982059515266.scm", 2158624), "/tmp/runtime5309383982059515266.scm", 2158608), PairWithPosition.make(PairWithPosition.make(Lit411, PairWithPosition.make(PairWithPosition.make(Lit425, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(Lit420, Pair.make(Pair.make(Lit348, Pair.make((SimpleSymbol) new SimpleSymbol("makeFullEventName").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 2170893), PairWithPosition.make(Lit439, PairWithPosition.make(Lit413, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2175003), "/tmp/runtime5309383982059515266.scm", 2174989), "/tmp/runtime5309383982059515266.scm", 2170892), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2170892), "/tmp/runtime5309383982059515266.scm", 2166795), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2166795), "/tmp/runtime5309383982059515266.scm", 2162698), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2162698), "/tmp/runtime5309383982059515266.scm", 2158608), "/tmp/runtime5309383982059515266.scm", 2158600), PairWithPosition.make((SimpleSymbol) new SimpleSymbol("$define").readResolve(), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2191376), PairWithPosition.make(Lit361, PairWithPosition.make(PairWithPosition.make(Lit460, PairWithPosition.make(Lit444, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2203683), "/tmp/runtime5309383982059515266.scm", 2203666), PairWithPosition.make(PairWithPosition.make(Lit440, PairWithPosition.make(Lit441, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("<com.google.appinventor.components.runtime.EventDispatcher>").readResolve(), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2211854), "/tmp/runtime5309383982059515266.scm", 2207770), "/tmp/runtime5309383982059515266.scm", 2207756), PairWithPosition.make(PairWithPosition.make(Lit445, PairWithPosition.make(PairWithPosition.make(Lit352, PairWithPosition.make(PairWithPosition.make(Lit443, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2215966), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(Lit441, Pair.make(Pair.make(Lit348, Pair.make(Lit442, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 2224153), PairWithPosition.make(PairWithPosition.make(Lit405, PairWithPosition.make(Lit421, PairWithPosition.make(PairWithPosition.make(Lit399, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2228319), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2228319), "/tmp/runtime5309383982059515266.scm", 2228253), "/tmp/runtime5309383982059515266.scm", 2228249), PairWithPosition.make(PairWithPosition.make(Lit446, PairWithPosition.make(Lit443, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2232350), "/tmp/runtime5309383982059515266.scm", 2232345), PairWithPosition.make(PairWithPosition.make((SimpleSymbol) new SimpleSymbol("cdr").readResolve(), PairWithPosition.make(Lit443, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2236446), "/tmp/runtime5309383982059515266.scm", 2236441), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2236441), "/tmp/runtime5309383982059515266.scm", 2232345), "/tmp/runtime5309383982059515266.scm", 2228249), "/tmp/runtime5309383982059515266.scm", 2224152), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2224152), "/tmp/runtime5309383982059515266.scm", 2215966), "/tmp/runtime5309383982059515266.scm", 2215958), PairWithPosition.make(Lit444, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2240534), "/tmp/runtime5309383982059515266.scm", 2215958), "/tmp/runtime5309383982059515266.scm", 2215948), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2215948), "/tmp/runtime5309383982059515266.scm", 2207756), "/tmp/runtime5309383982059515266.scm", 2203666), "/tmp/runtime5309383982059515266.scm", 2203658), PairWithPosition.make(Lit361, PairWithPosition.make(PairWithPosition.make(Lit465, PairWithPosition.make(Lit449, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2252841), "/tmp/runtime5309383982059515266.scm", 2252818), PairWithPosition.make(PairWithPosition.make(Lit445, PairWithPosition.make(PairWithPosition.make(Lit352, PairWithPosition.make(PairWithPosition.make(Lit447, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2261022), PairWithPosition.make(PairWithPosition.make(Lit353, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit392, PairWithPosition.make(PairWithPosition.make(Lit446, PairWithPosition.make(Lit447, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2265128), "/tmp/runtime5309383982059515266.scm", 2265123), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2265123), "/tmp/runtime5309383982059515266.scm", 2265118), PairWithPosition.make(PairWithPosition.make(Lit393, PairWithPosition.make(PairWithPosition.make(Lit451, PairWithPosition.make(Lit447, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2269231), "/tmp/runtime5309383982059515266.scm", 2269225), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2269225), "/tmp/runtime5309383982059515266.scm", 2269214), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2269214), "/tmp/runtime5309383982059515266.scm", 2265117), PairWithPosition.make(PairWithPosition.make(Lit448, PairWithPosition.make(Lit392, PairWithPosition.make(PairWithPosition.make(Lit393, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2273341), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2273341), "/tmp/runtime5309383982059515266.scm", 2273337), "/tmp/runtime5309383982059515266.scm", 2273306), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2273306), "/tmp/runtime5309383982059515266.scm", 2265117), "/tmp/runtime5309383982059515266.scm", 2265112), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2265112), "/tmp/runtime5309383982059515266.scm", 2261022), "/tmp/runtime5309383982059515266.scm", 2261014), PairWithPosition.make(Lit449, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2277398), "/tmp/runtime5309383982059515266.scm", 2261014), "/tmp/runtime5309383982059515266.scm", 2261004), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2261004), "/tmp/runtime5309383982059515266.scm", 2252818), "/tmp/runtime5309383982059515266.scm", 2252810), PairWithPosition.make(Lit361, PairWithPosition.make(PairWithPosition.make(Lit463, PairWithPosition.make(Lit454, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2289701), "/tmp/runtime5309383982059515266.scm", 2289682), PairWithPosition.make(PairWithPosition.make(Lit445, PairWithPosition.make(PairWithPosition.make(Lit352, PairWithPosition.make(PairWithPosition.make(Lit450, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2293790), PairWithPosition.make(PairWithPosition.make(Lit353, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit384, PairWithPosition.make(PairWithPosition.make(Lit455, PairWithPosition.make(Lit450, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2297909), "/tmp/runtime5309383982059515266.scm", 2297902), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2297902), "/tmp/runtime5309383982059515266.scm", 2297886), PairWithPosition.make(PairWithPosition.make(Lit390, PairWithPosition.make(PairWithPosition.make(Lit456, PairWithPosition.make(Lit450, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2302002), "/tmp/runtime5309383982059515266.scm", 2301994), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2301994), "/tmp/runtime5309383982059515266.scm", 2301982), PairWithPosition.make(PairWithPosition.make(Lit389, PairWithPosition.make(PairWithPosition.make(Lit451, PairWithPosition.make(Lit450, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2306100), "/tmp/runtime5309383982059515266.scm", 2306094), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2306094), "/tmp/runtime5309383982059515266.scm", 2306078), PairWithPosition.make(PairWithPosition.make(Lit452, PairWithPosition.make(PairWithPosition.make(Lit411, PairWithPosition.make(PairWithPosition.make(Lit446, PairWithPosition.make(Lit450, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2310228), "/tmp/runtime5309383982059515266.scm", 2310223), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2310223), "/tmp/runtime5309383982059515266.scm", 2310195), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2310195), "/tmp/runtime5309383982059515266.scm", 2310174), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2310174), "/tmp/runtime5309383982059515266.scm", 2306078), "/tmp/runtime5309383982059515266.scm", 2301982), "/tmp/runtime5309383982059515266.scm", 2297885), PairWithPosition.make(PairWithPosition.make(Lit353, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit453, PairWithPosition.make(PairWithPosition.make(Lit377, PairWithPosition.make(Lit389, PairWithPosition.make(Lit452, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2326599), "/tmp/runtime5309383982059515266.scm", 2326584), "/tmp/runtime5309383982059515266.scm", 2326578), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2326578), "/tmp/runtime5309383982059515266.scm", 2326560), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2326559), PairWithPosition.make(PairWithPosition.make(Lit386, PairWithPosition.make(PairWithPosition.make(Lit457, PairWithPosition.make(PairWithPosition.make(Lit399, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2334761), PairWithPosition.make(Lit384, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2334768), "/tmp/runtime5309383982059515266.scm", 2334761), "/tmp/runtime5309383982059515266.scm", 2334754), PairWithPosition.make(Lit453, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2334784), "/tmp/runtime5309383982059515266.scm", 2334754), "/tmp/runtime5309383982059515266.scm", 2334748), PairWithPosition.make(PairWithPosition.make(Lit370, PairWithPosition.make(Lit384, PairWithPosition.make(Lit453, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2347076), "/tmp/runtime5309383982059515266.scm", 2347061), "/tmp/runtime5309383982059515266.scm", 2347036), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2347036), "/tmp/runtime5309383982059515266.scm", 2334748), "/tmp/runtime5309383982059515266.scm", 2326559), "/tmp/runtime5309383982059515266.scm", 2326554), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2326554), "/tmp/runtime5309383982059515266.scm", 2297885), "/tmp/runtime5309383982059515266.scm", 2297880), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2297880), "/tmp/runtime5309383982059515266.scm", 2293790), "/tmp/runtime5309383982059515266.scm", 2293782), PairWithPosition.make(Lit454, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2351126), "/tmp/runtime5309383982059515266.scm", 2293782), "/tmp/runtime5309383982059515266.scm", 2293772), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2293772), "/tmp/runtime5309383982059515266.scm", 2289682), "/tmp/runtime5309383982059515266.scm", 2289674), PairWithPosition.make(simpleSymbol69, PairWithPosition.make(pairWithPositionMake24, PairWithPosition.make(PairWithPosition.make(simpleSymbol70, PairWithPosition.make(PairWithPosition.make(simpleSymbol71, PairWithPosition.make(pairWithPositionMake25, PairWithPosition.make(PairWithPosition.make(simpleSymbol72, PairWithPosition.make(pairWithPositionMake26, PairWithPosition.make(PairWithPosition.make(simpleSymbol73, PairWithPosition.make(simpleSymbol74, PairWithPosition.make(PairWithPosition.make(simpleSymbol74, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2388011), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2388011), "/tmp/runtime5309383982059515266.scm", 2388000), "/tmp/runtime5309383982059515266.scm", 2387994), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2387994), "/tmp/runtime5309383982059515266.scm", 2375709), "/tmp/runtime5309383982059515266.scm", 2375704), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2375704), "/tmp/runtime5309383982059515266.scm", 2371614), "/tmp/runtime5309383982059515266.scm", 2371606), PairWithPosition.make(Lit454, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2392086), "/tmp/runtime5309383982059515266.scm", 2371606), "/tmp/runtime5309383982059515266.scm", 2371596), PairWithPosition.make(PairWithPosition.make(Lit445, PairWithPosition.make(PairWithPosition.make(Lit352, PairWithPosition.make(PairWithPosition.make(Lit450, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2400286), PairWithPosition.make(PairWithPosition.make(Lit353, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit384, PairWithPosition.make(PairWithPosition.make(Lit455, PairWithPosition.make(Lit450, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2404405), "/tmp/runtime5309383982059515266.scm", 2404398), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2404398), "/tmp/runtime5309383982059515266.scm", 2404382), PairWithPosition.make(PairWithPosition.make(Lit390, PairWithPosition.make(PairWithPosition.make(Lit456, PairWithPosition.make(Lit450, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2408498), "/tmp/runtime5309383982059515266.scm", 2408490), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2408490), "/tmp/runtime5309383982059515266.scm", 2408478), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2408478), "/tmp/runtime5309383982059515266.scm", 2404381), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(PairWithPosition.make(Lit399, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2416667), Pair.make(Pair.make(Lit348, Pair.make((SimpleSymbol) new SimpleSymbol("callInitialize").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 2416667), PairWithPosition.make(PairWithPosition.make(Lit457, PairWithPosition.make(PairWithPosition.make(Lit399, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2416696), PairWithPosition.make(Lit384, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2416703), "/tmp/runtime5309383982059515266.scm", 2416696), "/tmp/runtime5309383982059515266.scm", 2416689), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2416689), "/tmp/runtime5309383982059515266.scm", 2416666), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2416666), "/tmp/runtime5309383982059515266.scm", 2404381), "/tmp/runtime5309383982059515266.scm", 2404376), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2404376), "/tmp/runtime5309383982059515266.scm", 2400286), "/tmp/runtime5309383982059515266.scm", 2400278), PairWithPosition.make(Lit454, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2420758), "/tmp/runtime5309383982059515266.scm", 2400278), "/tmp/runtime5309383982059515266.scm", 2400268), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2400268), "/tmp/runtime5309383982059515266.scm", 2371596), "/tmp/runtime5309383982059515266.scm", 2363410), "/tmp/runtime5309383982059515266.scm", 2363402), PairWithPosition.make(Lit361, PairWithPosition.make(PairWithPosition.make(Lit91, Lit459, "/tmp/runtime5309383982059515266.scm", 2433042), PairWithPosition.make(PairWithPosition.make(Lit425, PairWithPosition.make(PairWithPosition.make(Lit430, PairWithPosition.make(Lit426, PairWithPosition.make(PairWithPosition.make((SimpleSymbol) new SimpleSymbol("map").readResolve(), PairWithPosition.make(Lit458, PairWithPosition.make(Lit459, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2445352), "/tmp/runtime5309383982059515266.scm", 2445337), "/tmp/runtime5309383982059515266.scm", 2445332), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2445332), "/tmp/runtime5309383982059515266.scm", 2441236), "/tmp/runtime5309383982059515266.scm", 2441229), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2441229), "/tmp/runtime5309383982059515266.scm", 2437132), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2437132), "/tmp/runtime5309383982059515266.scm", 2433042), "/tmp/runtime5309383982059515266.scm", 2433034), PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make((SimpleSymbol) new SimpleSymbol("gnu.expr.Language").readResolve(), Pair.make(Pair.make(Lit348, Pair.make((SimpleSymbol) new SimpleSymbol("setDefaults").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 2465803), PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make((SimpleSymbol) new SimpleSymbol("kawa.standard.Scheme").readResolve(), Pair.make(Pair.make(Lit348, Pair.make((SimpleSymbol) new SimpleSymbol("getInstance").readResolve(), LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 2465834), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2465833), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2465833), "/tmp/runtime5309383982059515266.scm", 2465802), PairWithPosition.make(Lit429, PairWithPosition.make(PairWithPosition.make((SimpleSymbol) new SimpleSymbol("invoke").readResolve(), PairWithPosition.make(PairWithPosition.make(Lit399, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2502675), PairWithPosition.make(PairWithPosition.make(Lit359, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("run").readResolve(), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2502683), "/tmp/runtime5309383982059515266.scm", 2502683), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2502682), "/tmp/runtime5309383982059515266.scm", 2502675), "/tmp/runtime5309383982059515266.scm", 2502667), PairWithPosition.make(PairWithPosition.make(Lit416, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("java.lang.Exception").readResolve(), PairWithPosition.make(PairWithPosition.make(Lit371, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit347, Pair.make(Lit416, Pair.make(Pair.make(Lit348, Pair.make(Lit402, LList.Empty)), LList.Empty)), "/tmp/runtime5309383982059515266.scm", 2510879), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2510878), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2510878), "/tmp/runtime5309383982059515266.scm", 2510860), PairWithPosition.make(PairWithPosition.make(Lit418, PairWithPosition.make(Lit416, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2514975), "/tmp/runtime5309383982059515266.scm", 2514956), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2514956), "/tmp/runtime5309383982059515266.scm", 2510860), "/tmp/runtime5309383982059515266.scm", 2506774), "/tmp/runtime5309383982059515266.scm", 2506763), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2506763), "/tmp/runtime5309383982059515266.scm", 2502667), "/tmp/runtime5309383982059515266.scm", 2498570), Lit386, PairWithPosition.make(PairWithPosition.make(Lit399, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2519066), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2519066), Lit370, PairWithPosition.make(PairWithPosition.make(Lit399, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2527278), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2527278), PairWithPosition.make(PairWithPosition.make(Lit460, PairWithPosition.make(Lit382, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2535451), "/tmp/runtime5309383982059515266.scm", 2535434), PairWithPosition.make(PairWithPosition.make(Lit429, PairWithPosition.make(PairWithPosition.make(Lit353, PairWithPosition.make(PairWithPosition.make(PairWithPosition.make(Lit464, PairWithPosition.make(PairWithPosition.make(Lit462, PairWithPosition.make(Lit387, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2547750), "/tmp/runtime5309383982059515266.scm", 2547741), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2547741), "/tmp/runtime5309383982059515266.scm", 2547729), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2547728), PairWithPosition.make(PairWithPosition.make(Lit360, PairWithPosition.make(PairWithPosition.make(Lit359, PairWithPosition.make(Lit461, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2568226), "/tmp/runtime5309383982059515266.scm", 2568226), PairWithPosition.make(PairWithPosition.make(Lit352, PairWithPosition.make(LList.Empty, PairWithPosition.make(null, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2568254), "/tmp/runtime5309383982059515266.scm", 2568251), "/tmp/runtime5309383982059515266.scm", 2568243), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2568243), "/tmp/runtime5309383982059515266.scm", 2568225), "/tmp/runtime5309383982059515266.scm", 2568205), PairWithPosition.make(PairWithPosition.make(Lit445, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("force").readResolve(), PairWithPosition.make(PairWithPosition.make(Lit462, PairWithPosition.make(Lit395, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2584614), "/tmp/runtime5309383982059515266.scm", 2584605), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2584605), "/tmp/runtime5309383982059515266.scm", 2584599), "/tmp/runtime5309383982059515266.scm", 2584589), PairWithPosition.make(PairWithPosition.make(Lit463, PairWithPosition.make(Lit464, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2588704), "/tmp/runtime5309383982059515266.scm", 2588685), PairWithPosition.make(PairWithPosition.make(Lit465, PairWithPosition.make(PairWithPosition.make(Lit462, PairWithPosition.make(Lit391, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2613293), "/tmp/runtime5309383982059515266.scm", 2613284), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2613284), "/tmp/runtime5309383982059515266.scm", 2613261), PairWithPosition.make(PairWithPosition.make(Lit466, PairWithPosition.make(Lit464, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2641950), "/tmp/runtime5309383982059515266.scm", 2641933), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2641933), "/tmp/runtime5309383982059515266.scm", 2613261), "/tmp/runtime5309383982059515266.scm", 2588685), "/tmp/runtime5309383982059515266.scm", 2584589), "/tmp/runtime5309383982059515266.scm", 2568205), "/tmp/runtime5309383982059515266.scm", 2547728), "/tmp/runtime5309383982059515266.scm", 2547723), PairWithPosition.make(PairWithPosition.make(Lit416, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.errors.YailRuntimeError").readResolve(), PairWithPosition.make(PairWithPosition.make(Lit418, PairWithPosition.make(Lit416, LList.Empty, "/tmp/runtime5309383982059515266.scm", 2654249), "/tmp/runtime5309383982059515266.scm", 2654230), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2654230), "/tmp/runtime5309383982059515266.scm", 2646038), "/tmp/runtime5309383982059515266.scm", 2646027), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2646027), "/tmp/runtime5309383982059515266.scm", 2547723), "/tmp/runtime5309383982059515266.scm", 2543626), LList.Empty, "/tmp/runtime5309383982059515266.scm", 2543626), "/tmp/runtime5309383982059515266.scm", 2535434)}, 0)}, 5);
        Lit89 = (SimpleSymbol) new SimpleSymbol("define-form-internal").readResolve();
        Lit88 = new SyntaxRules(new Object[]{Lit346}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\f\u000f\b", new Object[0], 2), "\u0001\u0001", "\u0011\u0018\u0004\t\u0003\t\u000b\u0018\f", new Object[]{Lit89, PairWithPosition.make(PairWithPosition.make(Lit359, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.ReplForm").readResolve(), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1228850), "/tmp/runtime5309383982059515266.scm", 1228850), PairWithPosition.make(Boolean.TRUE, PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1228904), "/tmp/runtime5309383982059515266.scm", 1228901), "/tmp/runtime5309383982059515266.scm", 1228849)}, 0)}, 2);
        Lit87 = (SimpleSymbol) new SimpleSymbol("define-repl-form").readResolve();
        Object[] objArr4 = {Lit346};
        SyntaxPattern syntaxPattern4 = new SyntaxPattern("\f\u0018\f\u0007\f\u000f\b", new Object[0], 2);
        SimpleSymbol simpleSymbol75 = Lit359;
        SimpleSymbol simpleSymbol76 = (SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.Form").readResolve();
        Lit16 = simpleSymbol76;
        Lit86 = new SyntaxRules(objArr4, new SyntaxRule[]{new SyntaxRule(syntaxPattern4, "\u0001\u0001", "\u0011\u0018\u0004\t\u0003\t\u000b\u0018\f", new Object[]{Lit89, PairWithPosition.make(PairWithPosition.make(simpleSymbol75, PairWithPosition.make(simpleSymbol76, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1200178), "/tmp/runtime5309383982059515266.scm", 1200178), PairWithPosition.make(Boolean.FALSE, PairWithPosition.make(Boolean.TRUE, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1200228), "/tmp/runtime5309383982059515266.scm", 1200225), "/tmp/runtime5309383982059515266.scm", 1200177)}, 0), new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\f\u000f\f\u0017\b", new Object[0], 3), "\u0001\u0001\u0001", "\u0011\u0018\u0004\t\u0003\t\u000b\u0011\u0018\f\u0011\u0018\u0014\b\u0013", new Object[]{Lit89, PairWithPosition.make(Lit359, PairWithPosition.make(Lit16, LList.Empty, "/tmp/runtime5309383982059515266.scm", 1208370), "/tmp/runtime5309383982059515266.scm", 1208370), Boolean.FALSE}, 0)}, 3);
        Lit85 = (SimpleSymbol) new SimpleSymbol("define-form").readResolve();
        Lit84 = new SyntaxRules(new Object[]{Lit346}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\r\u0007\u0000\b\b", new Object[0], 1), "\u0003", "\u0011\u0018\u0004\b\u0005\u0011\u0018\f\t\u0010\b\u0003", new Object[]{Lit218, Lit352}, 1)}, 1);
        Lit83 = (SimpleSymbol) new SimpleSymbol("or-delayed").readResolve();
        Lit82 = new SyntaxRules(new Object[]{Lit346}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\r\u0007\u0000\b\b", new Object[0], 1), "\u0003", "\u0011\u0018\u0004\b\u0005\u0011\u0018\f\t\u0010\b\u0003", new Object[]{Lit217, Lit352}, 1)}, 1);
        Lit81 = (SimpleSymbol) new SimpleSymbol("and-delayed").readResolve();
        Lit80 = new SyntaxRules(new Object[]{Lit346}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\f\u000f\b", new Object[0], 2), "\u0001\u0001", "\u0011\u0018\u0004\t\u0003\b\u000b", new Object[]{Lit386}, 0)}, 2);
        Lit79 = (SimpleSymbol) new SimpleSymbol("set-lexical!").readResolve();
        Lit78 = new SyntaxRules(new Object[]{Lit346}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\b", new Object[0], 1), "\u0001", "\u0011\u0018\u00049\u0011\u0018\f\t\u0003\u0018\u0014Á\u0011\u0018\u001c\u0091\u0011\u0018$\u0011\u0018,I\u0011\u00184\b\u0011\u0018<\b\u0003\u0018D\u0018L\b\u0003", new Object[]{Lit349, Lit403, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("<java.lang.Package>").readResolve(), LList.Empty, "/tmp/runtime5309383982059515266.scm", 1052702), Lit177, Lit426, "The variable ", Lit200, Lit348, PairWithPosition.make(" is not bound in the current context", LList.Empty, "/tmp/runtime5309383982059515266.scm", 1064986), PairWithPosition.make("Unbound Variable", LList.Empty, "/tmp/runtime5309383982059515266.scm", 1069067)}, 0)}, 1);
        Lit77 = (SimpleSymbol) new SimpleSymbol("lexical-value").readResolve();
        Lit76 = new SyntaxRules(new Object[]{Lit346}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\f\u000f\b", new Object[0], 2), "\u0001\u0001", "\u0011\u0018\u0004)\u0011\u0018\f\b\u0003\b\u000b", new Object[]{Lit128, Lit359}, 0)}, 2);
        Lit75 = (SimpleSymbol) new SimpleSymbol("set-var!").readResolve();
        Lit74 = new SyntaxRules(new Object[]{Lit346}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\b", new Object[0], 1), "\u0001", "\u0011\u0018\u0004)\u0011\u0018\f\b\u0003\u0018\u0014", new Object[]{Lit129, Lit359, PairWithPosition.make(Lit461, LList.Empty, "/tmp/runtime5309383982059515266.scm", 987199)}, 0)}, 1);
        Lit73 = (SimpleSymbol) new SimpleSymbol("get-var").readResolve();
        Lit72 = (SimpleSymbol) new SimpleSymbol("set-and-coerce-property-and-check!").readResolve();
        Lit71 = (SimpleSymbol) new SimpleSymbol("get-property-and-check").readResolve();
        Lit70 = (SimpleSymbol) new SimpleSymbol("coerce-to-component-and-verify").readResolve();
        Lit69 = (SimpleSymbol) new SimpleSymbol("get-property").readResolve();
        Lit68 = (SimpleSymbol) new SimpleSymbol("set-and-coerce-property!").readResolve();
        Lit67 = (SimpleSymbol) new SimpleSymbol("lookup-component").readResolve();
        Lit66 = new SyntaxRules(new Object[]{Lit346}, new SyntaxRule[]{new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\b", new Object[0], 1), "\u0001", "\u0011\u0018\u0004\b\u0011\u0018\f\b\u0003", new Object[]{Lit125, Lit359}, 0)}, 1);
        Lit65 = (SimpleSymbol) new SimpleSymbol("get-component").readResolve();
        Lit64 = (SimpleSymbol) new SimpleSymbol("clear-init-thunks").readResolve();
        Lit63 = (SimpleSymbol) new SimpleSymbol("get-init-thunk").readResolve();
        Lit62 = (SimpleSymbol) new SimpleSymbol("add-init-thunk").readResolve();
        Lit61 = (SimpleSymbol) new SimpleSymbol("call-Initialize-of-components").readResolve();
        Lit60 = (SimpleSymbol) new SimpleSymbol("add-component-within-repl").readResolve();
        Object[] objArr5 = {Lit346};
        SyntaxPattern syntaxPattern5 = new SyntaxPattern("\f\u0018\f\u0007\f\u000f\f\u0017\b", new Object[0], 3);
        SimpleSymbol simpleSymbol77 = (SimpleSymbol) new SimpleSymbol("gen-simple-component-type").readResolve();
        Lit55 = simpleSymbol77;
        Lit59 = new SyntaxRules(objArr5, new SyntaxRule[]{new SyntaxRule(syntaxPattern5, "\u0001\u0001\u0001", "\u0011\u0018\u0004\u0081\u0011\u0018\f\t\u0013\u0011\u0018\u0014)\u0011\u0018\u001c\b\u000b\u0018$\b\u0011\u0018,\u0011\u00184¹\u0011\u0018<)\u0011\u0018D\b\u0003)\u0011\u0018\u001c\b\u000b)\u0011\u0018D\b\u0013\u0018L\b\u0011\u0018T)\u0011\u0018D\b\u0003)\u0011\u0018\u001c\b\u000b)\u0011\u0018D\b\u0013\u0018\\", new Object[]{Lit354, Lit361, Lit364, simpleSymbol77, PairWithPosition.make(null, LList.Empty, "/tmp/runtime5309383982059515266.scm", 241741), Lit349, Lit358, Lit60, Lit359, PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5309383982059515266.scm", 262183), Lit467, PairWithPosition.make(Boolean.FALSE, LList.Empty, "/tmp/runtime5309383982059515266.scm", 278559)}, 0), new SyntaxRule(new SyntaxPattern("\f\u0018\f\u0007\f\u000f\f\u0017\r\u001f\u0018\b\b", new Object[0], 4), "\u0001\u0001\u0001\u0003", "\u0011\u0018\u0004\u0081\u0011\u0018\f\t\u0013\u0011\u0018\u0014)\u0011\u0018\u001c\b\u000b\u0018$\b\u0011\u0018,\u0011\u00184ñ\u0011\u0018<)\u0011\u0018D\b\u0003)\u0011\u0018\u001c\b\u000b)\u0011\u0018D\b\u0013\b\u0011\u0018L\t\u0010\b\u001d\u001b\b\u0011\u0018T)\u0011\u0018D\b\u0003)\u0011\u0018\u001c\b\u000b)\u0011\u0018D\b\u0013\b\u0011\u0018L\t\u0010\b\u001d\u001b", new Object[]{Lit354, Lit361, Lit364, Lit55, PairWithPosition.make(null, LList.Empty, "/tmp/runtime5309383982059515266.scm", 290893), Lit349, Lit358, Lit60, Lit359, Lit352, Lit467}, 1)}, 4);
        Lit58 = (SimpleSymbol) new SimpleSymbol("add-component").readResolve();
        Lit57 = new SyntaxTemplate("\u0001\u0001", "\u000b", new Object[0], 0);
        Lit56 = new SyntaxPattern("\f\u0007\f\u000f\b", new Object[0], 2);
        Lit54 = (SimpleSymbol) new SimpleSymbol("android-log").readResolve();
        Lit53 = (SimpleSymbol) new SimpleSymbol("possible-component").readResolve();
        Lit52 = (SimpleSymbol) new SimpleSymbol("post").readResolve();
        Lit51 = (SimpleSymbol) new SimpleSymbol("getDhcpInfo").readResolve();
        Lit50 = IntNum.make(9999);
        Lit49 = IntNum.make(4);
        Lit48 = IntNum.make(3);
        Lit47 = IntNum.make(16);
        Lit46 = IntNum.make(24);
        Lit44 = IntNum.make(8);
        Lit43 = IntNum.make(255);
        Lit42 = (SimpleSymbol) new SimpleSymbol("setValueForKeyPath").readResolve();
        Lit40 = (SimpleSymbol) new SimpleSymbol("*list*").readResolve();
        Lit39 = DFloNum.make(1.0E18d);
        Lit38 = Char.make(57343);
        Lit37 = Char.make(55296);
        Lit36 = Char.make(57343);
        Lit35 = Char.make(55296);
        Lit34 = IntNum.make(45);
        Lit33 = IntNum.make(-1);
        Lit32 = IntNum.make(90);
        Lit31 = IntNum.make(360);
        Lit30 = DFloNum.make(6.2831853d);
        Lit29 = DFloNum.make(6.2831853d);
        Lit28 = IntNum.make(180);
        Lit27 = DFloNum.make(3.14159265d);
        Lit26 = IntNum.make(30);
        Lit25 = IntNum.make(2);
        Lit23 = IntNum.make(1);
        Lit22 = (SimpleSymbol) new SimpleSymbol("toYailDictionary").readResolve();
        Lit21 = DFloNum.make(Double.NEGATIVE_INFINITY);
        Lit20 = DFloNum.make(Double.POSITIVE_INFINITY);
        Lit19 = DFloNum.make(Double.NEGATIVE_INFINITY);
        Lit18 = DFloNum.make(Double.POSITIVE_INFINITY);
        Lit17 = (SimpleSymbol) new SimpleSymbol("toUnderlyingValue").readResolve();
        Lit15 = (SimpleSymbol) new SimpleSymbol("Screen").readResolve();
        Lit14 = (SimpleSymbol) new SimpleSymbol("any").readResolve();
        Lit13 = (SimpleSymbol) new SimpleSymbol("dictionary").readResolve();
        Lit12 = (SimpleSymbol) new SimpleSymbol("key").readResolve();
        Lit11 = (SimpleSymbol) new SimpleSymbol("pair").readResolve();
        Lit10 = (SimpleSymbol) new SimpleSymbol("component").readResolve();
        Lit9 = (SimpleSymbol) new SimpleSymbol("InstantInTime").readResolve();
        Lit6 = (SimpleSymbol) new SimpleSymbol(PropertyTypeConstants.PROPERTY_TYPE_TEXT).readResolve();
        Lit5 = (SimpleSymbol) new SimpleSymbol("number").readResolve();
        Lit4 = Object.class;
        Lit3 = (SimpleSymbol) new SimpleSymbol("remove").readResolve();
        Lit2 = PairWithPosition.make((SimpleSymbol) new SimpleSymbol("non-coercible").readResolve(), LList.Empty, "/tmp/runtime5309383982059515266.scm", 4177952);
        AssetFetcher = AssetFetcher.class;
        errorMessages = ErrorMessages.class;
        JavaMap = Map.class;
        JavaIterator = Iterator.class;
        JavaCollection = Collection.class;
        YailNumberToString = YailNumberToString.class;
        YailDictionary = YailDictionary.class;
        YailList = YailList.class;
        JavaStringUtils = JavaStringUtils.class;
        YailRuntimeError = YailRuntimeError.class;
        StopBlocksExecution = StopBlocksExecution.class;
        PermissionException = PermissionException.class;
        CsvUtil = CsvUtil.class;
        ContinuationUtil = ContinuationUtil.class;
        Pattern = Pattern.class;
        String = String.class;
        Short = Short.class;
        Long = Long.class;
        KawaEnvironment = Environment.class;
        Integer = Integer.class;
        Float = Float.class;
        Double = Double.class;
        TypeUtil = TypeUtil.class;
        SimpleForm = ClassType.make("com.google.appinventor.components.runtime.Form");
        $instance = new runtime();
        loc$possible$Mncomponent = ThreadLocation.getInstance(Lit53, null);
        loc$component = ThreadLocation.getInstance(Lit10, null);
        runtime runtimeVar = $instance;
        android$Mnlog = new ModuleMethod(runtimeVar, 15, Lit54, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        simple$Mncomponent$Mnpackage$Mnname = "com.google.appinventor.components.runtime";
        SimpleSymbol simpleSymbol78 = Lit55;
        ModuleMethod moduleMethod = new ModuleMethod(runtimeVar, 16, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:40");
        gen$Mnsimple$Mncomponent$Mntype = Macro.make(simpleSymbol78, moduleMethod, $instance);
        add$Mncomponent = Macro.make(Lit58, Lit59, $instance);
        add$Mncomponent$Mnwithin$Mnrepl = new ModuleMethod(runtimeVar, 17, Lit60, 16388);
        call$MnInitialize$Mnof$Mncomponents = new ModuleMethod(runtimeVar, 18, Lit61, -4096);
        add$Mninit$Mnthunk = new ModuleMethod(runtimeVar, 19, Lit62, 8194);
        get$Mninit$Mnthunk = new ModuleMethod(runtimeVar, 20, Lit63, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        clear$Mninit$Mnthunks = new ModuleMethod(runtimeVar, 21, Lit64, 0);
        get$Mncomponent = Macro.make(Lit65, Lit66, $instance);
        lookup$Mncomponent = new ModuleMethod(runtimeVar, 22, Lit67, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        set$Mnand$Mncoerce$Mnproperty$Ex = new ModuleMethod(runtimeVar, 23, Lit68, 16388);
        get$Mnproperty = new ModuleMethod(runtimeVar, 24, Lit69, 8194);
        coerce$Mnto$Mncomponent$Mnand$Mnverify = new ModuleMethod(runtimeVar, 25, Lit70, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        get$Mnproperty$Mnand$Mncheck = new ModuleMethod(runtimeVar, 26, Lit71, 12291);
        set$Mnand$Mncoerce$Mnproperty$Mnand$Mncheck$Ex = new ModuleMethod(runtimeVar, 27, Lit72, 20485);
        get$Mnvar = Macro.make(Lit73, Lit74, $instance);
        set$Mnvar$Ex = Macro.make(Lit75, Lit76, $instance);
        lexical$Mnvalue = Macro.make(Lit77, Lit78, $instance);
        set$Mnlexical$Ex = Macro.make(Lit79, Lit80, $instance);
        and$Mndelayed = Macro.make(Lit81, Lit82, $instance);
        or$Mndelayed = Macro.make(Lit83, Lit84, $instance);
        define$Mnform = Macro.make(Lit85, Lit86, $instance);
        define$Mnrepl$Mnform = Macro.make(Lit87, Lit88, $instance);
        define$Mnform$Mninternal = Macro.make(Lit89, Lit90, $instance);
        symbol$Mnappend = new ModuleMethod(runtimeVar, 28, Lit91, -4096);
        SimpleSymbol simpleSymbol79 = Lit92;
        ModuleMethod moduleMethod2 = new ModuleMethod(runtimeVar, 29, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod2.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:662");
        gen$Mnevent$Mnname = Macro.make(simpleSymbol79, moduleMethod2, $instance);
        SimpleSymbol simpleSymbol80 = Lit95;
        ModuleMethod moduleMethod3 = new ModuleMethod(runtimeVar, 30, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod3.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:670");
        gen$Mngeneric$Mnevent$Mnname = Macro.make(simpleSymbol80, moduleMethod3, $instance);
        define$Mnevent$Mnhelper = Macro.make(Lit98, Lit99, $instance);
        $Stlist$Mnfor$Mnruntime$St = Macro.make(Lit100, Lit101, $instance);
        SimpleSymbol simpleSymbol81 = Lit102;
        ModuleMethod moduleMethod4 = new ModuleMethod(runtimeVar, 31, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod4.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:726");
        define$Mnevent = Macro.make(simpleSymbol81, moduleMethod4, $instance);
        SimpleSymbol simpleSymbol82 = Lit111;
        ModuleMethod moduleMethod5 = new ModuleMethod(runtimeVar, 32, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod5.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:744");
        define$Mngeneric$Mnevent = Macro.make(simpleSymbol82, moduleMethod5, $instance);
        def = Macro.make(Lit120, Lit121, $instance);
        do$Mnafter$Mnform$Mncreation = Macro.make(Lit122, Lit123, $instance);
        add$Mnto$Mncurrent$Mnform$Mnenvironment = new ModuleMethod(runtimeVar, 33, Lit124, 8194);
        lookup$Mnin$Mncurrent$Mnform$Mnenvironment = new ModuleMethod(runtimeVar, 34, Lit125, 8193);
        delete$Mnfrom$Mncurrent$Mnform$Mnenvironment = new ModuleMethod(runtimeVar, 36, Lit126, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        rename$Mnin$Mncurrent$Mnform$Mnenvironment = new ModuleMethod(runtimeVar, 37, Lit127, 8194);
        add$Mnglobal$Mnvar$Mnto$Mncurrent$Mnform$Mnenvironment = new ModuleMethod(runtimeVar, 38, Lit128, 8194);
        lookup$Mnglobal$Mnvar$Mnin$Mncurrent$Mnform$Mnenvironment = new ModuleMethod(runtimeVar, 39, Lit129, 8193);
        reset$Mncurrent$Mnform$Mnenvironment = new ModuleMethod(runtimeVar, 41, Lit130, 0);
        foreach = Macro.makeNonHygienic(Lit131, new ModuleMethod(runtimeVar, 42, null, 12291), $instance);
        $Styail$Mnbreak$St = new ModuleMethod(runtimeVar, 43, Lit139, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        forrange = Macro.makeNonHygienic(Lit140, new ModuleMethod(runtimeVar, 44, null, 20485), $instance);
        f2051while = Macro.makeNonHygienic(Lit146, new ModuleMethod(runtimeVar, 45, null, -4094), $instance);
        foreach$Mnwith$Mnbreak = Macro.make(Lit158, Lit159, $instance);
        forrange$Mnwith$Mnbreak = Macro.make(Lit160, Lit161, $instance);
        while$Mnwith$Mnbreak = Macro.make(Lit162, Lit163, $instance);
        call$Mncomponent$Mnmethod = new ModuleMethod(runtimeVar, 46, Lit164, 16388);
        call$Mncomponent$Mnmethod$Mnwith$Mncontinuation = new ModuleMethod(runtimeVar, 47, Lit165, 20485);
        call$Mncomponent$Mnmethod$Mnwith$Mnblocking$Mncontinuation = new ModuleMethod(runtimeVar, 48, Lit166, 16388);
        call$Mncomponent$Mntype$Mnmethod = new ModuleMethod(runtimeVar, 49, Lit167, 20485);
        call$Mncomponent$Mntype$Mnmethod$Mnwith$Mncontinuation = new ModuleMethod(runtimeVar, 50, Lit168, 20485);
        call$Mncomponent$Mntype$Mnmethod$Mnwith$Mnblocking$Mncontinuation = new ModuleMethod(runtimeVar, 51, Lit169, 16388);
        call$Mnyail$Mnprimitive = new ModuleMethod(runtimeVar, 52, Lit170, 16388);
        sanitize$Mncomponent$Mndata = new ModuleMethod(runtimeVar, 53, Lit171, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        sanitize$Mnreturn$Mnvalue = new ModuleMethod(runtimeVar, 54, Lit172, 12291);
        java$Mncollection$Mn$Gryail$Mnlist = new ModuleMethod(runtimeVar, 55, Lit173, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        java$Mncollection$Mn$Grkawa$Mnlist = new ModuleMethod(runtimeVar, 56, Lit174, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        java$Mnmap$Mn$Gryail$Mndictionary = new ModuleMethod(runtimeVar, 57, Lit175, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        sanitize$Mnatomic = new ModuleMethod(runtimeVar, 58, Lit176, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        signal$Mnruntime$Mnerror = new ModuleMethod(runtimeVar, 59, Lit177, 8194);
        signal$Mnruntime$Mnform$Mnerror = new ModuleMethod(runtimeVar, 60, Lit178, 12291);
        yail$Mnnot = new ModuleMethod(runtimeVar, 61, Lit179, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        call$Mnwith$Mncoerced$Mnargs = new ModuleMethod(runtimeVar, 62, Lit180, 16388);
        $Pcset$Mnand$Mncoerce$Mnproperty$Ex = new ModuleMethod(runtimeVar, 63, Lit181, 16388);
        $Pcset$Mnsubform$Mnlayout$Mnproperty$Ex = new ModuleMethod(runtimeVar, 64, Lit182, 12291);
        generate$Mnruntime$Mntype$Mnerror = new ModuleMethod(runtimeVar, 65, Lit183, 8194);
        show$Mnarglist$Mnno$Mnparens = new ModuleMethod(runtimeVar, 66, Lit184, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        coerce$Mnargs = new ModuleMethod(runtimeVar, 67, Lit185, 12291);
        coerce$Mnarg = new ModuleMethod(runtimeVar, 68, Lit186, 8194);
        enum$Mntype$Qu = new ModuleMethod(runtimeVar, 69, Lit187, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        enum$Qu = new ModuleMethod(runtimeVar, 70, Lit188, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        coerce$Mnto$Mnenum = new ModuleMethod(runtimeVar, 71, Lit189, 8194);
        coerce$Mnto$Mntext = new ModuleMethod(runtimeVar, 72, Lit190, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        coerce$Mnto$Mninstant = new ModuleMethod(runtimeVar, 73, Lit191, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        coerce$Mnto$Mncomponent = new ModuleMethod(runtimeVar, 74, Lit192, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        coerce$Mnto$Mncomponent$Mnof$Mntype = new ModuleMethod(runtimeVar, 75, Lit193, 8194);
        type$Mn$Grclass = new ModuleMethod(runtimeVar, 76, Lit194, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        coerce$Mnto$Mnnumber = new ModuleMethod(runtimeVar, 77, Lit195, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        coerce$Mnto$Mnkey = new ModuleMethod(runtimeVar, 78, Lit196, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        use$Mnjson$Mnformat = Macro.make(Lit197, Lit198, $instance);
        coerce$Mnto$Mnstring = new ModuleMethod(runtimeVar, 79, Lit199, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        ModuleMethod moduleMethod6 = new ModuleMethod(runtimeVar, 80, Lit200, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod6.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:1562");
        get$Mndisplay$Mnrepresentation = moduleMethod6;
        ModuleMethod moduleMethod7 = new ModuleMethod(runtimeVar, 81, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod7.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:1572");
        lambda$Fn8 = moduleMethod7;
        ModuleMethod moduleMethod8 = new ModuleMethod(runtimeVar, 82, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod8.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:1595");
        lambda$Fn11 = moduleMethod8;
        join$Mnstrings = new ModuleMethod(runtimeVar, 83, Lit201, 8194);
        string$Mnreplace = new ModuleMethod(runtimeVar, 84, Lit202, 8194);
        coerce$Mnto$Mnyail$Mnlist = new ModuleMethod(runtimeVar, 85, Lit203, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        coerce$Mnto$Mnpair = new ModuleMethod(runtimeVar, 86, Lit204, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        coerce$Mnto$Mndictionary = new ModuleMethod(runtimeVar, 87, Lit205, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        coerce$Mnto$Mnboolean = new ModuleMethod(runtimeVar, 88, Lit206, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        is$Mncoercible$Qu = new ModuleMethod(runtimeVar, 89, Lit207, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        all$Mncoercible$Qu = new ModuleMethod(runtimeVar, 90, Lit208, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        boolean$Mn$Grstring = new ModuleMethod(runtimeVar, 91, Lit209, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        padded$Mnstring$Mn$Grnumber = new ModuleMethod(runtimeVar, 92, Lit210, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        $Stformat$Mninexact$St = new ModuleMethod(runtimeVar, 93, Lit211, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        appinventor$Mnnumber$Mn$Grstring = new ModuleMethod(runtimeVar, 94, Lit212, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnequal$Qu = new ModuleMethod(runtimeVar, 95, Lit213, 8194);
        yail$Mnatomic$Mnequal$Qu = new ModuleMethod(runtimeVar, 96, Lit214, 8194);
        as$Mnnumber = new ModuleMethod(runtimeVar, 97, Lit215, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnnot$Mnequal$Qu = new ModuleMethod(runtimeVar, 98, Lit216, 8194);
        process$Mnand$Mndelayed = new ModuleMethod(runtimeVar, 99, Lit217, -4096);
        process$Mnor$Mndelayed = new ModuleMethod(runtimeVar, 100, Lit218, -4096);
        yail$Mnfloor = new ModuleMethod(runtimeVar, 101, Lit219, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnceiling = new ModuleMethod(runtimeVar, 102, Lit220, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnround = new ModuleMethod(runtimeVar, 103, Lit221, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        random$Mnset$Mnseed = new ModuleMethod(runtimeVar, 104, Lit222, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        random$Mnfraction = new ModuleMethod(runtimeVar, 105, Lit223, 0);
        random$Mninteger = new ModuleMethod(runtimeVar, 106, Lit224, 8194);
        ModuleMethod moduleMethod9 = new ModuleMethod(runtimeVar, 107, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        moduleMethod9.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:1900");
        lambda$Fn15 = moduleMethod9;
        yail$Mndivide = new ModuleMethod(runtimeVar, 108, Lit225, 8194);
        degrees$Mn$Grradians$Mninternal = new ModuleMethod(runtimeVar, 109, Lit226, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        radians$Mn$Grdegrees$Mninternal = new ModuleMethod(runtimeVar, 110, Lit227, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        degrees$Mn$Grradians = new ModuleMethod(runtimeVar, 111, Lit228, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        radians$Mn$Grdegrees = new ModuleMethod(runtimeVar, 112, Lit229, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        sin$Mndegrees = new ModuleMethod(runtimeVar, 113, Lit230, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        cos$Mndegrees = new ModuleMethod(runtimeVar, 114, Lit231, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        tan$Mndegrees = new ModuleMethod(runtimeVar, 115, Lit232, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        asin$Mndegrees = new ModuleMethod(runtimeVar, 116, Lit233, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        acos$Mndegrees = new ModuleMethod(runtimeVar, 117, Lit234, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        atan$Mndegrees = new ModuleMethod(runtimeVar, 118, Lit235, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        atan2$Mndegrees = new ModuleMethod(runtimeVar, 119, Lit236, 8194);
        string$Mnto$Mnupper$Mncase = new ModuleMethod(runtimeVar, 120, Lit237, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        string$Mnto$Mnlower$Mncase = new ModuleMethod(runtimeVar, 121, Lit238, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        unicode$Mnstring$Mn$Grlist = new ModuleMethod(runtimeVar, 122, Lit239, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        string$Mnreverse = new ModuleMethod(runtimeVar, 123, Lit240, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        format$Mnas$Mndecimal = new ModuleMethod(runtimeVar, 124, Lit241, 8194);
        is$Mnnumber$Qu = new ModuleMethod(runtimeVar, 125, Lit242, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        is$Mnbase10$Qu = new ModuleMethod(runtimeVar, 126, Lit243, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        is$Mnhexadecimal$Qu = new ModuleMethod(runtimeVar, WorkQueueKt.MASK, Lit244, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        is$Mnbinary$Qu = new ModuleMethod(runtimeVar, 128, Lit245, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        math$Mnconvert$Mndec$Mnhex = new ModuleMethod(runtimeVar, 129, Lit246, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        math$Mnconvert$Mnhex$Mndec = new ModuleMethod(runtimeVar, 130, Lit247, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        math$Mnconvert$Mnbin$Mndec = new ModuleMethod(runtimeVar, 131, Lit248, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        math$Mnconvert$Mndec$Mnbin = new ModuleMethod(runtimeVar, 132, Lit249, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        patched$Mnnumber$Mn$Grstring$Mnbinary = new ModuleMethod(runtimeVar, 133, Lit250, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        alternate$Mnnumber$Mn$Grstring$Mnbinary = new ModuleMethod(runtimeVar, 134, Lit251, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        internal$Mnbinary$Mnconvert = new ModuleMethod(runtimeVar, 135, Lit252, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Qu = new ModuleMethod(runtimeVar, 136, Lit253, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mncandidate$Qu = new ModuleMethod(runtimeVar, 137, Lit254, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mncontents = new ModuleMethod(runtimeVar, 138, Lit255, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        set$Mnyail$Mnlist$Mncontents$Ex = new ModuleMethod(runtimeVar, 139, Lit256, 8194);
        insert$Mnyail$Mnlist$Mnheader = new ModuleMethod(runtimeVar, 140, Lit257, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        kawa$Mnlist$Mn$Gryail$Mnlist = new ModuleMethod(runtimeVar, 141, Lit258, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mn$Grkawa$Mnlist = new ModuleMethod(runtimeVar, 142, Lit259, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mnempty$Qu = new ModuleMethod(runtimeVar, 143, Lit260, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        make$Mnyail$Mnlist = new ModuleMethod(runtimeVar, 144, Lit261, -4096);
        yail$Mnlist$Mncopy = new ModuleMethod(runtimeVar, 145, Lit262, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mnreverse = new ModuleMethod(runtimeVar, 146, Lit263, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mnto$Mncsv$Mntable = new ModuleMethod(runtimeVar, 147, Lit264, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mnto$Mncsv$Mnrow = new ModuleMethod(runtimeVar, 148, Lit265, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        convert$Mnto$Mnstrings$Mnfor$Mncsv = new ModuleMethod(runtimeVar, 149, Lit266, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mnfrom$Mncsv$Mntable = new ModuleMethod(runtimeVar, 150, Lit267, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mnfrom$Mncsv$Mnrow = new ModuleMethod(runtimeVar, 151, Lit268, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mnlength = new ModuleMethod(runtimeVar, 152, Lit269, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mnindex = new ModuleMethod(runtimeVar, 153, Lit270, 8194);
        yail$Mnlist$Mnget$Mnitem = new ModuleMethod(runtimeVar, 154, Lit271, 8194);
        yail$Mnlist$Mnset$Mnitem$Ex = new ModuleMethod(runtimeVar, 155, Lit272, 12291);
        yail$Mnlist$Mnremove$Mnitem$Ex = new ModuleMethod(runtimeVar, 156, Lit273, 8194);
        yail$Mnlist$Mninsert$Mnitem$Ex = new ModuleMethod(runtimeVar, 157, Lit274, 12291);
        yail$Mnlist$Mnappend$Ex = new ModuleMethod(runtimeVar, 158, Lit275, 8194);
        yail$Mnlist$Mnadd$Mnto$Mnlist$Ex = new ModuleMethod(runtimeVar, 159, Lit276, -4095);
        yail$Mnlist$Mnmember$Qu = new ModuleMethod(runtimeVar, ComponentConstants.TEXTBOX_PREFERRED_WIDTH, Lit277, 8194);
        yail$Mnlist$Mnpick$Mnrandom = new ModuleMethod(runtimeVar, 161, Lit278, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnfor$Mneach = new ModuleMethod(runtimeVar, 162, Lit279, 8194);
        yail$Mnfor$Mnrange = new ModuleMethod(runtimeVar, 163, Lit280, 16388);
        yail$Mnfor$Mnrange$Mnwith$Mnnumeric$Mnchecked$Mnargs = new ModuleMethod(runtimeVar, 164, Lit281, 16388);
        yail$Mnnumber$Mnrange = new ModuleMethod(runtimeVar, 165, Lit282, 8194);
        yail$Mnalist$Mnlookup = new ModuleMethod(runtimeVar, 166, Lit283, 12291);
        pair$Mnok$Qu = new ModuleMethod(runtimeVar, 167, Lit284, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mnlist$Mnjoin$Mnwith$Mnseparator = new ModuleMethod(runtimeVar, 168, Lit285, 8194);
        make$Mnyail$Mndictionary = new ModuleMethod(runtimeVar, 169, Lit286, -4096);
        make$Mndictionary$Mnpair = new ModuleMethod(runtimeVar, 170, Lit287, 8194);
        yail$Mndictionary$Mnset$Mnpair = new ModuleMethod(runtimeVar, 171, Lit288, 12291);
        yail$Mndictionary$Mndelete$Mnpair = new ModuleMethod(runtimeVar, 172, Lit289, 8194);
        yail$Mndictionary$Mnlookup = new ModuleMethod(runtimeVar, 173, Lit290, 12291);
        yail$Mndictionary$Mnrecursive$Mnlookup = new ModuleMethod(runtimeVar, 174, Lit291, 12291);
        yail$Mndictionary$Mnwalk = new ModuleMethod(runtimeVar, 175, Lit292, 8194);
        yail$Mndictionary$Mnrecursive$Mnset = new ModuleMethod(runtimeVar, 176, Lit293, 12291);
        yail$Mndictionary$Mnget$Mnkeys = new ModuleMethod(runtimeVar, 177, Lit294, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mndictionary$Mnget$Mnvalues = new ModuleMethod(runtimeVar, 178, Lit295, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mndictionary$Mnis$Mnkey$Mnin = new ModuleMethod(runtimeVar, 179, Lit296, 8194);
        yail$Mndictionary$Mnlength = new ModuleMethod(runtimeVar, 180, Lit297, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mndictionary$Mnalist$Mnto$Mndict = new ModuleMethod(runtimeVar, 181, Lit298, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mndictionary$Mndict$Mnto$Mnalist = new ModuleMethod(runtimeVar, 182, Lit299, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mndictionary$Mncopy = new ModuleMethod(runtimeVar, 183, Lit300, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        yail$Mndictionary$Mncombine$Mndicts = new ModuleMethod(runtimeVar, 184, Lit301, 8194);
        yail$Mndictionary$Qu = new ModuleMethod(runtimeVar, 185, Lit302, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        make$Mndisjunct = new ModuleMethod(runtimeVar, 186, Lit303, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        array$Mn$Grlist = new ModuleMethod(runtimeVar, 187, Lit304, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        string$Mnstarts$Mnat = new ModuleMethod(runtimeVar, 188, Lit305, 8194);
        string$Mncontains = new ModuleMethod(runtimeVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_DIALOG_FLAG, Lit306, 8194);
        string$Mncontains$Mnany = new ModuleMethod(runtimeVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SEEK, Lit307, 8194);
        string$Mncontains$Mnall = new ModuleMethod(runtimeVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PLAY, Lit308, 8194);
        string$Mnsplit$Mnat$Mnfirst = new ModuleMethod(runtimeVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE, Lit309, 8194);
        string$Mnsplit$Mnat$Mnfirst$Mnof$Mnany = new ModuleMethod(runtimeVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_STOP, Lit310, 8194);
        string$Mnsplit = new ModuleMethod(runtimeVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SOURCE, Lit311, 8194);
        string$Mnsplit$Mnat$Mnany = new ModuleMethod(runtimeVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN, Lit312, 8194);
        string$Mnsplit$Mnat$Mnspaces = new ModuleMethod(runtimeVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_DURATION, Lit313, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        string$Mnsubstring = new ModuleMethod(runtimeVar, 197, Lit314, 12291);
        string$Mntrim = new ModuleMethod(runtimeVar, 198, Lit315, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        string$Mnreplace$Mnall = new ModuleMethod(runtimeVar, 199, Lit316, 12291);
        string$Mnempty$Qu = new ModuleMethod(runtimeVar, 200, Lit317, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        text$Mndeobfuscate = new ModuleMethod(runtimeVar, ErrorMessages.ERROR_CAMERA_NO_IMAGE_RETURNED, Lit318, 8194);
        string$Mnreplace$Mnmappings$Mndictionary = new ModuleMethod(runtimeVar, ErrorMessages.ERROR_NO_CAMERA_PERMISSION, Lit319, 8194);
        string$Mnreplace$Mnmappings$Mnlongest$Mnstring = new ModuleMethod(runtimeVar, 203, Lit320, 8194);
        string$Mnreplace$Mnmappings$Mnearliest$Mnoccurrence = new ModuleMethod(runtimeVar, 204, Lit321, 8194);
        make$Mnexact$Mnyail$Mninteger = new ModuleMethod(runtimeVar, 205, Lit322, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        make$Mncolor = new ModuleMethod(runtimeVar, 206, Lit323, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        split$Mncolor = new ModuleMethod(runtimeVar, 207, Lit324, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        close$Mnscreen = new ModuleMethod(runtimeVar, 208, Lit325, 0);
        close$Mnapplication = new ModuleMethod(runtimeVar, 209, Lit326, 0);
        open$Mnanother$Mnscreen = new ModuleMethod(runtimeVar, 210, Lit327, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        open$Mnanother$Mnscreen$Mnwith$Mnstart$Mnvalue = new ModuleMethod(runtimeVar, 211, Lit328, 8194);
        get$Mnstart$Mnvalue = new ModuleMethod(runtimeVar, 212, Lit329, 0);
        close$Mnscreen$Mnwith$Mnvalue = new ModuleMethod(runtimeVar, YaVersion.YOUNG_ANDROID_VERSION, Lit330, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        get$Mnplain$Mnstart$Mntext = new ModuleMethod(runtimeVar, 214, Lit331, 0);
        close$Mnscreen$Mnwith$Mnplain$Mntext = new ModuleMethod(runtimeVar, 215, Lit332, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        get$Mnserver$Mnaddress$Mnfrom$Mnwifi = new ModuleMethod(runtimeVar, 216, Lit333, 0);
        process$Mnrepl$Mninput = Macro.make(Lit334, Lit335, $instance);
        in$Mnui = new ModuleMethod(runtimeVar, 217, Lit336, 8194);
        send$Mnto$Mnblock = new ModuleMethod(runtimeVar, 218, Lit337, 8194);
        clear$Mncurrent$Mnform = new ModuleMethod(runtimeVar, 219, Lit338, 0);
        set$Mnform$Mnname = new ModuleMethod(runtimeVar, 220, Lit339, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        remove$Mncomponent = new ModuleMethod(runtimeVar, 221, Lit340, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        rename$Mncomponent = new ModuleMethod(runtimeVar, 222, Lit341, 8194);
        init$Mnruntime = new ModuleMethod(runtimeVar, 223, Lit342, 0);
        set$Mnthis$Mnform = new ModuleMethod(runtimeVar, 224, Lit343, 0);
        clarify = new ModuleMethod(runtimeVar, 225, Lit344, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        clarify1 = new ModuleMethod(runtimeVar, 226, Lit345, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
    }

    static Object lambda20(Object obj) {
        Object[] objArrAllocVars = SyntaxPattern.allocVars(2, null);
        if (Lit56.match(obj, objArrAllocVars, 0)) {
            Object[] objArr = new Object[3];
            objArr[0] = "";
            objArr[1] = "";
            Object objExecute = Lit57.execute(objArrAllocVars, TemplateScope.make());
            try {
                objArr[2] = ((Symbol) objExecute).toString();
                return SyntaxForms.makeWithTemplate(obj, strings.stringAppend(objArr));
            } catch (ClassCastException e) {
                throw new WrongType(e, "symbol->string", 1, objExecute);
            }
        }
        return syntax_case.error("syntax-case", obj);
    }

    public static Object addComponentWithinRepl(Object obj, Object obj2, Object obj3, Object obj4) {
        frame frameVar = new frame();
        frameVar.component$Mnname = obj3;
        frameVar.init$Mnprops$Mnthunk = obj4;
        try {
            Object objLookupInCurrentFormEnvironment = lookupInCurrentFormEnvironment((Symbol) obj);
            try {
                ComponentContainer componentContainer = (ComponentContainer) objLookupInCurrentFormEnvironment;
                Object obj5 = frameVar.component$Mnname;
                try {
                    frameVar.existing$Mncomponent = lookupInCurrentFormEnvironment((Symbol) obj5);
                    frameVar.component$Mnto$Mnadd = Invoke.make.apply2(obj2, componentContainer);
                    Object obj6 = frameVar.component$Mnname;
                    try {
                        addToCurrentFormEnvironment((Symbol) obj6, frameVar.component$Mnto$Mnadd);
                        return addInitThunk(frameVar.component$Mnname, frameVar.lambda$Fn1);
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "add-to-current-form-environment", 0, obj6);
                    }
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "lookup-in-current-form-environment", 0, obj5);
                }
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "container", -2, objLookupInCurrentFormEnvironment);
            }
        } catch (ClassCastException e4) {
            throw new WrongType(e4, "lookup-in-current-form-environment", 0, obj);
        }
    }

    @Override // gnu.expr.ModuleBody
    public int match4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4, CallContext callContext) {
        int i = moduleMethod.selector;
        if (i == 17) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.value4 = obj4;
            callContext.proc = moduleMethod;
            callContext.pc = 4;
            return 0;
        }
        if (i == 23) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.value4 = obj4;
            callContext.proc = moduleMethod;
            callContext.pc = 4;
            return 0;
        }
        if (i == 46) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.value4 = obj4;
            callContext.proc = moduleMethod;
            callContext.pc = 4;
            return 0;
        }
        if (i == 48) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.value4 = obj4;
            callContext.proc = moduleMethod;
            callContext.pc = 4;
            return 0;
        }
        if (i == 51) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.value4 = obj4;
            callContext.proc = moduleMethod;
            callContext.pc = 4;
            return 0;
        }
        if (i == 52) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.value4 = obj4;
            callContext.proc = moduleMethod;
            callContext.pc = 4;
            return 0;
        }
        if (i == 62) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.value4 = obj4;
            callContext.proc = moduleMethod;
            callContext.pc = 4;
            return 0;
        }
        if (i == 63) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.value4 = obj4;
            callContext.proc = moduleMethod;
            callContext.pc = 4;
            return 0;
        }
        if (i == 163) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.value4 = obj4;
            callContext.proc = moduleMethod;
            callContext.pc = 4;
            return 0;
        }
        if (i != 164) {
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

    /* compiled from: runtime5309383982059515266.scm */
    public class frame extends ModuleBody {
        Object component$Mnname;
        Object component$Mnto$Mnadd;
        Object existing$Mncomponent;
        Object init$Mnprops$Mnthunk;
        final ModuleMethod lambda$Fn1;

        public frame() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 1, null, 0);
            moduleMethod.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:99");
            this.lambda$Fn1 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply0(ModuleMethod moduleMethod) {
            return moduleMethod.selector == 1 ? lambda1() : super.apply0(moduleMethod);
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

        Object lambda1() throws Throwable {
            if (this.init$Mnprops$Mnthunk != Boolean.FALSE) {
                Scheme.applyToArgs.apply1(this.init$Mnprops$Mnthunk);
            }
            if (this.existing$Mncomponent == Boolean.FALSE) {
                return Values.empty;
            }
            runtime.androidLog(Format.formatToString(0, "Copying component properties for ~A", this.component$Mnname));
            Object obj = this.existing$Mncomponent;
            try {
                Component component = (Component) obj;
                Object obj2 = this.component$Mnto$Mnadd;
                try {
                    return PropertyUtil.copyComponentProperties(component, (Component) obj2);
                } catch (ClassCastException e) {
                    throw new WrongType(e, "com.google.appinventor.components.runtime.util.PropertyUtil.copyComponentProperties(com.google.appinventor.components.runtime.Component,com.google.appinventor.components.runtime.Component)", 2, obj2);
                }
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "com.google.appinventor.components.runtime.util.PropertyUtil.copyComponentProperties(com.google.appinventor.components.runtime.Component,com.google.appinventor.components.runtime.Component)", 1, obj);
            }
        }
    }

    public static Object call$MnInitializeOfComponents$V(Object[] objArr) throws Throwable {
        Object objMakeList = LList.makeList(objArr, 0);
        Object cdr = objMakeList;
        while (cdr != LList.Empty) {
            try {
                Pair pair = (Pair) cdr;
                Object initThunk = getInitThunk(pair.getCar());
                if (initThunk != Boolean.FALSE) {
                    Scheme.applyToArgs.apply1(initThunk);
                }
                cdr = pair.getCdr();
            } catch (ClassCastException e) {
                throw new WrongType(e, "arg0", -2, cdr);
            }
        }
        while (objMakeList != LList.Empty) {
            try {
                Pair pair2 = (Pair) objMakeList;
                Object car = pair2.getCar();
                try {
                    ((Form) $Stthis$Mnform$St).callInitialize(lookupInCurrentFormEnvironment((Symbol) car));
                    objMakeList = pair2.getCdr();
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "lookup-in-current-form-environment", 0, car);
                }
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "arg0", -2, objMakeList);
            }
        }
        return Values.empty;
    }

    @Override // gnu.expr.ModuleBody
    public int matchN(ModuleMethod moduleMethod, Object[] objArr, CallContext callContext) {
        int i = moduleMethod.selector;
        if (i == 18) {
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }
        if (i == 47) {
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }
        if (i == 144) {
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }
        if (i == 159) {
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }
        if (i == 169) {
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }
        if (i == 27) {
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }
        if (i == 28) {
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }
        if (i == 44) {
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
        if (i == 49) {
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }
        if (i == 50) {
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }
        if (i == 99) {
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }
        if (i != 100) {
            return super.matchN(moduleMethod, objArr, callContext);
        }
        callContext.values = objArr;
        callContext.proc = moduleMethod;
        callContext.pc = 5;
        return 0;
    }

    @Override // gnu.expr.ModuleBody
    public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
        int i = moduleMethod.selector;
        if (i == 33) {
            if (!(obj instanceof Symbol)) {
                return -786431;
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i == 34) {
            if (!(obj instanceof Symbol)) {
                return -786431;
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i == 83) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i == 84) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i == 95) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i == 96) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i == 153) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i == 154) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i == 217) {
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }
        if (i != 218) {
            switch (i) {
                case 19:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 24:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 59:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 65:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 68:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 71:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 75:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 98:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 106:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 108:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 119:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 124:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 139:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 156:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 158:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case ComponentConstants.TEXTBOX_PREFERRED_WIDTH /* 160 */:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 162:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 165:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 168:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 170:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 172:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 175:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 179:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 184:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 211:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 222:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                default:
                    switch (i) {
                        case 37:
                            if (!(obj instanceof Symbol)) {
                                return -786431;
                            }
                            callContext.value1 = obj;
                            if (!(obj2 instanceof Symbol)) {
                                return -786430;
                            }
                            callContext.value2 = obj2;
                            callContext.proc = moduleMethod;
                            callContext.pc = 2;
                            return 0;
                        case 38:
                            if (!(obj instanceof Symbol)) {
                                return -786431;
                            }
                            callContext.value1 = obj;
                            callContext.value2 = obj2;
                            callContext.proc = moduleMethod;
                            callContext.pc = 2;
                            return 0;
                        case 39:
                            if (!(obj instanceof Symbol)) {
                                return -786431;
                            }
                            callContext.value1 = obj;
                            callContext.value2 = obj2;
                            callContext.proc = moduleMethod;
                            callContext.pc = 2;
                            return 0;
                        default:
                            switch (i) {
                                case 188:
                                    callContext.value1 = obj;
                                    callContext.value2 = obj2;
                                    callContext.proc = moduleMethod;
                                    callContext.pc = 2;
                                    return 0;
                                case FullScreenVideoUtil.FULLSCREEN_VIDEO_DIALOG_FLAG /* 189 */:
                                    callContext.value1 = obj;
                                    callContext.value2 = obj2;
                                    callContext.proc = moduleMethod;
                                    callContext.pc = 2;
                                    return 0;
                                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SEEK /* 190 */:
                                    callContext.value1 = obj;
                                    callContext.value2 = obj2;
                                    callContext.proc = moduleMethod;
                                    callContext.pc = 2;
                                    return 0;
                                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PLAY /* 191 */:
                                    callContext.value1 = obj;
                                    callContext.value2 = obj2;
                                    callContext.proc = moduleMethod;
                                    callContext.pc = 2;
                                    return 0;
                                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE /* 192 */:
                                    callContext.value1 = obj;
                                    callContext.value2 = obj2;
                                    callContext.proc = moduleMethod;
                                    callContext.pc = 2;
                                    return 0;
                                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_STOP /* 193 */:
                                    callContext.value1 = obj;
                                    callContext.value2 = obj2;
                                    callContext.proc = moduleMethod;
                                    callContext.pc = 2;
                                    return 0;
                                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SOURCE /* 194 */:
                                    callContext.value1 = obj;
                                    callContext.value2 = obj2;
                                    callContext.proc = moduleMethod;
                                    callContext.pc = 2;
                                    return 0;
                                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN /* 195 */:
                                    callContext.value1 = obj;
                                    callContext.value2 = obj2;
                                    callContext.proc = moduleMethod;
                                    callContext.pc = 2;
                                    return 0;
                                default:
                                    switch (i) {
                                        case ErrorMessages.ERROR_CAMERA_NO_IMAGE_RETURNED /* 201 */:
                                            callContext.value1 = obj;
                                            callContext.value2 = obj2;
                                            callContext.proc = moduleMethod;
                                            callContext.pc = 2;
                                            return 0;
                                        case ErrorMessages.ERROR_NO_CAMERA_PERMISSION /* 202 */:
                                            callContext.value1 = obj;
                                            callContext.value2 = obj2;
                                            callContext.proc = moduleMethod;
                                            callContext.pc = 2;
                                            return 0;
                                        case 203:
                                            callContext.value1 = obj;
                                            callContext.value2 = obj2;
                                            callContext.proc = moduleMethod;
                                            callContext.pc = 2;
                                            return 0;
                                        case 204:
                                            callContext.value1 = obj;
                                            callContext.value2 = obj2;
                                            callContext.proc = moduleMethod;
                                            callContext.pc = 2;
                                            return 0;
                                        default:
                                            return super.match2(moduleMethod, obj, obj2, callContext);
                                    }
                            }
                    }
            }
        }
        callContext.value1 = obj;
        callContext.value2 = obj2;
        callContext.proc = moduleMethod;
        callContext.pc = 2;
        return 0;
    }

    public static Object addInitThunk(Object obj, Object obj2) {
        return Invoke.invokeStatic.applyN(new Object[]{KawaEnvironment, Lit0, $Stinit$Mnthunk$Mnenvironment$St, obj, obj2});
    }

    public static Object getInitThunk(Object obj) {
        Object obj2 = $Stinit$Mnthunk$Mnenvironment$St;
        try {
            try {
                boolean zIsBound = ((Environment) obj2).isBound((Symbol) obj);
                if (zIsBound) {
                    return Invoke.invokeStatic.apply4(KawaEnvironment, Lit1, $Stinit$Mnthunk$Mnenvironment$St, obj);
                }
                return zIsBound ? Boolean.TRUE : Boolean.FALSE;
            } catch (ClassCastException e) {
                throw new WrongType(e, "gnu.mapping.Environment.isBound(gnu.mapping.Symbol)", 2, obj);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "gnu.mapping.Environment.isBound(gnu.mapping.Symbol)", 1, obj2);
        }
    }

    @Override // gnu.expr.ModuleBody
    public int match0(ModuleMethod moduleMethod, CallContext callContext) {
        int i = moduleMethod.selector;
        if (i == 21) {
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }
        if (i == 41) {
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }
        if (i == 105) {
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }
        if (i == 212) {
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }
        if (i == 214) {
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }
        if (i == 216) {
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }
        if (i == 219) {
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }
        if (i == 208) {
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }
        if (i == 209) {
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }
        if (i == 223) {
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }
        if (i != 224) {
            return super.match0(moduleMethod, callContext);
        }
        callContext.proc = moduleMethod;
        callContext.pc = 0;
        return 0;
    }

    public static void clearInitThunks() {
        $Stinit$Mnthunk$Mnenvironment$St = Environment.make("init-thunk-environment");
    }

    public static Object lookupComponent(Object obj) {
        try {
            Object objLookupInCurrentFormEnvironment = lookupInCurrentFormEnvironment((Symbol) obj, Boolean.FALSE);
            return objLookupInCurrentFormEnvironment != Boolean.FALSE ? objLookupInCurrentFormEnvironment : Lit2;
        } catch (ClassCastException e) {
            throw new WrongType(e, "lookup-in-current-form-environment", 0, obj);
        }
    }

    public static Object setAndCoerceProperty$Ex(Object obj, Object obj2, Object obj3, Object obj4) {
        return $PcSetAndCoerceProperty$Ex(coerceToComponentAndVerify(obj), obj2, obj3, obj4);
    }

    public static Object getProperty$1(Object obj, Object obj2) {
        Object objCoerceToComponentAndVerify = coerceToComponentAndVerify(obj);
        return sanitizeReturnValue(objCoerceToComponentAndVerify, obj2, Invoke.invoke.apply2(objCoerceToComponentAndVerify, obj2));
    }

    public static Object coerceToComponentAndVerify(Object obj) {
        Object objCoerceToComponent = coerceToComponent(obj);
        return !(objCoerceToComponent instanceof Component) ? signalRuntimeError(strings.stringAppend("Cannot find the component: ", getDisplayRepresentation(obj)), "Problem with application") : objCoerceToComponent;
    }

    @Override // gnu.expr.ModuleBody
    public int match3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, CallContext callContext) {
        switch (moduleMethod.selector) {
            case 26:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 42:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 54:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 60:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 64:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 67:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 155:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 157:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 166:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 171:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 173:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 174:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 176:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 197:
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            case 199:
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

    public static Object getPropertyAndCheck(Object obj, Object obj2, Object obj3) {
        Object objCoerceToComponentOfType = coerceToComponentOfType(obj, obj2);
        return !(objCoerceToComponentOfType instanceof Component) ? signalRuntimeError(Format.formatToString(0, "Property getter was expecting a ~A component but got a ~A instead.", obj2, obj.getClass().getSimpleName()), "Problem with application") : sanitizeReturnValue(objCoerceToComponentOfType, obj3, Invoke.invoke.apply2(objCoerceToComponentOfType, obj3));
    }

    public static Object setAndCoercePropertyAndCheck$Ex(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        Object objCoerceToComponentOfType = coerceToComponentOfType(obj, obj2);
        return !(objCoerceToComponentOfType instanceof Component) ? signalRuntimeError(Format.formatToString(0, "Property setter was expecting a ~A component but got a ~A instead.", obj2, obj.getClass().getSimpleName()), "Problem with application") : $PcSetAndCoerceProperty$Ex(objCoerceToComponentOfType, obj3, obj4, obj5);
    }

    public static SimpleSymbol symbolAppend$V(Object[] objArr) throws Throwable {
        Object objMakeList = LList.makeList(objArr, 0);
        Apply apply = Scheme.apply;
        ModuleMethod moduleMethod = strings.string$Mnappend;
        Object objMake = LList.Empty;
        while (objMakeList != LList.Empty) {
            try {
                Pair pair = (Pair) objMakeList;
                Object cdr = pair.getCdr();
                Object car = pair.getCar();
                try {
                    objMake = Pair.make(((Symbol) car).toString(), objMake);
                    objMakeList = cdr;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "symbol->string", 1, car);
                }
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "arg0", -2, objMakeList);
            }
        }
        Object objApply2 = apply.apply2(moduleMethod, LList.reverseInPlace(objMake));
        try {
            return misc.string$To$Symbol((CharSequence) objApply2);
        } catch (ClassCastException e3) {
            throw new WrongType(e3, "string->symbol", 1, objApply2);
        }
    }

    static Object lambda21(Object obj) {
        Object[] objArrAllocVars = SyntaxPattern.allocVars(3, null);
        if (!Lit93.match(obj, objArrAllocVars, 0)) {
            return syntax_case.error("syntax-case", obj);
        }
        return SyntaxForms.makeWithTemplate(obj, Lit94.execute(objArrAllocVars, TemplateScope.make()));
    }

    static Object lambda22(Object obj) {
        Object[] objArrAllocVars = SyntaxPattern.allocVars(3, null);
        if (!Lit96.match(obj, objArrAllocVars, 0)) {
            return syntax_case.error("syntax-case", obj);
        }
        return SyntaxForms.makeWithTemplate(obj, Lit97.execute(objArrAllocVars, TemplateScope.make()));
    }

    static Object lambda23(Object obj) {
        Object[] objArrAllocVars = SyntaxPattern.allocVars(5, null);
        if (!Lit103.match(obj, objArrAllocVars, 0)) {
            return syntax_case.error("syntax-case", obj);
        }
        TemplateScope templateScopeMake = TemplateScope.make();
        return Quote.append$V(new Object[]{Lit104.execute(objArrAllocVars, templateScopeMake), Pair.make(Quote.append$V(new Object[]{Lit105.execute(objArrAllocVars, templateScopeMake), LList.consX(new Object[]{symbolAppend$V(new Object[]{Lit106.execute(objArrAllocVars, templateScopeMake), Lit107, Lit108.execute(objArrAllocVars, templateScopeMake)}), Lit109.execute(objArrAllocVars, templateScopeMake)})}), Lit110.execute(objArrAllocVars, templateScopeMake))});
    }

    @Override // gnu.expr.ModuleBody
    public Object apply1(ModuleMethod moduleMethod, Object obj) throws Throwable {
        switch (moduleMethod.selector) {
            case 15:
                androidLog(obj);
                return Values.empty;
            case 16:
                return lambda20(obj);
            case 17:
            case 18:
            case 19:
            case 21:
            case 23:
            case 24:
            case 26:
            case 27:
            case 28:
            case 33:
            case 35:
            case 37:
            case 38:
            case 40:
            case 41:
            case 42:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 59:
            case 60:
            case 62:
            case 63:
            case 64:
            case 65:
            case 67:
            case 68:
            case 71:
            case 75:
            case 83:
            case 84:
            case 95:
            case 96:
            case 98:
            case 99:
            case 100:
            case 105:
            case 106:
            case 108:
            case 119:
            case 124:
            case 139:
            case 144:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
            case ComponentConstants.TEXTBOX_PREFERRED_WIDTH /* 160 */:
            case 162:
            case 163:
            case 164:
            case 165:
            case 166:
            case 168:
            case 169:
            case 170:
            case 171:
            case 172:
            case 173:
            case 174:
            case 175:
            case 176:
            case 179:
            case 184:
            case 188:
            case FullScreenVideoUtil.FULLSCREEN_VIDEO_DIALOG_FLAG /* 189 */:
            case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SEEK /* 190 */:
            case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PLAY /* 191 */:
            case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE /* 192 */:
            case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_STOP /* 193 */:
            case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SOURCE /* 194 */:
            case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN /* 195 */:
            case 197:
            case 199:
            case ErrorMessages.ERROR_CAMERA_NO_IMAGE_RETURNED /* 201 */:
            case ErrorMessages.ERROR_NO_CAMERA_PERMISSION /* 202 */:
            case 203:
            case 204:
            case 208:
            case 209:
            case 211:
            case 212:
            case 214:
            case 216:
            case 217:
            case 218:
            case 219:
            case 222:
            case 223:
            case 224:
            default:
                return super.apply1(moduleMethod, obj);
            case 20:
                return getInitThunk(obj);
            case 22:
                return lookupComponent(obj);
            case 25:
                return coerceToComponentAndVerify(obj);
            case 29:
                return lambda21(obj);
            case 30:
                return lambda22(obj);
            case 31:
                return lambda23(obj);
            case 32:
                return lambda24(obj);
            case 34:
                try {
                    return lookupInCurrentFormEnvironment((Symbol) obj);
                } catch (ClassCastException e) {
                    throw new WrongType(e, "lookup-in-current-form-environment", 1, obj);
                }
            case 36:
                try {
                    return deleteFromCurrentFormEnvironment((Symbol) obj);
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "delete-from-current-form-environment", 1, obj);
                }
            case 39:
                try {
                    return lookupGlobalVarInCurrentFormEnvironment((Symbol) obj);
                } catch (ClassCastException e3) {
                    throw new WrongType(e3, "lookup-global-var-in-current-form-environment", 1, obj);
                }
            case 43:
                return $StYailBreak$St(obj);
            case 53:
                return sanitizeComponentData(obj);
            case 55:
                try {
                    return javaCollection$To$YailList((Collection) obj);
                } catch (ClassCastException e4) {
                    throw new WrongType(e4, "java-collection->yail-list", 1, obj);
                }
            case 56:
                try {
                    return javaCollection$To$KawaList((Collection) obj);
                } catch (ClassCastException e5) {
                    throw new WrongType(e5, "java-collection->kawa-list", 1, obj);
                }
            case 57:
                try {
                    return javaMap$To$YailDictionary((Map) obj);
                } catch (ClassCastException e6) {
                    throw new WrongType(e6, "java-map->yail-dictionary", 1, obj);
                }
            case 58:
                return sanitizeAtomic(obj);
            case 61:
                return yailNot(obj) ? Boolean.TRUE : Boolean.FALSE;
            case 66:
                return showArglistNoParens(obj);
            case 69:
                return isEnumType(obj);
            case 70:
                return isEnum(obj);
            case 72:
                return coerceToText(obj);
            case 73:
                return coerceToInstant(obj);
            case 74:
                return coerceToComponent(obj);
            case 76:
                return type$To$Class(obj);
            case 77:
                return coerceToNumber(obj);
            case 78:
                return coerceToKey(obj);
            case 79:
                return coerceToString(obj);
            case 80:
                return getDisplayRepresentation(obj);
            case 81:
                return lambda8(obj);
            case 82:
                return lambda11(obj);
            case 85:
                return coerceToYailList(obj);
            case 86:
                return coerceToPair(obj);
            case 87:
                return coerceToDictionary(obj);
            case 88:
                return coerceToBoolean(obj);
            case 89:
                return isIsCoercible(obj) ? Boolean.TRUE : Boolean.FALSE;
            case 90:
                return isAllCoercible(obj);
            case 91:
                return boolean$To$String(obj);
            case 92:
                return paddedString$To$Number(obj);
            case 93:
                return $StFormatInexact$St(obj);
            case 94:
                return appinventorNumber$To$String(obj);
            case 97:
                return asNumber(obj);
            case 101:
                return yailFloor(obj);
            case 102:
                return yailCeiling(obj);
            case 103:
                return yailRound(obj);
            case 104:
                return randomSetSeed(obj);
            case 107:
                return lambda15(obj);
            case 109:
                return degrees$To$RadiansInternal(obj);
            case 110:
                return radians$To$DegreesInternal(obj);
            case 111:
                return degrees$To$Radians(obj);
            case 112:
                return radians$To$Degrees(obj);
            case 113:
                return sinDegrees(obj);
            case 114:
                return cosDegrees(obj);
            case 115:
                return tanDegrees(obj);
            case 116:
                return asinDegrees(obj);
            case 117:
                return acosDegrees(obj);
            case 118:
                return atanDegrees(obj);
            case 120:
                return stringToUpperCase(obj);
            case 121:
                return stringToLowerCase(obj);
            case 122:
                try {
                    return unicodeString$To$List((CharSequence) obj);
                } catch (ClassCastException e7) {
                    throw new WrongType(e7, "unicode-string->list", 1, obj);
                }
            case 123:
                return stringReverse(obj);
            case 125:
                return isIsNumber(obj);
            case 126:
                return isIsBase10(obj) ? Boolean.TRUE : Boolean.FALSE;
            case WorkQueueKt.MASK /* 127 */:
                return isIsHexadecimal(obj) ? Boolean.TRUE : Boolean.FALSE;
            case 128:
                return isIsBinary(obj) ? Boolean.TRUE : Boolean.FALSE;
            case 129:
                return mathConvertDecHex(obj);
            case 130:
                return mathConvertHexDec(obj);
            case 131:
                return mathConvertBinDec(obj);
            case 132:
                return mathConvertDecBin(obj);
            case 133:
                return patchedNumber$To$StringBinary(obj);
            case 134:
                return alternateNumber$To$StringBinary(obj);
            case 135:
                return internalBinaryConvert(obj);
            case 136:
                return isYailList(obj);
            case 137:
                return isYailListCandidate(obj);
            case 138:
                return yailListContents(obj);
            case 140:
                return insertYailListHeader(obj);
            case 141:
                return kawaList$To$YailList(obj);
            case 142:
                return yailList$To$KawaList(obj);
            case 143:
                return isYailListEmpty(obj);
            case 145:
                return yailListCopy(obj);
            case 146:
                return yailListReverse(obj);
            case 147:
                return yailListToCsvTable(obj);
            case 148:
                return yailListToCsvRow(obj);
            case 149:
                return convertToStringsForCsv(obj);
            case 150:
                return yailListFromCsvTable(obj);
            case 151:
                return yailListFromCsvRow(obj);
            case 152:
                return Integer.valueOf(yailListLength(obj));
            case 161:
                return yailListPickRandom(obj);
            case 167:
                return isPairOk(obj);
            case 177:
                return yailDictionaryGetKeys(obj);
            case 178:
                return yailDictionaryGetValues(obj);
            case 180:
                return Integer.valueOf(yailDictionaryLength(obj));
            case 181:
                return yailDictionaryAlistToDict(obj);
            case 182:
                return yailDictionaryDictToAlist(obj);
            case 183:
                return yailDictionaryCopy(obj);
            case 185:
                return isYailDictionary(obj);
            case 186:
                return makeDisjunct(obj);
            case 187:
                return array$To$List(obj);
            case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_DURATION /* 196 */:
                return stringSplitAtSpaces(obj);
            case 198:
                return stringTrim(obj);
            case 200:
                return isStringEmpty(obj);
            case 205:
                return makeExactYailInteger(obj);
            case 206:
                return makeColor(obj);
            case 207:
                return splitColor(obj);
            case 210:
                openAnotherScreen(obj);
                return Values.empty;
            case YaVersion.YOUNG_ANDROID_VERSION /* 213 */:
                closeScreenWithValue(obj);
                return Values.empty;
            case 215:
                closeScreenWithPlainText(obj);
                return Values.empty;
            case 220:
                return setFormName(obj);
            case 221:
                return removeComponent(obj);
            case 225:
                return clarify(obj);
            case 226:
                return clarify1(obj);
        }
    }

    static Object lambda24(Object obj) {
        Object[] objArrAllocVars = SyntaxPattern.allocVars(5, null);
        if (!Lit112.match(obj, objArrAllocVars, 0)) {
            return syntax_case.error("syntax-case", obj);
        }
        TemplateScope templateScopeMake = TemplateScope.make();
        return Quote.append$V(new Object[]{Lit113.execute(objArrAllocVars, templateScopeMake), Pair.make(Quote.append$V(new Object[]{Lit114.execute(objArrAllocVars, templateScopeMake), LList.consX(new Object[]{symbolAppend$V(new Object[]{Lit115, Lit116.execute(objArrAllocVars, templateScopeMake), Lit107, Lit117.execute(objArrAllocVars, templateScopeMake)}), Lit118.execute(objArrAllocVars, templateScopeMake)})}), Lit119.execute(objArrAllocVars, templateScopeMake))});
    }

    public static Object addToCurrentFormEnvironment(Symbol symbol, Object obj) {
        return $Stthis$Mnform$St != null ? Invoke.invokeStatic.applyN(new Object[]{KawaEnvironment, Lit0, SlotGet.getSlotValue(false, $Stthis$Mnform$St, "form-environment", "form$Mnenvironment", "getFormEnvironment", "isFormEnvironment", Scheme.instance), symbol, obj}) : Invoke.invokeStatic.applyN(new Object[]{KawaEnvironment, Lit0, $Sttest$Mnenvironment$St, symbol, obj});
    }

    public static Object lookupInCurrentFormEnvironment(Symbol symbol, Object obj) {
        Object obj2 = $Stthis$Mnform$St;
        Object slotValue = obj2 != null ? SlotGet.getSlotValue(false, obj2, "form-environment", "form$Mnenvironment", "getFormEnvironment", "isFormEnvironment", Scheme.instance) : $Sttest$Mnenvironment$St;
        try {
            return ((Environment) slotValue).isBound(symbol) ? Invoke.invokeStatic.apply4(KawaEnvironment, Lit1, slotValue, symbol) : obj;
        } catch (ClassCastException e) {
            throw new WrongType(e, "gnu.mapping.Environment.isBound(gnu.mapping.Symbol)", 1, slotValue);
        }
    }

    public static Object deleteFromCurrentFormEnvironment(Symbol symbol) {
        if ($Stthis$Mnform$St != null) {
            return Invoke.invokeStatic.apply4(KawaEnvironment, Lit3, SlotGet.getSlotValue(false, $Stthis$Mnform$St, "form-environment", "form$Mnenvironment", "getFormEnvironment", "isFormEnvironment", Scheme.instance), symbol);
        }
        return Invoke.invokeStatic.apply4(KawaEnvironment, Lit3, $Sttest$Mnenvironment$St, symbol);
    }

    public static Object renameInCurrentFormEnvironment(Symbol symbol, Symbol symbol2) throws Throwable {
        if (Scheme.isEqv.apply2(symbol, symbol2) != Boolean.FALSE) {
            return Values.empty;
        }
        Object objLookupInCurrentFormEnvironment = lookupInCurrentFormEnvironment(symbol);
        if ($Stthis$Mnform$St != null) {
            Invoke.invokeStatic.applyN(new Object[]{KawaEnvironment, Lit0, SlotGet.getSlotValue(false, $Stthis$Mnform$St, "form-environment", "form$Mnenvironment", "getFormEnvironment", "isFormEnvironment", Scheme.instance), symbol2, objLookupInCurrentFormEnvironment});
        } else {
            Invoke.invokeStatic.applyN(new Object[]{KawaEnvironment, Lit0, $Sttest$Mnenvironment$St, symbol2, objLookupInCurrentFormEnvironment});
        }
        return deleteFromCurrentFormEnvironment(symbol);
    }

    public static Object addGlobalVarToCurrentFormEnvironment(Symbol symbol, Object obj) throws Throwable {
        if ($Stthis$Mnform$St != null) {
            Invoke.invokeStatic.applyN(new Object[]{KawaEnvironment, Lit0, SlotGet.getSlotValue(false, $Stthis$Mnform$St, "global-var-environment", "global$Mnvar$Mnenvironment", "getGlobalVarEnvironment", "isGlobalVarEnvironment", Scheme.instance), symbol, obj});
            return null;
        }
        Invoke.invokeStatic.applyN(new Object[]{KawaEnvironment, Lit0, $Sttest$Mnglobal$Mnvar$Mnenvironment$St, symbol, obj});
        return null;
    }

    public static Object lookupGlobalVarInCurrentFormEnvironment(Symbol symbol, Object obj) {
        Object obj2 = $Stthis$Mnform$St;
        Object slotValue = obj2 != null ? SlotGet.getSlotValue(false, obj2, "global-var-environment", "global$Mnvar$Mnenvironment", "getGlobalVarEnvironment", "isGlobalVarEnvironment", Scheme.instance) : $Sttest$Mnglobal$Mnvar$Mnenvironment$St;
        try {
            return ((Environment) slotValue).isBound(symbol) ? Invoke.invokeStatic.apply4(KawaEnvironment, Lit1, slotValue, symbol) : obj;
        } catch (ClassCastException e) {
            throw new WrongType(e, "gnu.mapping.Environment.isBound(gnu.mapping.Symbol)", 1, slotValue);
        }
    }

    public static void resetCurrentFormEnvironment() throws Throwable {
        Object obj = $Stthis$Mnform$St;
        if (obj != null) {
            Object slotValue = SlotGet.getSlotValue(false, obj, "form-name-symbol", "form$Mnname$Mnsymbol", "getFormNameSymbol", "isFormNameSymbol", Scheme.instance);
            try {
                SlotSet.set$Mnfield$Ex.apply3($Stthis$Mnform$St, "form-environment", Environment.make(((Symbol) slotValue).toString()));
                try {
                    addToCurrentFormEnvironment((Symbol) slotValue, $Stthis$Mnform$St);
                    SlotSet slotSet = SlotSet.set$Mnfield$Ex;
                    Object obj2 = $Stthis$Mnform$St;
                    Object[] objArr = new Object[2];
                    try {
                        objArr[0] = ((Symbol) slotValue).toString();
                        objArr[1] = "-global-vars";
                        FString fStringStringAppend = strings.stringAppend(objArr);
                        slotSet.apply3(obj2, "global-var-environment", Environment.make(fStringStringAppend == null ? null : fStringStringAppend.toString()));
                        return;
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "symbol->string", 1, slotValue);
                    }
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "add-to-current-form-environment", 0, slotValue);
                }
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "symbol->string", 1, slotValue);
            }
        }
        $Sttest$Mnenvironment$St = Environment.make("test-env");
        Invoke.invoke.apply3(Environment.getCurrent(), "addParent", $Sttest$Mnenvironment$St);
        $Sttest$Mnglobal$Mnvar$Mnenvironment$St = Environment.make("test-global-var-env");
    }

    static Object lambda25(Object obj, Object obj2, Object obj3) {
        return Quote.append$V(new Object[]{Lit132, Pair.make(Quote.append$V(new Object[]{Lit133, Pair.make(Lit134, Pair.make(Quote.append$V(new Object[]{Lit135, Pair.make(Pair.make(Quote.append$V(new Object[]{Lit136, Pair.make(Quote.append$V(new Object[]{Lit137, Pair.make(LList.consX(new Object[]{obj, LList.Empty}), LList.consX(new Object[]{obj2, LList.Empty}))}), LList.Empty)}), LList.Empty), Pair.make(Quote.append$V(new Object[]{Lit138, LList.consX(new Object[]{obj3, LList.Empty})}), LList.Empty))}), LList.Empty))}), LList.Empty)});
    }

    public static Object $StYailBreak$St(Object obj) {
        return signalRuntimeError("Break should be run only from within a loop", "Bad use of Break");
    }

    static Object lambda26(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return Quote.append$V(new Object[]{Lit141, Pair.make(Quote.append$V(new Object[]{Lit142, Pair.make(Lit143, Pair.make(Quote.append$V(new Object[]{Lit144, Pair.make(Quote.append$V(new Object[]{Lit145, Pair.make(LList.consX(new Object[]{obj, LList.Empty}), LList.consX(new Object[]{obj2, LList.Empty}))}), LList.consX(new Object[]{obj3, LList.consX(new Object[]{obj4, LList.consX(new Object[]{obj5, LList.Empty})})}))}), LList.Empty))}), LList.Empty)});
    }

    static Object lambda27$V(Object obj, Object obj2, Object[] objArr) {
        return Quote.append$V(new Object[]{Lit147, Pair.make(Pair.make(Quote.append$V(new Object[]{Lit148, Pair.make(Quote.append$V(new Object[]{Lit149, Pair.make(Lit150, Pair.make(Quote.append$V(new Object[]{Lit151, Pair.make(Quote.append$V(new Object[]{Lit152, LList.consX(new Object[]{obj, Pair.make(Quote.append$V(new Object[]{Lit153, Pair.make(Quote.append$V(new Object[]{Lit154, LList.consX(new Object[]{obj2, LList.makeList(objArr, 0)})}), Lit155)}), Lit156)})}), LList.Empty)}), LList.Empty))}), LList.Empty)}), LList.Empty), Lit157)});
    }

    public static Object callComponentMethod(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        Object objGenerateRuntimeTypeError;
        Object objCoerceArgs = coerceArgs(obj2, obj3, obj4);
        try {
            Object objLookupInCurrentFormEnvironment = lookupInCurrentFormEnvironment((Symbol) obj);
            if (isAllCoercible(objCoerceArgs) != Boolean.FALSE) {
                try {
                    objGenerateRuntimeTypeError = Scheme.apply.apply2(Invoke.invoke, LList.consX(new Object[]{objLookupInCurrentFormEnvironment, LList.consX(new Object[]{obj2, Quote.append$V(new Object[]{objCoerceArgs, LList.Empty})})}));
                } catch (PermissionException e) {
                    objGenerateRuntimeTypeError = Invoke.invoke.applyN(new Object[]{Form.getActiveForm(), "dispatchPermissionDeniedEvent", objLookupInCurrentFormEnvironment, obj2, e});
                }
            } else {
                objGenerateRuntimeTypeError = generateRuntimeTypeError(obj2, obj3);
            }
            return sanitizeReturnValue(objLookupInCurrentFormEnvironment, obj2, objGenerateRuntimeTypeError);
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "lookup-in-current-form-environment", 0, obj);
        }
    }

    public static Object callComponentMethodWithContinuation(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        frame0 frame0Var = new frame0();
        frame0Var.method$Mnname = obj2;
        frame0Var.k = obj5;
        Object objCoerceArgs = coerceArgs(frame0Var.method$Mnname, obj3, obj4);
        try {
            frame0Var.component = lookupInCurrentFormEnvironment((Symbol) obj);
            Continuation continuationWrap = ContinuationUtil.wrap(frame0Var.lambda$Fn2, Lit4);
            if (isAllCoercible(objCoerceArgs) != Boolean.FALSE) {
                try {
                    return Scheme.apply.apply2(Invoke.invoke, LList.consX(new Object[]{frame0Var.component, LList.consX(new Object[]{frame0Var.method$Mnname, Quote.append$V(new Object[]{objCoerceArgs, LList.consX(new Object[]{continuationWrap, LList.Empty})})})}));
                } catch (PermissionException e) {
                    return Invoke.invoke.applyN(new Object[]{Form.getActiveForm(), "dispatchPermissionDeniedEvent", frame0Var.component, frame0Var.method$Mnname, e});
                }
            }
            return generateRuntimeTypeError(frame0Var.method$Mnname, obj3);
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "lookup-in-current-form-environment", 0, obj);
        }
    }

    /* compiled from: runtime5309383982059515266.scm */
    public class frame0 extends ModuleBody {
        Object component;
        Object k;
        final ModuleMethod lambda$Fn2;
        Object method$Mnname;

        public frame0() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 2, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:1079");
            this.lambda$Fn2 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            return moduleMethod.selector == 2 ? lambda2(obj) : super.apply1(moduleMethod, obj);
        }

        Object lambda2(Object obj) {
            return Scheme.applyToArgs.apply2(this.k, runtime.sanitizeReturnValue(this.component, this.method$Mnname, obj));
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
    }

    public static Object callComponentMethodWithBlockingContinuation(Object obj, Object obj2, Object obj3, Object obj4) {
        frame1 frame1Var = new frame1();
        frame1Var.result = Boolean.FALSE;
        callComponentMethodWithContinuation(obj, obj2, obj3, obj4, frame1Var.lambda$Fn3);
        return frame1Var.result;
    }

    /* compiled from: runtime5309383982059515266.scm */
    public class frame1 extends ModuleBody {
        final ModuleMethod lambda$Fn3;
        Object result;

        public frame1() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 3, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:1100");
            this.lambda$Fn3 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            if (moduleMethod.selector != 3) {
                return super.apply1(moduleMethod, obj);
            }
            lambda3(obj);
            return Values.empty;
        }

        void lambda3(Object obj) {
            this.result = obj;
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
    }

    public static Object callComponentTypeMethod(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) throws Throwable {
        Object objGenerateRuntimeTypeError;
        Object objCoerceArgs = coerceArgs(obj3, obj4, lists.cdr.apply1(obj5));
        Object objCoerceToComponentOfType = coerceToComponentOfType(obj, obj2);
        if (!(objCoerceToComponentOfType instanceof Component)) {
            return generateRuntimeTypeError(obj3, LList.list1(getDisplayRepresentation(obj)));
        }
        if (isAllCoercible(objCoerceArgs) != Boolean.FALSE) {
            objGenerateRuntimeTypeError = Scheme.apply.apply2(Invoke.invoke, LList.consX(new Object[]{objCoerceToComponentOfType, LList.consX(new Object[]{obj3, Quote.append$V(new Object[]{objCoerceArgs, LList.Empty})})}));
        } else {
            objGenerateRuntimeTypeError = generateRuntimeTypeError(obj3, obj4);
        }
        return sanitizeReturnValue(objCoerceToComponentOfType, obj3, objGenerateRuntimeTypeError);
    }

    public static Object callComponentTypeMethodWithContinuation(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        frame2 frame2Var = new frame2();
        frame2Var.method$Mnname = obj2;
        frame2Var.k = obj5;
        Object objCoerceArgs = coerceArgs(frame2Var.method$Mnname, obj3, lists.cdr.apply1(obj4));
        try {
            frame2Var.component$Mnvalue = coerceToComponentOfType(loc$possible$Mncomponent.get(), obj);
            Continuation continuationWrap = ContinuationUtil.wrap(frame2Var.lambda$Fn4, Lit4);
            if (isAllCoercible(objCoerceArgs) != Boolean.FALSE) {
                try {
                    return Scheme.apply.apply2(Invoke.invoke, LList.consX(new Object[]{frame2Var.component$Mnvalue, LList.consX(new Object[]{frame2Var.method$Mnname, Quote.append$V(new Object[]{objCoerceArgs, LList.consX(new Object[]{continuationWrap, LList.Empty})})})}));
                } catch (PermissionException e) {
                    Invoke invoke = Invoke.invoke;
                    Object[] objArr = new Object[5];
                    objArr[0] = Form.getActiveForm();
                    objArr[1] = "dispatchPermissionDeniedEvent";
                    try {
                        objArr[2] = loc$component.get();
                        objArr[3] = frame2Var.method$Mnname;
                        objArr[4] = e;
                        return invoke.applyN(objArr);
                    } catch (UnboundLocationException e2) {
                        e2.setLine("/tmp/runtime5309383982059515266.scm", 1148, 72);
                        throw e2;
                    }
                }
            }
            return generateRuntimeTypeError(frame2Var.method$Mnname, obj3);
        } catch (UnboundLocationException e3) {
            e3.setLine("/tmp/runtime5309383982059515266.scm", 1140, 56);
            throw e3;
        }
    }

    /* compiled from: runtime5309383982059515266.scm */
    public class frame2 extends ModuleBody {
        Object component$Mnvalue;
        Object k;
        final ModuleMethod lambda$Fn4;
        Object method$Mnname;

        public frame2() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 4, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:1142");
            this.lambda$Fn4 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            return moduleMethod.selector == 4 ? lambda4(obj) : super.apply1(moduleMethod, obj);
        }

        Object lambda4(Object obj) {
            return Scheme.applyToArgs.apply2(this.k, runtime.sanitizeReturnValue(this.component$Mnvalue, this.method$Mnname, obj));
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            if (moduleMethod.selector != 4) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
    }

    public static Object callComponentTypeMethodWithBlockingContinuation(Object obj, Object obj2, Object obj3, Object obj4) {
        frame3 frame3Var = new frame3();
        frame3Var.result = Boolean.FALSE;
        callComponentTypeMethodWithContinuation(obj, obj2, obj3, obj4, frame3Var.lambda$Fn5);
        return frame3Var.result;
    }

    /* compiled from: runtime5309383982059515266.scm */
    public class frame3 extends ModuleBody {
        final ModuleMethod lambda$Fn5;
        Object result;

        public frame3() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 5, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:1159");
            this.lambda$Fn5 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            if (moduleMethod.selector != 5) {
                return super.apply1(moduleMethod, obj);
            }
            lambda5(obj);
            return Values.empty;
        }

        void lambda5(Object obj) {
            this.result = obj;
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            if (moduleMethod.selector != 5) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
    }

    public static Object callYailPrimitive(Object obj, Object obj2, Object obj3, Object obj4) {
        Object objCoerceArgs = coerceArgs(obj4, obj2, obj3);
        if (isAllCoercible(objCoerceArgs) != Boolean.FALSE) {
            return Scheme.apply.apply2(obj, objCoerceArgs);
        }
        return generateRuntimeTypeError(obj4, obj2);
    }

    public static Object sanitizeComponentData(Object obj) {
        if (strings.isString(obj) || isYailDictionary(obj) != Boolean.FALSE) {
            return obj;
        }
        if (obj instanceof Map) {
            try {
                return javaMap$To$YailDictionary((Map) obj);
            } catch (ClassCastException e) {
                throw new WrongType(e, "java-map->yail-dictionary", 0, obj);
            }
        }
        if (isYailList(obj) != Boolean.FALSE) {
            return obj;
        }
        if (lists.isList(obj)) {
            return kawaList$To$YailList(obj);
        }
        if (obj instanceof Collection) {
            try {
                return javaCollection$To$YailList((Collection) obj);
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "java-collection->yail-list", 0, obj);
            }
        }
        return sanitizeAtomic(obj);
    }

    public static Object sanitizeReturnValue(Object obj, Object obj2, Object obj3) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (isEnum(obj3) != Boolean.FALSE) {
            return obj3;
        }
        try {
            Object objOptionListFromValue = OptionHelper.optionListFromValue((Component) obj, obj2 == null ? null : obj2.toString(), obj3);
            return isEnum(objOptionListFromValue) != Boolean.FALSE ? objOptionListFromValue : sanitizeComponentData(objOptionListFromValue);
        } catch (ClassCastException e) {
            throw new WrongType(e, "com.google.appinventor.components.runtime.OptionHelper.optionListFromValue(com.google.appinventor.components.runtime.Component,java.lang.String,java.lang.Object)", 1, obj);
        }
    }

    public static Object javaCollection$To$YailList(Collection collection) {
        return kawaList$To$YailList(javaCollection$To$KawaList(collection));
    }

    public static Object javaCollection$To$KawaList(Collection collection) {
        Iterator it = collection.iterator();
        LList lListCons = LList.Empty;
        while (it.hasNext()) {
            lListCons = lists.cons(sanitizeComponentData(it.next()), lListCons);
        }
        try {
            return LList.reverseInPlace(lListCons);
        } catch (ClassCastException e) {
            throw new WrongType(e, "reverse!", 1, lListCons);
        }
    }

    public static Object javaMap$To$YailDictionary(Map map) {
        YailDictionary yailDictionary = new YailDictionary();
        for (Object obj : map.keySet()) {
            yailDictionary.put(obj, sanitizeComponentData(map.get(obj)));
        }
        return yailDictionary;
    }

    public static Object sanitizeAtomic(Object obj) {
        if (obj == null || Values.empty == obj) {
            return null;
        }
        return numbers.isNumber(obj) ? Arithmetic.asNumeric(obj) : obj;
    }

    public static Object signalRuntimeError(Object obj, Object obj2) {
        throw new YailRuntimeError(obj == null ? null : obj.toString(), obj2 != null ? obj2.toString() : null);
    }

    public static Object signalRuntimeFormError(Object obj, Object obj2, Object obj3) {
        return Invoke.invoke.applyN(new Object[]{$Stthis$Mnform$St, "runtimeFormErrorOccurredEvent", obj, obj2, obj3});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean yailNot(Object obj) {
        return ((obj != Boolean.FALSE ? 1 : 0) + 1) & 1;
    }

    public static Object callWithCoercedArgs(Object obj, Object obj2, Object obj3, Object obj4) {
        Object objCoerceArgs = coerceArgs(obj4, obj2, obj3);
        if (isAllCoercible(objCoerceArgs) != Boolean.FALSE) {
            return Scheme.apply.apply2(obj, objCoerceArgs);
        }
        return generateRuntimeTypeError(obj4, obj2);
    }

    public static Object $PcSetAndCoerceProperty$Ex(Object obj, Object obj2, Object obj3, Object obj4) {
        androidLog(Format.formatToString(0, "coercing for setting property ~A -- value ~A to type ~A", obj2, obj3, obj4));
        Object objCoerceArg = coerceArg(obj3, obj4);
        androidLog(Format.formatToString(0, "coerced property value was: ~A ", objCoerceArg));
        if (isAllCoercible(LList.list1(objCoerceArg)) != Boolean.FALSE) {
            try {
                return Invoke.invoke.apply3(obj, obj2, objCoerceArg);
            } catch (PermissionException e) {
                return Invoke.invoke.applyN(new Object[]{Form.getActiveForm(), "dispatchPermissionDeniedEvent", obj, obj2, e});
            }
        }
        return generateRuntimeTypeError(obj2, LList.list1(obj3));
    }

    public static Object $PcSetSubformLayoutProperty$Ex(Object obj, Object obj2, Object obj3) {
        return Invoke.invoke.apply3(obj, obj2, obj3);
    }

    public static Object generateRuntimeTypeError(Object obj, Object obj2) throws Throwable {
        androidLog(Format.formatToString(0, "arglist is: ~A ", obj2));
        Object objCoerceToString = coerceToString(obj);
        Object[] objArr = new Object[4];
        objArr[0] = "The operation ";
        objArr[1] = objCoerceToString;
        Object[] objArr2 = new Object[2];
        objArr2[0] = " cannot accept the argument~P: ";
        try {
            objArr2[1] = Integer.valueOf(lists.length((LList) obj2));
            objArr[2] = Format.formatToString(0, objArr2);
            objArr[3] = showArglistNoParens(obj2);
            return signalRuntimeError(strings.stringAppend(objArr), strings.stringAppend("Bad arguments to ", objCoerceToString));
        } catch (ClassCastException e) {
            throw new WrongType(e, PropertyTypeConstants.PROPERTY_TYPE_LENGTH, 1, obj2);
        }
    }

    public static Object showArglistNoParens(Object obj) throws Throwable {
        Object objMake = LList.Empty;
        while (obj != LList.Empty) {
            try {
                Pair pair = (Pair) obj;
                Object cdr = pair.getCdr();
                objMake = Pair.make(getDisplayRepresentation(pair.getCar()), objMake);
                obj = cdr;
            } catch (ClassCastException e) {
                throw new WrongType(e, "arg0", -2, obj);
            }
        }
        Object objReverseInPlace = LList.reverseInPlace(objMake);
        Object objMake2 = LList.Empty;
        while (objReverseInPlace != LList.Empty) {
            try {
                Pair pair2 = (Pair) objReverseInPlace;
                Object cdr2 = pair2.getCdr();
                objMake2 = Pair.make(strings.stringAppend("[", pair2.getCar(), "]"), objMake2);
                objReverseInPlace = cdr2;
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "arg0", -2, objReverseInPlace);
            }
        }
        Object objStringAppend = "";
        for (Object objReverseInPlace2 = LList.reverseInPlace(objMake2); !lists.isNull(objReverseInPlace2); objReverseInPlace2 = lists.cdr.apply1(objReverseInPlace2)) {
            objStringAppend = strings.stringAppend(objStringAppend, ", ", lists.car.apply1(objReverseInPlace2));
        }
        return objStringAppend;
    }

    public static Object coerceArgs(Object obj, Object obj2, Object obj3) {
        if (lists.isNull(obj3)) {
            return lists.isNull(obj2) ? obj2 : signalRuntimeError(strings.stringAppend("The procedure ", obj, " expects no arguments, but it was called with the arguments: ", showArglistNoParens(obj2)), strings.stringAppend("Wrong number of arguments for", obj));
        }
        try {
            try {
                if (lists.length((LList) obj2) != lists.length((LList) obj3)) {
                    return signalRuntimeError(strings.stringAppend("The arguments ", showArglistNoParens(obj2), " are the wrong number of arguments for ", getDisplayRepresentation(obj)), strings.stringAppend("Wrong number of arguments for", getDisplayRepresentation(obj)));
                }
                Object objMake = LList.Empty;
                while (obj2 != LList.Empty && obj3 != LList.Empty) {
                    try {
                        Pair pair = (Pair) obj2;
                        try {
                            Pair pair2 = (Pair) obj3;
                            Object cdr = pair.getCdr();
                            Object cdr2 = pair2.getCdr();
                            objMake = Pair.make(coerceArg(pair.getCar(), pair2.getCar()), objMake);
                            obj2 = cdr;
                            obj3 = cdr2;
                        } catch (ClassCastException e) {
                            throw new WrongType(e, "arg1", -2, obj3);
                        }
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "arg0", -2, obj2);
                    }
                }
                return LList.reverseInPlace(objMake);
            } catch (ClassCastException e3) {
                throw new WrongType(e3, PropertyTypeConstants.PROPERTY_TYPE_LENGTH, 1, obj3);
            }
        } catch (ClassCastException e4) {
            throw new WrongType(e4, PropertyTypeConstants.PROPERTY_TYPE_LENGTH, 1, obj2);
        }
    }

    public static Object coerceArg(Object obj, Object obj2) {
        Object objSanitizeAtomic = sanitizeAtomic(obj);
        if (IsEqual.apply(obj2, Lit5)) {
            return coerceToNumber(objSanitizeAtomic);
        }
        if (IsEqual.apply(obj2, Lit6)) {
            return coerceToText(objSanitizeAtomic);
        }
        if (IsEqual.apply(obj2, Lit7)) {
            return coerceToBoolean(objSanitizeAtomic);
        }
        if (IsEqual.apply(obj2, Lit8)) {
            return coerceToYailList(objSanitizeAtomic);
        }
        if (IsEqual.apply(obj2, Lit9)) {
            return coerceToInstant(objSanitizeAtomic);
        }
        if (IsEqual.apply(obj2, Lit10)) {
            return coerceToComponent(objSanitizeAtomic);
        }
        if (IsEqual.apply(obj2, Lit11)) {
            return coerceToPair(objSanitizeAtomic);
        }
        if (IsEqual.apply(obj2, Lit12)) {
            return coerceToKey(objSanitizeAtomic);
        }
        if (IsEqual.apply(obj2, Lit13)) {
            return coerceToDictionary(objSanitizeAtomic);
        }
        if (IsEqual.apply(obj2, Lit14)) {
            return objSanitizeAtomic;
        }
        if (isEnumType(obj2) != Boolean.FALSE) {
            return coerceToEnum(objSanitizeAtomic, obj2);
        }
        return coerceToComponentOfType(objSanitizeAtomic, obj2);
    }

    public static Object isEnumType(Object obj) {
        try {
            return stringContains(((Symbol) obj).toString(), "Enum");
        } catch (ClassCastException e) {
            throw new WrongType(e, "symbol->string", 1, obj);
        }
    }

    public static Object isEnum(Object obj) {
        return obj instanceof OptionList ? Boolean.TRUE : Boolean.FALSE;
    }

    public static Object coerceToEnum(Object obj, Object obj2) throws ClassNotFoundException, SecurityException {
        androidLog("coerce-to-enum");
        Object objIsEnum = isEnum(obj);
        if (objIsEnum == Boolean.FALSE) {
            if (objIsEnum != Boolean.FALSE) {
                return obj;
            }
        } else {
            Apply apply = Scheme.apply;
            InstanceOf instanceOf = Scheme.instanceOf;
            try {
                Object objStringReplaceAll = stringReplaceAll(((Symbol) obj2).toString(), "Enum", "");
                try {
                    if (apply.apply2(instanceOf, LList.list2(obj, misc.string$To$Symbol((CharSequence) objStringReplaceAll))) != Boolean.FALSE) {
                        return obj;
                    }
                } catch (ClassCastException e) {
                    throw new WrongType(e, "string->symbol", 1, objStringReplaceAll);
                }
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "symbol->string", 1, obj2);
            }
        }
        try {
            OptionList optionListCastToEnum = TypeUtil.castToEnum(obj, (Symbol) obj2);
            return optionListCastToEnum == null ? Lit2 : optionListCastToEnum;
        } catch (ClassCastException e3) {
            throw new WrongType(e3, "com.google.appinventor.components.runtime.util.TypeUtil.castToEnum(java.lang.Object,gnu.mapping.Symbol)", 2, obj2);
        }
    }

    public static Object coerceToText(Object obj) {
        if (obj == null) {
            return Lit2;
        }
        return coerceToString(obj);
    }

    public static Object coerceToInstant(Object obj) throws Throwable {
        if (obj instanceof Calendar) {
            return obj;
        }
        Object objCoerceToNumber = coerceToNumber(obj);
        if (!numbers.isNumber(objCoerceToNumber)) {
            return Lit2;
        }
        try {
            return Clock.MakeInstantFromMillis(((Number) objCoerceToNumber).longValue());
        } catch (ClassCastException e) {
            throw new WrongType(e, "com.google.appinventor.components.runtime.Clock.MakeInstantFromMillis(long)", 1, objCoerceToNumber);
        }
    }

    public static Object coerceToComponent(Object obj) {
        if (!strings.isString(obj)) {
            return obj instanceof Component ? obj : misc.isSymbol(obj) ? lookupComponent(obj) : Lit2;
        }
        if (strings.isString$Eq(obj, "")) {
            return null;
        }
        try {
            return lookupComponent(misc.string$To$Symbol((CharSequence) obj));
        } catch (ClassCastException e) {
            throw new WrongType(e, "string->symbol", 1, obj);
        }
    }

    public static Object coerceToComponentOfType(Object obj, Object obj2) {
        Object objCoerceToComponent = coerceToComponent(obj);
        PairWithPosition pairWithPosition = Lit2;
        return objCoerceToComponent == pairWithPosition ? pairWithPosition : Scheme.apply.apply2(Scheme.instanceOf, LList.list2(obj, type$To$Class(obj2))) != Boolean.FALSE ? objCoerceToComponent : Lit2;
    }

    public static Object type$To$Class(Object obj) {
        return obj == Lit15 ? Lit16 : obj;
    }

    public static Object coerceToNumber(Object obj) throws Throwable {
        if (numbers.isNumber(obj)) {
            return obj;
        }
        if (strings.isString(obj)) {
            Object objPaddedString$To$Number = paddedString$To$Number(obj);
            return objPaddedString$To$Number != Boolean.FALSE ? objPaddedString$To$Number : Lit2;
        }
        if (isEnum(obj) != Boolean.FALSE) {
            Object objApply1 = Scheme.applyToArgs.apply1(GetNamedPart.getNamedPart.apply2(obj, Lit17));
            if (numbers.isNumber(objApply1)) {
                return objApply1;
            }
        }
        return Lit2;
    }

    public static Object coerceToKey(Object obj) {
        if (numbers.isNumber(obj)) {
            return coerceToNumber(obj);
        }
        if (strings.isString(obj)) {
            return coerceToString(obj);
        }
        return (isEnum(obj) == Boolean.FALSE && !(obj instanceof Component)) ? Lit2 : obj;
    }

    public static Object coerceToString(Object obj) throws Throwable {
        frame4 frame4Var = new frame4();
        frame4Var.arg = obj;
        if (frame4Var.arg == null) {
            return "*nothing*";
        }
        if (strings.isString(frame4Var.arg)) {
            return frame4Var.arg;
        }
        if (numbers.isNumber(frame4Var.arg)) {
            return appinventorNumber$To$String(frame4Var.arg);
        }
        if (misc.isBoolean(frame4Var.arg)) {
            return boolean$To$String(frame4Var.arg);
        }
        if (isYailList(frame4Var.arg) != Boolean.FALSE) {
            return coerceToString(yailList$To$KawaList(frame4Var.arg));
        }
        if (lists.isList(frame4Var.arg)) {
            if (Form.getActiveForm().ShowListsAsJson()) {
                Object obj2 = frame4Var.arg;
                Object objMake = LList.Empty;
                while (obj2 != LList.Empty) {
                    try {
                        Pair pair = (Pair) obj2;
                        Object cdr = pair.getCdr();
                        objMake = Pair.make(((Procedure) get$Mnjson$Mndisplay$Mnrepresentation).apply1(pair.getCar()), objMake);
                        obj2 = cdr;
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "arg0", -2, obj2);
                    }
                }
                return strings.stringAppend("[", joinStrings(LList.reverseInPlace(objMake), ", "), "]");
            }
            Object obj3 = frame4Var.arg;
            Object objMake2 = LList.Empty;
            while (obj3 != LList.Empty) {
                try {
                    Pair pair2 = (Pair) obj3;
                    Object cdr2 = pair2.getCdr();
                    objMake2 = Pair.make(coerceToString(pair2.getCar()), objMake2);
                    obj3 = cdr2;
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "arg0", -2, obj3);
                }
            }
            frame4Var.pieces = LList.reverseInPlace(objMake2);
            return ports.callWithOutputString(frame4Var.lambda$Fn6);
        }
        if (isEnum(frame4Var.arg) != Boolean.FALSE) {
            Object objApply1 = Scheme.applyToArgs.apply1(GetNamedPart.getNamedPart.apply2(frame4Var.arg, Lit17));
            return strings.isString(objApply1) ? objApply1 : Lit2;
        }
        return ports.callWithOutputString(frame4Var.lambda$Fn7);
    }

    /* compiled from: runtime5309383982059515266.scm */
    public class frame4 extends ModuleBody {
        Object arg;
        final ModuleMethod lambda$Fn6;
        final ModuleMethod lambda$Fn7;
        LList pieces;

        public frame4() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 6, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:1547");
            this.lambda$Fn6 = moduleMethod;
            ModuleMethod moduleMethod2 = new ModuleMethod(this, 7, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod2.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:1553");
            this.lambda$Fn7 = moduleMethod2;
        }

        void lambda6(Object obj) {
            ports.display(this.pieces, obj);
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

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            int i = moduleMethod.selector;
            if (i == 6) {
                lambda6(obj);
                return Values.empty;
            }
            if (i != 7) {
                return super.apply1(moduleMethod, obj);
            }
            lambda7(obj);
            return Values.empty;
        }

        void lambda7(Object obj) {
            ports.display(this.arg, obj);
        }
    }

    public static Object getDisplayRepresentation(Object obj) {
        if (Form.getActiveForm().ShowListsAsJson()) {
            return ((Procedure) get$Mnjson$Mndisplay$Mnrepresentation).apply1(obj);
        }
        return ((Procedure) get$Mnoriginal$Mndisplay$Mnrepresentation).apply1(obj);
    }

    static Object lambda8(Object obj) {
        frame5 frame5Var = new frame5();
        frame5Var.arg = obj;
        if (Scheme.numEqu.apply2(frame5Var.arg, Lit18) != Boolean.FALSE) {
            return "+infinity";
        }
        if (Scheme.numEqu.apply2(frame5Var.arg, Lit19) != Boolean.FALSE) {
            return "-infinity";
        }
        if (frame5Var.arg == null) {
            return "*nothing*";
        }
        if (misc.isSymbol(frame5Var.arg)) {
            Object obj2 = frame5Var.arg;
            try {
                return ((Symbol) obj2).toString();
            } catch (ClassCastException e) {
                throw new WrongType(e, "symbol->string", 1, obj2);
            }
        }
        if (strings.isString(frame5Var.arg)) {
            return strings.isString$Eq(frame5Var.arg, "") ? "*empty-string*" : frame5Var.arg;
        }
        if (numbers.isNumber(frame5Var.arg)) {
            return appinventorNumber$To$String(frame5Var.arg);
        }
        if (misc.isBoolean(frame5Var.arg)) {
            return boolean$To$String(frame5Var.arg);
        }
        if (isYailList(frame5Var.arg) != Boolean.FALSE) {
            return getDisplayRepresentation(yailList$To$KawaList(frame5Var.arg));
        }
        if (lists.isList(frame5Var.arg)) {
            Object obj3 = frame5Var.arg;
            Object objMake = LList.Empty;
            while (obj3 != LList.Empty) {
                try {
                    Pair pair = (Pair) obj3;
                    Object cdr = pair.getCdr();
                    objMake = Pair.make(getDisplayRepresentation(pair.getCar()), objMake);
                    obj3 = cdr;
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "arg0", -2, obj3);
                }
            }
            frame5Var.pieces = LList.reverseInPlace(objMake);
            return ports.callWithOutputString(frame5Var.lambda$Fn9);
        }
        return ports.callWithOutputString(frame5Var.lambda$Fn10);
    }

    /* compiled from: runtime5309383982059515266.scm */
    public class frame5 extends ModuleBody {
        Object arg;
        final ModuleMethod lambda$Fn10;
        final ModuleMethod lambda$Fn9;
        LList pieces;

        public frame5() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 8, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:1587");
            this.lambda$Fn9 = moduleMethod;
            ModuleMethod moduleMethod2 = new ModuleMethod(this, 9, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod2.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:1588");
            this.lambda$Fn10 = moduleMethod2;
        }

        void lambda9(Object obj) {
            ports.display(this.pieces, obj);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            int i = moduleMethod.selector;
            if (i == 8) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i != 9) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            int i = moduleMethod.selector;
            if (i == 8) {
                lambda9(obj);
                return Values.empty;
            }
            if (i != 9) {
                return super.apply1(moduleMethod, obj);
            }
            lambda10(obj);
            return Values.empty;
        }

        void lambda10(Object obj) {
            ports.display(this.arg, obj);
        }
    }

    static Object lambda11(Object obj) {
        frame6 frame6Var = new frame6();
        frame6Var.arg = obj;
        if (Scheme.numEqu.apply2(frame6Var.arg, Lit20) != Boolean.FALSE) {
            return "+infinity";
        }
        if (Scheme.numEqu.apply2(frame6Var.arg, Lit21) != Boolean.FALSE) {
            return "-infinity";
        }
        if (frame6Var.arg == null) {
            return "*nothing*";
        }
        if (misc.isSymbol(frame6Var.arg)) {
            Object obj2 = frame6Var.arg;
            try {
                return ((Symbol) obj2).toString();
            } catch (ClassCastException e) {
                throw new WrongType(e, "symbol->string", 1, obj2);
            }
        }
        if (strings.isString(frame6Var.arg)) {
            return strings.stringAppend("\"", frame6Var.arg, "\"");
        }
        if (numbers.isNumber(frame6Var.arg)) {
            return appinventorNumber$To$String(frame6Var.arg);
        }
        if (misc.isBoolean(frame6Var.arg)) {
            return boolean$To$String(frame6Var.arg);
        }
        if (isYailList(frame6Var.arg) != Boolean.FALSE) {
            return ((Procedure) get$Mnjson$Mndisplay$Mnrepresentation).apply1(yailList$To$KawaList(frame6Var.arg));
        }
        if (lists.isList(frame6Var.arg)) {
            Object obj3 = frame6Var.arg;
            Object objMake = LList.Empty;
            while (obj3 != LList.Empty) {
                try {
                    Pair pair = (Pair) obj3;
                    Object cdr = pair.getCdr();
                    objMake = Pair.make(((Procedure) get$Mnjson$Mndisplay$Mnrepresentation).apply1(pair.getCar()), objMake);
                    obj3 = cdr;
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "arg0", -2, obj3);
                }
            }
            return strings.stringAppend("[", joinStrings(LList.reverseInPlace(objMake), ", "), "]");
        }
        return ports.callWithOutputString(frame6Var.lambda$Fn12);
    }

    /* compiled from: runtime5309383982059515266.scm */
    public class frame6 extends ModuleBody {
        Object arg;
        final ModuleMethod lambda$Fn12;

        public frame6() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 10, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:1608");
            this.lambda$Fn12 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            if (moduleMethod.selector != 10) {
                return super.apply1(moduleMethod, obj);
            }
            lambda12(obj);
            return Values.empty;
        }

        void lambda12(Object obj) {
            ports.display(this.arg, obj);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            if (moduleMethod.selector != 10) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }
    }

    public static Object joinStrings(Object obj, Object obj2) {
        try {
            return JavaStringUtils.joinStrings((List) obj, obj2 == null ? null : obj2.toString());
        } catch (ClassCastException e) {
            throw new WrongType(e, "com.google.appinventor.components.runtime.util.JavaStringUtils.joinStrings(java.util.List,java.lang.String)", 1, obj);
        }
    }

    public static Object stringReplace(Object obj, Object obj2) {
        return lists.isNull(obj2) ? obj : strings.isString$Eq(obj, lists.caar.apply1(obj2)) ? lists.cadar.apply1(obj2) : stringReplace(obj, lists.cdr.apply1(obj2));
    }

    public static Object coerceToYailList(Object obj) {
        return isYailList(obj) != Boolean.FALSE ? obj : isYailDictionary(obj) != Boolean.FALSE ? yailDictionaryDictToAlist(obj) : Lit2;
    }

    public static Object coerceToPair(Object obj) {
        return coerceToYailList(obj);
    }

    public static Object coerceToDictionary(Object obj) {
        if (isYailDictionary(obj) != Boolean.FALSE) {
            return obj;
        }
        if (isYailList(obj) != Boolean.FALSE) {
            return yailDictionaryAlistToDict(obj);
        }
        try {
            return Scheme.applyToArgs.apply1(GetNamedPart.getNamedPart.apply2(obj, Lit22));
        } catch (Exception unused) {
            return Scheme.applyToArgs.apply1(Lit2);
        }
    }

    public static Object coerceToBoolean(Object obj) {
        return misc.isBoolean(obj) ? obj : Lit2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean isIsCoercible(Object obj) {
        return ((obj == Lit2 ? 1 : 0) + 1) & 1;
    }

    public static Object isAllCoercible(Object obj) {
        if (lists.isNull(obj)) {
            return Boolean.TRUE;
        }
        boolean zIsIsCoercible = isIsCoercible(lists.car.apply1(obj));
        if (zIsIsCoercible) {
            return isAllCoercible(lists.cdr.apply1(obj));
        }
        return zIsIsCoercible ? Boolean.TRUE : Boolean.FALSE;
    }

    public static String boolean$To$String(Object obj) {
        return obj != Boolean.FALSE ? "true" : "false";
    }

    public static Object paddedString$To$Number(Object obj) {
        return numbers.string$To$Number(obj.toString().trim());
    }

    public static String $StFormatInexact$St(Object obj) {
        try {
            return YailNumberToString.format(((Number) obj).doubleValue());
        } catch (ClassCastException e) {
            throw new WrongType(e, "com.google.appinventor.components.runtime.util.YailNumberToString.format(double)", 1, obj);
        }
    }

    /* compiled from: runtime5309383982059515266.scm */
    public class frame7 extends ModuleBody {
        final ModuleMethod lambda$Fn13;
        final ModuleMethod lambda$Fn14;
        Object n;

        public frame7() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 11, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:1733");
            this.lambda$Fn13 = moduleMethod;
            ModuleMethod moduleMethod2 = new ModuleMethod(this, 12, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            moduleMethod2.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:1741");
            this.lambda$Fn14 = moduleMethod2;
        }

        void lambda13(Object obj) {
            ports.display(this.n, obj);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            int i = moduleMethod.selector;
            if (i == 11) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i != 12) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            int i = moduleMethod.selector;
            if (i == 11) {
                lambda13(obj);
                return Values.empty;
            }
            if (i != 12) {
                return super.apply1(moduleMethod, obj);
            }
            lambda14(obj);
            return Values.empty;
        }

        void lambda14(Object obj) {
            Object obj2 = this.n;
            try {
                ports.display(numbers.exact((Number) obj2), obj);
            } catch (ClassCastException e) {
                throw new WrongType(e, "exact", 1, obj2);
            }
        }
    }

    public static Object appinventorNumber$To$String(Object obj) {
        frame7 frame7Var = new frame7();
        frame7Var.n = obj;
        if (!numbers.isReal(frame7Var.n)) {
            return ports.callWithOutputString(frame7Var.lambda$Fn13);
        }
        if (numbers.isInteger(frame7Var.n)) {
            return ports.callWithOutputString(frame7Var.lambda$Fn14);
        }
        if (numbers.isExact(frame7Var.n)) {
            Object obj2 = frame7Var.n;
            try {
                return appinventorNumber$To$String(Arithmetic.toInexact((Number) obj2));
            } catch (ClassCastException e) {
                throw new WrongType(e, "exact->inexact", 1, obj2);
            }
        }
        return $StFormatInexact$St(frame7Var.n);
    }

    public static Object isYailEqual(Object obj, Object obj2) {
        boolean zIsNull = lists.isNull(obj);
        if (!zIsNull ? !zIsNull : !lists.isNull(obj2)) {
            return Boolean.TRUE;
        }
        boolean zIsNull2 = lists.isNull(obj);
        if (!zIsNull2 ? !lists.isNull(obj2) : !zIsNull2) {
            return Boolean.FALSE;
        }
        int i = ((lists.isPair(obj) ? 1 : 0) + 1) & 1;
        if (i == 0 ? i != 0 : !lists.isPair(obj2)) {
            return isYailAtomicEqual(obj, obj2);
        }
        int i2 = ((lists.isPair(obj) ? 1 : 0) + 1) & 1;
        if (i2 == 0 ? !lists.isPair(obj2) : i2 != 0) {
            return Boolean.FALSE;
        }
        Object objIsYailEqual = isYailEqual(lists.car.apply1(obj), lists.car.apply1(obj2));
        return objIsYailEqual != Boolean.FALSE ? isYailEqual(lists.cdr.apply1(obj), lists.cdr.apply1(obj2)) : objIsYailEqual;
    }

    public static Object isYailAtomicEqual(Object obj, Object obj2) throws Throwable {
        if (IsEqual.apply(obj, obj2)) {
            return Boolean.TRUE;
        }
        Object objIsEnum = isEnum(obj);
        if (objIsEnum == Boolean.FALSE ? objIsEnum != Boolean.FALSE : isEnum(obj2) == Boolean.FALSE) {
            return IsEqual.apply(Scheme.applyToArgs.apply1(GetNamedPart.getNamedPart.apply2(obj, Lit17)), obj2) ? Boolean.TRUE : Boolean.FALSE;
        }
        Object objIsEnum2 = isEnum(obj);
        try {
            int i = ((objIsEnum2 != Boolean.FALSE ? 1 : 0) + 1) & 1;
            if (i == 0 ? i != 0 : isEnum(obj2) != Boolean.FALSE) {
                return IsEqual.apply(obj, Scheme.applyToArgs.apply1(GetNamedPart.getNamedPart.apply2(obj2, Lit17))) ? Boolean.TRUE : Boolean.FALSE;
            }
            Object objAsNumber = asNumber(obj);
            if (objAsNumber == Boolean.FALSE) {
                return objAsNumber;
            }
            Object objAsNumber2 = asNumber(obj2);
            return objAsNumber2 != Boolean.FALSE ? Scheme.numEqu.apply2(objAsNumber, objAsNumber2) : objAsNumber2;
        } catch (ClassCastException e) {
            throw new WrongType(e, "x", -2, objIsEnum2);
        }
    }

    public static Object asNumber(Object obj) throws Throwable {
        Object objCoerceToNumber = coerceToNumber(obj);
        return objCoerceToNumber == Lit2 ? Boolean.FALSE : objCoerceToNumber;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean isYailNotEqual(Object obj, Object obj2) {
        return ((isYailEqual(obj, obj2) != Boolean.FALSE ? 1 : 0) + 1) & 1;
    }

    public static Object processAndDelayed$V(Object[] objArr) throws Throwable {
        for (Object objMakeList = LList.makeList(objArr, 0); !lists.isNull(objMakeList); objMakeList = lists.cdr.apply1(objMakeList)) {
            Object objApply1 = Scheme.applyToArgs.apply1(lists.car.apply1(objMakeList));
            Object objCoerceToBoolean = coerceToBoolean(objApply1);
            if (!isIsCoercible(objCoerceToBoolean)) {
                return signalRuntimeError(strings.stringAppend("The AND operation cannot accept the argument ", getDisplayRepresentation(objApply1), " because it is neither true nor false"), strings.stringAppend("Bad argument to AND" instanceof Object[] ? (Object[]) "Bad argument to AND" : new Object[]{"Bad argument to AND"}));
            }
            if (objCoerceToBoolean == Boolean.FALSE) {
                return objCoerceToBoolean;
            }
        }
        return Boolean.TRUE;
    }

    public static Object processOrDelayed$V(Object[] objArr) throws Throwable {
        for (Object objMakeList = LList.makeList(objArr, 0); !lists.isNull(objMakeList); objMakeList = lists.cdr.apply1(objMakeList)) {
            Object objApply1 = Scheme.applyToArgs.apply1(lists.car.apply1(objMakeList));
            Object objCoerceToBoolean = coerceToBoolean(objApply1);
            if (!isIsCoercible(objCoerceToBoolean)) {
                return signalRuntimeError(strings.stringAppend("The OR operation cannot accept the argument ", getDisplayRepresentation(objApply1), " because it is neither true nor false"), strings.stringAppend("Bad argument to OR" instanceof Object[] ? (Object[]) "Bad argument to OR" : new Object[]{"Bad argument to OR"}));
            }
            if (objCoerceToBoolean != Boolean.FALSE) {
                return objCoerceToBoolean;
            }
        }
        return Boolean.FALSE;
    }

    public static Number yailFloor(Object obj) {
        try {
            return Arithmetic.toExact(numbers.floor(LangObjType.coerceRealNum(obj)));
        } catch (ClassCastException e) {
            throw new WrongType(e, "floor", 1, obj);
        }
    }

    public static Number yailCeiling(Object obj) {
        try {
            return Arithmetic.toExact(numbers.ceiling(LangObjType.coerceRealNum(obj)));
        } catch (ClassCastException e) {
            throw new WrongType(e, "ceiling", 1, obj);
        }
    }

    public static Number yailRound(Object obj) {
        try {
            return Arithmetic.toExact(numbers.round(LangObjType.coerceRealNum(obj)));
        } catch (ClassCastException e) {
            throw new WrongType(e, "round", 1, obj);
        }
    }

    public static Object randomSetSeed(Object obj) {
        if (numbers.isNumber(obj)) {
            try {
                $Strandom$Mnnumber$Mngenerator$St.setSeed(((Number) obj).longValue());
                return Values.empty;
            } catch (ClassCastException e) {
                throw new WrongType(e, "java.util.Random.setSeed(long)", 2, obj);
            }
        }
        if (strings.isString(obj)) {
            return randomSetSeed(paddedString$To$Number(obj));
        }
        if (lists.isList(obj)) {
            return randomSetSeed(lists.car.apply1(obj));
        }
        if (Boolean.TRUE == obj) {
            return randomSetSeed(Lit23);
        }
        if (Boolean.FALSE == obj) {
            return randomSetSeed(Lit24);
        }
        return randomSetSeed(Lit24);
    }

    public static double randomFraction() {
        return $Strandom$Mnnumber$Mngenerator$St.nextDouble();
    }

    public static Object randomInteger(Object obj, Object obj2) throws Throwable {
        try {
            RealNum realNumCeiling = numbers.ceiling(LangObjType.coerceRealNum(obj));
            try {
                RealNum realNumFloor = numbers.floor(LangObjType.coerceRealNum(obj2));
                while (Scheme.numGrt.apply2(realNumCeiling, realNumFloor) != Boolean.FALSE) {
                    RealNum realNum = realNumFloor;
                    realNumFloor = realNumCeiling;
                    realNumCeiling = realNum;
                }
                Object objApply1 = ((Procedure) clip$Mnto$Mnjava$Mnint$Mnrange).apply1(realNumCeiling);
                Object objApply12 = ((Procedure) clip$Mnto$Mnjava$Mnint$Mnrange).apply1(realNumFloor);
                AddOp addOp = AddOp.$Pl;
                Random random = $Strandom$Mnnumber$Mngenerator$St;
                Object objApply2 = AddOp.$Pl.apply2(Lit23, AddOp.$Mn.apply2(objApply12, objApply1));
                try {
                    Object objApply22 = addOp.apply2(Integer.valueOf(random.nextInt(((Number) objApply2).intValue())), objApply1);
                    try {
                        return Arithmetic.toExact((Number) objApply22);
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "inexact->exact", 1, objApply22);
                    }
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "java.util.Random.nextInt(int)", 2, objApply2);
                }
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "floor", 1, obj2);
            }
        } catch (ClassCastException e4) {
            throw new WrongType(e4, "ceiling", 1, obj);
        }
    }

    static Object lambda15(Object obj) {
        return numbers.max(lowest, numbers.min(obj, highest));
    }

    public static Object yailDivide(Object obj, Object obj2) throws Throwable {
        Object objApply2 = Scheme.numEqu.apply2(obj2, Lit24);
        try {
            boolean zBooleanValue = ((Boolean) objApply2).booleanValue();
            if (!zBooleanValue ? zBooleanValue : Scheme.numEqu.apply2(obj, Lit24) != Boolean.FALSE) {
                signalRuntimeFormError("Division", ERROR_DIVISION_BY_ZERO, obj);
                return obj;
            }
            if (Scheme.numEqu.apply2(obj2, Lit24) != Boolean.FALSE) {
                signalRuntimeFormError("Division", ERROR_DIVISION_BY_ZERO, obj);
                Object objApply22 = DivideOp.$Sl.apply2(obj, obj2);
                try {
                    return Arithmetic.toInexact((Number) objApply22);
                } catch (ClassCastException e) {
                    throw new WrongType(e, "exact->inexact", 1, objApply22);
                }
            }
            Object objApply23 = DivideOp.$Sl.apply2(obj, obj2);
            try {
                return Arithmetic.toInexact((Number) objApply23);
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "exact->inexact", 1, objApply23);
            }
        } catch (ClassCastException e3) {
            throw new WrongType(e3, "x", -2, objApply2);
        }
    }

    public static Object degrees$To$RadiansInternal(Object obj) {
        return DivideOp.$Sl.apply2(MultiplyOp.$St.apply2(obj, Lit27), Lit28);
    }

    public static Object radians$To$DegreesInternal(Object obj) {
        return DivideOp.$Sl.apply2(MultiplyOp.$St.apply2(obj, Lit28), Lit27);
    }

    public static Object degrees$To$Radians(Object obj) throws Throwable {
        Object objApply2 = DivideOp.modulo.apply2(degrees$To$RadiansInternal(obj), Lit29);
        return Scheme.numGEq.apply2(objApply2, Lit27) != Boolean.FALSE ? AddOp.$Mn.apply2(objApply2, Lit30) : objApply2;
    }

    public static Object radians$To$Degrees(Object obj) {
        return DivideOp.modulo.apply2(radians$To$DegreesInternal(obj), Lit31);
    }

    public static Object sinDegrees(Object obj) {
        if (Scheme.numEqu.apply2(DivideOp.modulo.apply2(obj, Lit32), Lit24) != Boolean.FALSE) {
            return Scheme.numEqu.apply2(DivideOp.modulo.apply2(DivideOp.$Sl.apply2(obj, Lit32), Lit25), Lit24) != Boolean.FALSE ? Lit24 : Scheme.numEqu.apply2(DivideOp.modulo.apply2(DivideOp.$Sl.apply2(AddOp.$Mn.apply2(obj, Lit32), Lit28), Lit25), Lit24) != Boolean.FALSE ? Lit23 : Lit33;
        }
        Object objDegrees$To$RadiansInternal = degrees$To$RadiansInternal(obj);
        try {
            return Double.valueOf(numbers.sin(((Number) objDegrees$To$RadiansInternal).doubleValue()));
        } catch (ClassCastException e) {
            throw new WrongType(e, "sin", 1, objDegrees$To$RadiansInternal);
        }
    }

    public static Object cosDegrees(Object obj) {
        if (Scheme.numEqu.apply2(DivideOp.modulo.apply2(obj, Lit32), Lit24) != Boolean.FALSE) {
            return Scheme.numEqu.apply2(DivideOp.modulo.apply2(DivideOp.$Sl.apply2(obj, Lit32), Lit25), Lit23) != Boolean.FALSE ? Lit24 : Scheme.numEqu.apply2(DivideOp.modulo.apply2(DivideOp.$Sl.apply2(obj, Lit28), Lit25), Lit23) != Boolean.FALSE ? Lit33 : Lit23;
        }
        Object objDegrees$To$RadiansInternal = degrees$To$RadiansInternal(obj);
        try {
            return Double.valueOf(numbers.cos(((Number) objDegrees$To$RadiansInternal).doubleValue()));
        } catch (ClassCastException e) {
            throw new WrongType(e, "cos", 1, objDegrees$To$RadiansInternal);
        }
    }

    public static Object tanDegrees(Object obj) {
        if (Scheme.numEqu.apply2(DivideOp.modulo.apply2(obj, Lit28), Lit24) != Boolean.FALSE) {
            return Lit24;
        }
        if (Scheme.numEqu.apply2(DivideOp.modulo.apply2(AddOp.$Mn.apply2(obj, Lit34), Lit32), Lit24) != Boolean.FALSE) {
            return Scheme.numEqu.apply2(DivideOp.modulo.apply2(DivideOp.$Sl.apply2(AddOp.$Mn.apply2(obj, Lit34), Lit32), Lit25), Lit24) != Boolean.FALSE ? Lit23 : Lit33;
        }
        Object objDegrees$To$RadiansInternal = degrees$To$RadiansInternal(obj);
        try {
            return Double.valueOf(numbers.tan(((Number) objDegrees$To$RadiansInternal).doubleValue()));
        } catch (ClassCastException e) {
            throw new WrongType(e, "tan", 1, objDegrees$To$RadiansInternal);
        }
    }

    public static Object asinDegrees(Object obj) {
        try {
            return radians$To$DegreesInternal(Double.valueOf(numbers.asin(((Number) obj).doubleValue())));
        } catch (ClassCastException e) {
            throw new WrongType(e, "asin", 1, obj);
        }
    }

    public static Object acosDegrees(Object obj) {
        try {
            return radians$To$DegreesInternal(Double.valueOf(numbers.acos(((Number) obj).doubleValue())));
        } catch (ClassCastException e) {
            throw new WrongType(e, "acos", 1, obj);
        }
    }

    public static Object atanDegrees(Object obj) {
        return radians$To$DegreesInternal(numbers.atan.apply1(obj));
    }

    public static Object atan2Degrees(Object obj, Object obj2) {
        return radians$To$DegreesInternal(numbers.atan.apply2(obj, obj2));
    }

    public static String stringToUpperCase(Object obj) {
        return obj.toString().toUpperCase();
    }

    public static String stringToLowerCase(Object obj) {
        return obj.toString().toLowerCase();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static gnu.lists.LList unicodeString$To$List(java.lang.CharSequence r6) {
        /*
            gnu.lists.LList r0 = gnu.lists.LList.Empty
            int r1 = kawa.lib.strings.stringLength(r6)
        L6:
            int r1 = r1 + (-1)
            if (r1 >= 0) goto Lb
            return r0
        Lb:
            r2 = 1
            if (r1 < r2) goto Lf
            goto L10
        Lf:
            r2 = 0
        L10:
            if (r2 == 0) goto L56
            char r2 = kawa.lib.strings.stringRef(r6, r1)
            int r3 = r1 + (-1)
            char r3 = kawa.lib.strings.stringRef(r6, r3)
            gnu.text.Char r4 = gnu.text.Char.make(r2)
            gnu.text.Char r5 = com.google.youngandroid.runtime.Lit35
            boolean r4 = kawa.lib.characters.isChar$Gr$Eq(r4, r5)
            if (r4 == 0) goto L53
            gnu.text.Char r2 = gnu.text.Char.make(r2)
            gnu.text.Char r4 = com.google.youngandroid.runtime.Lit36
            boolean r2 = kawa.lib.characters.isChar$Ls$Eq(r2, r4)
            if (r2 == 0) goto L50
            gnu.text.Char r2 = gnu.text.Char.make(r3)
            gnu.text.Char r4 = com.google.youngandroid.runtime.Lit37
            boolean r2 = kawa.lib.characters.isChar$Gr$Eq(r2, r4)
            if (r2 == 0) goto L4d
            gnu.text.Char r2 = gnu.text.Char.make(r3)
            gnu.text.Char r3 = com.google.youngandroid.runtime.Lit38
            boolean r2 = kawa.lib.characters.isChar$Ls$Eq(r2, r3)
            if (r2 == 0) goto L77
            goto L58
        L4d:
            if (r2 == 0) goto L77
            goto L58
        L50:
            if (r2 == 0) goto L77
            goto L58
        L53:
            if (r4 == 0) goto L77
            goto L58
        L56:
            if (r2 == 0) goto L77
        L58:
            gnu.lists.Pair r2 = new gnu.lists.Pair
            char r3 = kawa.lib.strings.stringRef(r6, r1)
            gnu.text.Char r3 = gnu.text.Char.make(r3)
            gnu.lists.Pair r4 = new gnu.lists.Pair
            int r5 = r1 + (-1)
            char r5 = kawa.lib.strings.stringRef(r6, r5)
            gnu.text.Char r5 = gnu.text.Char.make(r5)
            r4.<init>(r5, r0)
            r2.<init>(r3, r4)
            int r1 = r1 + (-1)
            goto L84
        L77:
            gnu.lists.Pair r2 = new gnu.lists.Pair
            char r3 = kawa.lib.strings.stringRef(r6, r1)
            gnu.text.Char r3 = gnu.text.Char.make(r3)
            r2.<init>(r3, r0)
        L84:
            r0 = r2
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.youngandroid.runtime.unicodeString$To$List(java.lang.CharSequence):gnu.lists.LList");
    }

    public static CharSequence stringReverse(Object obj) {
        try {
            return strings.list$To$String(lists.reverse(unicodeString$To$List((CharSequence) obj)));
        } catch (ClassCastException e) {
            throw new WrongType(e, "unicode-string->list", 0, obj);
        }
    }

    public static Object formatAsDecimal(Object obj, Object obj2) {
        if (Scheme.numEqu.apply2(obj2, Lit24) != Boolean.FALSE) {
            return yailRound(obj);
        }
        boolean zIsInteger = numbers.isInteger(obj2);
        if (!zIsInteger ? zIsInteger : Scheme.numGrt.apply2(obj2, Lit24) != Boolean.FALSE) {
            return signalRuntimeError(strings.stringAppend("format-as-decimal was called with ", getDisplayRepresentation(obj2), " as the number of decimal places.  This number must be a non-negative integer."), strings.stringAppend("Bad number of decimal places for format as decimal" instanceof Object[] ? (Object[]) "Bad number of decimal places for format as decimal" : new Object[]{"Bad number of decimal places for format as decimal"}));
        }
        return Format.formatToString(0, strings.stringAppend("~,", appinventorNumber$To$String(obj2), "f"), obj);
    }

    public static Boolean isIsNumber(Object obj) {
        boolean zIsString;
        boolean zIsNumber = numbers.isNumber(obj);
        return (!zIsNumber ? !(!(zIsString = strings.isString(obj)) ? zIsString : paddedString$To$Number(obj) != Boolean.FALSE) : zIsNumber) ? Boolean.FALSE : Boolean.TRUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean isIsBase10(Object obj) {
        try {
            boolean zMatches = Pattern.matches("[0123456789]*", (CharSequence) obj);
            if (zMatches) {
                return ((isStringEmpty(obj) != Boolean.FALSE ? 1 : 0) + 1) & 1;
            }
            return zMatches;
        } catch (ClassCastException e) {
            throw new WrongType(e, "java.util.regex.Pattern.matches(java.lang.String,java.lang.CharSequence)", 2, obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean isIsHexadecimal(Object obj) {
        try {
            boolean zMatches = Pattern.matches("[0-9a-fA-F]*", (CharSequence) obj);
            if (zMatches) {
                return ((isStringEmpty(obj) != Boolean.FALSE ? 1 : 0) + 1) & 1;
            }
            return zMatches;
        } catch (ClassCastException e) {
            throw new WrongType(e, "java.util.regex.Pattern.matches(java.lang.String,java.lang.CharSequence)", 2, obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean isIsBinary(Object obj) {
        try {
            boolean zMatches = Pattern.matches("[01]*", (CharSequence) obj);
            if (zMatches) {
                return ((isStringEmpty(obj) != Boolean.FALSE ? 1 : 0) + 1) & 1;
            }
            return zMatches;
        } catch (ClassCastException e) {
            throw new WrongType(e, "java.util.regex.Pattern.matches(java.lang.String,java.lang.CharSequence)", 2, obj);
        }
    }

    public static Object mathConvertDecHex(Object obj) {
        if (!isIsBase10(obj)) {
            return signalRuntimeError(Format.formatToString(0, "Convert base 10 to hex: '~A' is not a positive integer", getDisplayRepresentation(obj)), "Argument is not a positive integer");
        }
        try {
            Object objString$To$Number = numbers.string$To$Number((CharSequence) obj);
            try {
                return stringToUpperCase(numbers.number$To$String((Number) objString$To$Number, 16));
            } catch (ClassCastException e) {
                throw new WrongType(e, "number->string", 1, objString$To$Number);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "string->number", 1, obj);
        }
    }

    public static Object mathConvertHexDec(Object obj) {
        return isIsHexadecimal(obj) ? numbers.string$To$Number(stringToUpperCase(obj), 16) : signalRuntimeError(Format.formatToString(0, "Convert hex to base 10: '~A' is not a hexadecimal number", getDisplayRepresentation(obj)), "Invalid hexadecimal number");
    }

    public static Object mathConvertBinDec(Object obj) {
        if (!isIsBinary(obj)) {
            return signalRuntimeError(Format.formatToString(0, "Convert binary to base 10: '~A' is not a  binary number", getDisplayRepresentation(obj)), "Invalid binary number");
        }
        try {
            return numbers.string$To$Number((CharSequence) obj, 2);
        } catch (ClassCastException e) {
            throw new WrongType(e, "string->number", 1, obj);
        }
    }

    public static Object mathConvertDecBin(Object obj) {
        if (!isIsBase10(obj)) {
            return signalRuntimeError(Format.formatToString(0, "Convert base 10 to binary: '~A' is not a positive integer", getDisplayRepresentation(obj)), "Argument is not a positive integer");
        }
        try {
            return patchedNumber$To$StringBinary(numbers.string$To$Number((CharSequence) obj));
        } catch (ClassCastException e) {
            throw new WrongType(e, "string->number", 1, obj);
        }
    }

    public static Object patchedNumber$To$StringBinary(Object obj) {
        try {
            if (Scheme.numLss.apply2(numbers.abs((Number) obj), Lit39) != Boolean.FALSE) {
                try {
                    return numbers.number$To$String((Number) obj, 2);
                } catch (ClassCastException e) {
                    throw new WrongType(e, "number->string", 1, obj);
                }
            }
            return alternateNumber$To$StringBinary(obj);
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "abs", 1, obj);
        }
    }

    public static Object alternateNumber$To$StringBinary(Object obj) {
        try {
            Number numberAbs = numbers.abs((Number) obj);
            try {
                RealNum realNumFloor = numbers.floor(LangObjType.coerceRealNum(numberAbs));
                Object objInternalBinaryConvert = internalBinaryConvert(realNumFloor);
                return realNumFloor.doubleValue() >= 0.0d ? objInternalBinaryConvert : strings.stringAppend("-", objInternalBinaryConvert);
            } catch (ClassCastException e) {
                throw new WrongType(e, "floor", 1, numberAbs);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "abs", 1, obj);
        }
    }

    public static Object internalBinaryConvert(Object obj) {
        return Scheme.numEqu.apply2(obj, Lit24) != Boolean.FALSE ? Component.CHIP_TYPE_CHOICE : Scheme.numEqu.apply2(obj, Lit23) != Boolean.FALSE ? Component.CHIP_TYPE_ACTION : strings.stringAppend(internalBinaryConvert(DivideOp.quotient.apply2(obj, Lit25)), internalBinaryConvert(DivideOp.remainder.apply2(obj, Lit25)));
    }

    public static Object isYailList(Object obj) {
        Object objIsYailListCandidate = isYailListCandidate(obj);
        if (objIsYailListCandidate != Boolean.FALSE) {
            return obj instanceof YailList ? Boolean.TRUE : Boolean.FALSE;
        }
        return objIsYailListCandidate;
    }

    public static Object isYailListCandidate(Object obj) {
        boolean zIsPair = lists.isPair(obj);
        return (!zIsPair ? zIsPair : IsEqual.apply(lists.car.apply1(obj), Lit40)) ? Boolean.FALSE : Boolean.TRUE;
    }

    public static Object yailListContents(Object obj) {
        return lists.cdr.apply1(obj);
    }

    public static void setYailListContents$Ex(Object obj, Object obj2) {
        try {
            ((Pair) obj).setCdr(obj2);
        } catch (ClassCastException e) {
            throw new WrongType(e, "set-cdr!", 1, obj);
        }
    }

    public static Object insertYailListHeader(Object obj) {
        return Invoke.invokeStatic.apply3(YailList, Lit41, obj);
    }

    public static Object kawaList$To$YailList(Object obj) {
        if (lists.isNull(obj)) {
            return new YailList();
        }
        if (!lists.isPair(obj)) {
            return sanitizeAtomic(obj);
        }
        if (isYailList(obj) != Boolean.FALSE) {
            return obj;
        }
        Object objMake = LList.Empty;
        while (obj != LList.Empty) {
            try {
                Pair pair = (Pair) obj;
                Object cdr = pair.getCdr();
                objMake = Pair.make(kawaList$To$YailList(pair.getCar()), objMake);
                obj = cdr;
            } catch (ClassCastException e) {
                throw new WrongType(e, "arg0", -2, obj);
            }
        }
        return YailList.makeList((List) LList.reverseInPlace(objMake));
    }

    public static Object yailList$To$KawaList(Object obj) {
        if (isYailList(obj) == Boolean.FALSE) {
            return obj;
        }
        Object objYailListContents = yailListContents(obj);
        Object objMake = LList.Empty;
        while (objYailListContents != LList.Empty) {
            try {
                Pair pair = (Pair) objYailListContents;
                Object cdr = pair.getCdr();
                objMake = Pair.make(yailList$To$KawaList(pair.getCar()), objMake);
                objYailListContents = cdr;
            } catch (ClassCastException e) {
                throw new WrongType(e, "arg0", -2, objYailListContents);
            }
        }
        return LList.reverseInPlace(objMake);
    }

    public static Object isYailListEmpty(Object obj) {
        Object objIsYailList = isYailList(obj);
        if (objIsYailList != Boolean.FALSE) {
            return lists.isNull(yailListContents(obj)) ? Boolean.TRUE : Boolean.FALSE;
        }
        return objIsYailList;
    }

    public static YailList makeYailList$V(Object[] objArr) {
        return YailList.makeList((List) LList.makeList(objArr, 0));
    }

    public static Object yailListCopy(Object obj) {
        if (isYailListEmpty(obj) != Boolean.FALSE) {
            return new YailList();
        }
        if (!lists.isPair(obj)) {
            return obj;
        }
        Object objYailListContents = yailListContents(obj);
        Object objMake = LList.Empty;
        while (objYailListContents != LList.Empty) {
            try {
                Pair pair = (Pair) objYailListContents;
                Object cdr = pair.getCdr();
                objMake = Pair.make(yailListCopy(pair.getCar()), objMake);
                objYailListContents = cdr;
            } catch (ClassCastException e) {
                throw new WrongType(e, "arg0", -2, objYailListContents);
            }
        }
        return YailList.makeList((List) LList.reverseInPlace(objMake));
    }

    public static Object yailListReverse(Object obj) {
        if (isYailList(obj) == Boolean.FALSE) {
            return signalRuntimeError("Argument value to \"reverse list\" must be a list", "Expecting list");
        }
        Object objYailListContents = yailListContents(obj);
        try {
            return insertYailListHeader(lists.reverse((LList) objYailListContents));
        } catch (ClassCastException e) {
            throw new WrongType(e, "reverse", 1, objYailListContents);
        }
    }

    public static Object yailListToCsvTable(Object obj) throws Throwable {
        if (isYailList(obj) == Boolean.FALSE) {
            return signalRuntimeError("Argument value to \"list to csv table\" must be a list", "Expecting list");
        }
        Apply apply = Scheme.apply;
        ModuleMethod moduleMethod = make$Mnyail$Mnlist;
        Object objYailListContents = yailListContents(obj);
        Object objMake = LList.Empty;
        while (objYailListContents != LList.Empty) {
            try {
                Pair pair = (Pair) objYailListContents;
                Object cdr = pair.getCdr();
                objMake = Pair.make(convertToStringsForCsv(pair.getCar()), objMake);
                objYailListContents = cdr;
            } catch (ClassCastException e) {
                throw new WrongType(e, "arg0", -2, objYailListContents);
            }
        }
        Object objApply2 = apply.apply2(moduleMethod, LList.reverseInPlace(objMake));
        try {
            return CsvUtil.toCsvTable((YailList) objApply2);
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "com.google.appinventor.components.runtime.util.CsvUtil.toCsvTable(com.google.appinventor.components.runtime.util.YailList)", 1, objApply2);
        }
    }

    public static Object yailListToCsvRow(Object obj) {
        if (isYailList(obj) == Boolean.FALSE) {
            return signalRuntimeError("Argument value to \"list to csv row\" must be a list", "Expecting list");
        }
        Object objConvertToStringsForCsv = convertToStringsForCsv(obj);
        try {
            return CsvUtil.toCsvRow((YailList) objConvertToStringsForCsv);
        } catch (ClassCastException e) {
            throw new WrongType(e, "com.google.appinventor.components.runtime.util.CsvUtil.toCsvRow(com.google.appinventor.components.runtime.util.YailList)", 1, objConvertToStringsForCsv);
        }
    }

    public static Object convertToStringsForCsv(Object obj) {
        if (isYailListEmpty(obj) != Boolean.FALSE) {
            return obj;
        }
        if (isYailList(obj) == Boolean.FALSE) {
            return makeYailList$V(new Object[]{obj});
        }
        Apply apply = Scheme.apply;
        ModuleMethod moduleMethod = make$Mnyail$Mnlist;
        Object objYailListContents = yailListContents(obj);
        Object objMake = LList.Empty;
        while (objYailListContents != LList.Empty) {
            try {
                Pair pair = (Pair) objYailListContents;
                Object cdr = pair.getCdr();
                objMake = Pair.make(coerceToString(pair.getCar()), objMake);
                objYailListContents = cdr;
            } catch (ClassCastException e) {
                throw new WrongType(e, "arg0", -2, objYailListContents);
            }
        }
        return apply.apply2(moduleMethod, LList.reverseInPlace(objMake));
    }

    public static Object yailListFromCsvTable(Object obj) {
        String string;
        if (obj == null) {
            string = null;
        } else {
            try {
                string = obj.toString();
            } catch (Exception e) {
                return signalRuntimeError("Cannot parse text argument to \"list from csv table\" as a CSV-formatted table", e.getMessage());
            }
        }
        return CsvUtil.fromCsvTable(string);
    }

    public static Object yailListFromCsvRow(Object obj) {
        String string;
        if (obj == null) {
            string = null;
        } else {
            try {
                string = obj.toString();
            } catch (Exception e) {
                return signalRuntimeError("Cannot parse text argument to \"list from csv row\" as CSV-formatted row", e.getMessage());
            }
        }
        return CsvUtil.fromCsvRow(string);
    }

    public static int yailListLength(Object obj) {
        Object objYailListContents = yailListContents(obj);
        try {
            return lists.length((LList) objYailListContents);
        } catch (ClassCastException e) {
            throw new WrongType(e, PropertyTypeConstants.PROPERTY_TYPE_LENGTH, 1, objYailListContents);
        }
    }

    public static Object yailListIndex(Object obj, Object obj2) throws Throwable {
        Object objApply2 = Lit23;
        for (Object objYailListContents = yailListContents(obj2); !lists.isNull(objYailListContents); objYailListContents = lists.cdr.apply1(objYailListContents)) {
            if (isYailEqual(obj, lists.car.apply1(objYailListContents)) != Boolean.FALSE) {
                return objApply2;
            }
            objApply2 = AddOp.$Pl.apply2(objApply2, Lit23);
        }
        return Lit24;
    }

    public static Object yailListGetItem(Object obj, Object obj2) throws Throwable {
        if (Scheme.numLss.apply2(obj2, Lit23) != Boolean.FALSE) {
            signalRuntimeError(Format.formatToString(0, "Select list item: Attempt to get item number ~A, of the list ~A.  The minimum valid item number is 1.", obj2, getDisplayRepresentation(obj)), "List index smaller than 1");
        }
        int iYailListLength = yailListLength(obj);
        if (Scheme.numGrt.apply2(obj2, Integer.valueOf(iYailListLength)) != Boolean.FALSE) {
            return signalRuntimeError(Format.formatToString(0, "Select list item: Attempt to get item number ~A of a list of length ~A: ~A", obj2, Integer.valueOf(iYailListLength), getDisplayRepresentation(obj)), "Select list item: List index too large");
        }
        Object objYailListContents = yailListContents(obj);
        Object objApply2 = AddOp.$Mn.apply2(obj2, Lit23);
        try {
            return lists.listRef(objYailListContents, ((Number) objApply2).intValue());
        } catch (ClassCastException e) {
            throw new WrongType(e, "list-ref", 2, objApply2);
        }
    }

    public static void yailListSetItem$Ex(Object obj, Object obj2, Object obj3) throws Throwable {
        if (Scheme.numLss.apply2(obj2, Lit23) != Boolean.FALSE) {
            signalRuntimeError(Format.formatToString(0, "Replace list item: Attempt to replace item number ~A of the list ~A.  The minimum valid item number is 1.", obj2, getDisplayRepresentation(obj)), "List index smaller than 1");
        }
        int iYailListLength = yailListLength(obj);
        if (Scheme.numGrt.apply2(obj2, Integer.valueOf(iYailListLength)) != Boolean.FALSE) {
            signalRuntimeError(Format.formatToString(0, "Replace list item: Attempt to replace item number ~A of a list of length ~A: ~A", obj2, Integer.valueOf(iYailListLength), getDisplayRepresentation(obj)), "List index too large");
        }
        Object objYailListContents = yailListContents(obj);
        Object objApply2 = AddOp.$Mn.apply2(obj2, Lit23);
        try {
            Object objListTail = lists.listTail(objYailListContents, ((Number) objApply2).intValue());
            try {
                ((Pair) objListTail).setCar(obj3);
            } catch (ClassCastException e) {
                throw new WrongType(e, "set-car!", 1, objListTail);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "list-tail", 2, objApply2);
        }
    }

    public static void yailListRemoveItem$Ex(Object obj, Object obj2) throws Throwable {
        Object objCoerceToNumber = coerceToNumber(obj2);
        if (objCoerceToNumber == Lit2) {
            signalRuntimeError(Format.formatToString(0, "Remove list item: index -- ~A -- is not a number", getDisplayRepresentation(obj2)), "Bad list index");
        }
        if (isYailListEmpty(obj) != Boolean.FALSE) {
            signalRuntimeError(Format.formatToString(0, "Remove list item: Attempt to remove item ~A of an empty list", getDisplayRepresentation(obj2)), "Invalid list operation");
        }
        if (Scheme.numLss.apply2(objCoerceToNumber, Lit23) != Boolean.FALSE) {
            signalRuntimeError(Format.formatToString(0, "Remove list item: Attempt to remove item ~A of the list ~A.  The minimum valid item number is 1.", objCoerceToNumber, getDisplayRepresentation(obj)), "List index smaller than 1");
        }
        int iYailListLength = yailListLength(obj);
        if (Scheme.numGrt.apply2(objCoerceToNumber, Integer.valueOf(iYailListLength)) != Boolean.FALSE) {
            signalRuntimeError(Format.formatToString(0, "Remove list item: Attempt to remove item ~A of a list of length ~A: ~A", objCoerceToNumber, Integer.valueOf(iYailListLength), getDisplayRepresentation(obj)), "List index too large");
        }
        Object objApply2 = AddOp.$Mn.apply2(objCoerceToNumber, Lit23);
        try {
            Object objListTail = lists.listTail(obj, ((Number) objApply2).intValue());
            try {
                ((Pair) objListTail).setCdr(lists.cddr.apply1(objListTail));
            } catch (ClassCastException e) {
                throw new WrongType(e, "set-cdr!", 1, objListTail);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "list-tail", 2, objApply2);
        }
    }

    public static void yailListInsertItem$Ex(Object obj, Object obj2, Object obj3) throws Throwable {
        Object objCoerceToNumber = coerceToNumber(obj2);
        if (objCoerceToNumber == Lit2) {
            signalRuntimeError(Format.formatToString(0, "Insert list item: index (~A) is not a number", getDisplayRepresentation(obj2)), "Bad list index");
        }
        if (Scheme.numLss.apply2(objCoerceToNumber, Lit23) != Boolean.FALSE) {
            signalRuntimeError(Format.formatToString(0, "Insert list item: Attempt to insert item ~A into the list ~A.  The minimum valid item number is 1.", objCoerceToNumber, getDisplayRepresentation(obj)), "List index smaller than 1");
        }
        int iYailListLength = yailListLength(obj) + 1;
        if (Scheme.numGrt.apply2(objCoerceToNumber, Integer.valueOf(iYailListLength)) != Boolean.FALSE) {
            signalRuntimeError(Format.formatToString(0, "Insert list item: Attempt to insert item ~A into the list ~A.  The maximum valid item number is ~A.", objCoerceToNumber, getDisplayRepresentation(obj), Integer.valueOf(iYailListLength)), "List index too large");
        }
        Object objYailListContents = yailListContents(obj);
        if (Scheme.numEqu.apply2(objCoerceToNumber, Lit23) != Boolean.FALSE) {
            setYailListContents$Ex(obj, lists.cons(obj3, objYailListContents));
            return;
        }
        Object objApply2 = AddOp.$Mn.apply2(objCoerceToNumber, Lit25);
        try {
            Object objListTail = lists.listTail(objYailListContents, ((Number) objApply2).intValue());
            try {
                ((Pair) objListTail).setCdr(lists.cons(obj3, lists.cdr.apply1(objListTail)));
            } catch (ClassCastException e) {
                throw new WrongType(e, "set-cdr!", 1, objListTail);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "list-tail", 2, objApply2);
        }
    }

    public static Object lambda16listCopy(Object obj) {
        return lists.isNull(obj) ? LList.Empty : lists.cons(lists.car.apply1(obj), lambda16listCopy(lists.cdr.apply1(obj)));
    }

    public static void yailListAppend$Ex(Object obj, Object obj2) {
        Object objYailListContents = yailListContents(obj);
        try {
            Object objListTail = lists.listTail(obj, lists.length((LList) objYailListContents));
            try {
                ((Pair) objListTail).setCdr(lambda16listCopy(yailListContents(obj2)));
            } catch (ClassCastException e) {
                throw new WrongType(e, "set-cdr!", 1, objListTail);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, PropertyTypeConstants.PROPERTY_TYPE_LENGTH, 1, objYailListContents);
        }
    }

    public static void yailListAddToList$Ex$V(Object obj, Object[] objArr) {
        yailListAppend$Ex(obj, Scheme.apply.apply2(make$Mnyail$Mnlist, LList.makeList(objArr, 0)));
    }

    public static Boolean isYailListMember(Object obj, Object obj2) {
        return lists.member(obj, yailListContents(obj2), yail$Mnequal$Qu) != Boolean.FALSE ? Boolean.TRUE : Boolean.FALSE;
    }

    public static Object yailListPickRandom(Object obj) {
        if (isYailListEmpty(obj) != Boolean.FALSE) {
            signalRuntimeError(Format.formatToString(0, "Pick random item: Attempt to pick a random element from an empty list" instanceof Object[] ? (Object[]) "Pick random item: Attempt to pick a random element from an empty list" : new Object[]{"Pick random item: Attempt to pick a random element from an empty list"}), "Invalid list operation");
        }
        return yailListGetItem(obj, randomInteger(Lit23, Integer.valueOf(yailListLength(obj))));
    }

    public static Object yailForEach(Object obj, Object obj2) throws Throwable {
        Object objCoerceToYailList = coerceToYailList(obj2);
        if (objCoerceToYailList == Lit2) {
            return signalRuntimeError(Format.formatToString(0, "The second argument to foreach is not a list.  The second argument is: ~A", getDisplayRepresentation(obj2)), "Bad list argument to foreach");
        }
        Object objYailListContents = yailListContents(objCoerceToYailList);
        while (objYailListContents != LList.Empty) {
            try {
                Pair pair = (Pair) objYailListContents;
                Scheme.applyToArgs.apply2(obj, pair.getCar());
                objYailListContents = pair.getCdr();
            } catch (ClassCastException e) {
                throw new WrongType(e, "arg0", -2, objYailListContents);
            }
        }
        return null;
    }

    public static Object yailForRange(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        Object objCoerceToNumber = coerceToNumber(obj2);
        Object objCoerceToNumber2 = coerceToNumber(obj3);
        Object objCoerceToNumber3 = coerceToNumber(obj4);
        if (objCoerceToNumber == Lit2) {
            signalRuntimeError(Format.formatToString(0, "For range: the start value -- ~A -- is not a number", getDisplayRepresentation(obj2)), "Bad start value");
        }
        if (objCoerceToNumber2 == Lit2) {
            signalRuntimeError(Format.formatToString(0, "For range: the end value -- ~A -- is not a number", getDisplayRepresentation(obj3)), "Bad end value");
        }
        if (objCoerceToNumber3 == Lit2) {
            signalRuntimeError(Format.formatToString(0, "For range: the step value -- ~A -- is not a number", getDisplayRepresentation(obj4)), "Bad step value");
        }
        return yailForRangeWithNumericCheckedArgs(obj, objCoerceToNumber, objCoerceToNumber2, objCoerceToNumber3);
    }

    @Override // gnu.expr.ModuleBody
    public Object apply4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4) {
        int i = moduleMethod.selector;
        if (i == 17) {
            return addComponentWithinRepl(obj, obj2, obj3, obj4);
        }
        if (i == 23) {
            return setAndCoerceProperty$Ex(obj, obj2, obj3, obj4);
        }
        if (i == 46) {
            return callComponentMethod(obj, obj2, obj3, obj4);
        }
        if (i == 48) {
            return callComponentMethodWithBlockingContinuation(obj, obj2, obj3, obj4);
        }
        if (i == 51) {
            return callComponentTypeMethodWithBlockingContinuation(obj, obj2, obj3, obj4);
        }
        if (i == 52) {
            return callYailPrimitive(obj, obj2, obj3, obj4);
        }
        if (i == 62) {
            return callWithCoercedArgs(obj, obj2, obj3, obj4);
        }
        if (i == 63) {
            return $PcSetAndCoerceProperty$Ex(obj, obj2, obj3, obj4);
        }
        if (i != 163) {
            return i != 164 ? super.apply4(moduleMethod, obj, obj2, obj3, obj4) : yailForRangeWithNumericCheckedArgs(obj, obj2, obj3, obj4);
        }
        return yailForRange(obj, obj2, obj3, obj4);
    }

    public static Object yailForRangeWithNumericCheckedArgs(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        Object objApply2 = Scheme.numEqu.apply2(obj4, Lit24);
        try {
            boolean zBooleanValue = ((Boolean) objApply2).booleanValue();
            if (!zBooleanValue ? !zBooleanValue : Scheme.numEqu.apply2(obj2, obj3) == Boolean.FALSE) {
                return Scheme.applyToArgs.apply2(obj, obj2);
            }
            Object objApply22 = Scheme.numLss.apply2(obj2, obj3);
            try {
                boolean zBooleanValue2 = ((Boolean) objApply22).booleanValue();
                if (zBooleanValue2) {
                    Object objApply23 = Scheme.numLEq.apply2(obj4, Lit24);
                    try {
                        zBooleanValue2 = ((Boolean) objApply23).booleanValue();
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "x", -2, objApply23);
                    }
                }
                if (!zBooleanValue2) {
                    Object objApply24 = Scheme.numGrt.apply2(obj2, obj3);
                    try {
                        boolean zBooleanValue3 = ((Boolean) objApply24).booleanValue();
                        if (zBooleanValue3) {
                            Object objApply25 = Scheme.numGEq.apply2(obj4, Lit24);
                            try {
                                zBooleanValue3 = ((Boolean) objApply25).booleanValue();
                            } catch (ClassCastException e2) {
                                throw new WrongType(e2, "x", -2, objApply25);
                            }
                        }
                        if (!zBooleanValue3) {
                            Object objApply26 = Scheme.numEqu.apply2(obj2, obj3);
                            try {
                                int i = ((objApply26 != Boolean.FALSE ? 1 : 0) + 1) & 1;
                                if (i != 0) {
                                    if (Scheme.numEqu.apply2(obj4, Lit24) != Boolean.FALSE) {
                                        return null;
                                    }
                                } else if (i != 0) {
                                    return null;
                                }
                            } catch (ClassCastException e3) {
                                throw new WrongType(e3, "x", -2, objApply26);
                            }
                        } else if (zBooleanValue3) {
                            return null;
                        }
                    } catch (ClassCastException e4) {
                        throw new WrongType(e4, "x", -2, objApply24);
                    }
                } else if (zBooleanValue2) {
                    return null;
                }
                NumberCompare numberCompare = Scheme.numLss.apply2(obj4, Lit24) != Boolean.FALSE ? Scheme.numLss : Scheme.numGrt;
                while (numberCompare.apply2(obj2, obj3) == Boolean.FALSE) {
                    Scheme.applyToArgs.apply2(obj, obj2);
                    obj2 = AddOp.$Pl.apply2(obj2, obj4);
                }
                return null;
            } catch (ClassCastException e5) {
                throw new WrongType(e5, "x", -2, objApply22);
            }
        } catch (ClassCastException e6) {
            throw new WrongType(e6, "x", -2, objApply2);
        }
    }

    public static Object lambda17loop(Object obj, Object obj2) {
        return Scheme.numGrt.apply2(obj, obj2) != Boolean.FALSE ? LList.Empty : lists.cons(obj, lambda17loop(AddOp.$Pl.apply2(obj, Lit23), obj2));
    }

    public static Object yailNumberRange(Object obj, Object obj2) {
        try {
            try {
                return kawaList$To$YailList(lambda17loop(Arithmetic.toExact(numbers.ceiling(LangObjType.coerceRealNum(obj))), Arithmetic.toExact(numbers.floor(LangObjType.coerceRealNum(obj2)))));
            } catch (ClassCastException e) {
                throw new WrongType(e, "floor", 1, obj2);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "ceiling", 1, obj);
        }
    }

    public static Object yailAlistLookup(Object obj, Object obj2, Object obj3) throws Throwable {
        androidLog(Format.formatToString(0, "List alist lookup key is  ~A and table is ~A", obj, obj2));
        for (Object objYailListContents = yailListContents(obj2); !lists.isNull(objYailListContents); objYailListContents = lists.cdr.apply1(objYailListContents)) {
            if (isPairOk(lists.car.apply1(objYailListContents)) == Boolean.FALSE) {
                return signalRuntimeError(Format.formatToString(0, "Lookup in pairs: the list ~A is not a well-formed list of pairs", getDisplayRepresentation(obj2)), "Invalid list of pairs");
            }
            if (isYailEqual(obj, lists.car.apply1(yailListContents(lists.car.apply1(objYailListContents)))) != Boolean.FALSE) {
                return lists.cadr.apply1(yailListContents(lists.car.apply1(objYailListContents)));
            }
        }
        return obj3;
    }

    public static Object isPairOk(Object obj) {
        Object objIsYailList = isYailList(obj);
        if (objIsYailList == Boolean.FALSE) {
            return objIsYailList;
        }
        Object objYailListContents = yailListContents(obj);
        try {
            return lists.length((LList) objYailListContents) == 2 ? Boolean.TRUE : Boolean.FALSE;
        } catch (ClassCastException e) {
            throw new WrongType(e, PropertyTypeConstants.PROPERTY_TYPE_LENGTH, 1, objYailListContents);
        }
    }

    public static Object yailListJoinWithSeparator(Object obj, Object obj2) {
        return joinStrings(yailListContents(obj), obj2);
    }

    public static YailDictionary makeYailDictionary$V(Object[] objArr) {
        return YailDictionary.makeDictionary(LList.makeList(objArr, 0));
    }

    @Override // gnu.expr.ModuleBody
    public Object applyN(ModuleMethod moduleMethod, Object[] objArr) {
        int i = moduleMethod.selector;
        if (i == 18) {
            return call$MnInitializeOfComponents$V(objArr);
        }
        if (i == 47) {
            return callComponentMethodWithContinuation(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
        }
        if (i == 144) {
            return makeYailList$V(objArr);
        }
        if (i == 159) {
            Object obj = objArr[0];
            int length = objArr.length - 1;
            Object[] objArr2 = new Object[length];
            while (true) {
                length--;
                if (length < 0) {
                    yailListAddToList$Ex$V(obj, objArr2);
                    return Values.empty;
                }
                objArr2[length] = objArr[length + 1];
            }
        } else {
            if (i == 169) {
                return makeYailDictionary$V(objArr);
            }
            if (i == 27) {
                return setAndCoercePropertyAndCheck$Ex(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
            }
            if (i == 28) {
                return symbolAppend$V(objArr);
            }
            if (i == 44) {
                return lambda26(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
            }
            if (i != 45) {
                if (i == 49) {
                    return callComponentTypeMethod(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
                }
                if (i == 50) {
                    return callComponentTypeMethodWithContinuation(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
                }
                if (i == 99) {
                    return processAndDelayed$V(objArr);
                }
                if (i == 100) {
                    return processOrDelayed$V(objArr);
                }
                return super.applyN(moduleMethod, objArr);
            }
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            int length2 = objArr.length - 2;
            Object[] objArr3 = new Object[length2];
            while (true) {
                length2--;
                if (length2 < 0) {
                    return lambda27$V(obj2, obj3, objArr3);
                }
                objArr3[length2] = objArr[length2 + 2];
            }
        }
    }

    public static YailList makeDictionaryPair(Object obj, Object obj2) {
        return makeYailList$V(new Object[]{obj, obj2});
    }

    public static Object yailDictionarySetPair(Object obj, Object obj2, Object obj3) {
        return ((YailDictionary) obj2).put(obj, obj3);
    }

    public static Object yailDictionaryDeletePair(Object obj, Object obj2) {
        return ((YailDictionary) obj).remove(obj2);
    }

    public static Object yailDictionaryLookup(Object obj, Object obj2, Object obj3) throws Throwable {
        Object objYailAlistLookup;
        if (obj2 instanceof YailList) {
            objYailAlistLookup = yailAlistLookup(obj, obj2, obj3);
        } else {
            objYailAlistLookup = obj2 instanceof YailDictionary ? ((YailDictionary) obj2).get(obj) : obj3;
        }
        if (objYailAlistLookup != null) {
            return objYailAlistLookup;
        }
        if (isEnum(obj) != Boolean.FALSE) {
            obj3 = yailDictionaryLookup(sanitizeComponentData(Scheme.applyToArgs.apply1(GetNamedPart.getNamedPart.apply2(obj, Lit17))), obj2, obj3);
        }
        return obj3;
    }

    public static Object yailDictionaryRecursiveLookup(Object obj, Object obj2, Object obj3) {
        YailDictionary yailDictionary = (YailDictionary) obj2;
        Object objYailListContents = yailListContents(obj);
        try {
            Object objectAtKeyPath = yailDictionary.getObjectAtKeyPath((List) objYailListContents);
            return objectAtKeyPath == null ? obj3 : objectAtKeyPath;
        } catch (ClassCastException e) {
            throw new WrongType(e, "com.google.appinventor.components.runtime.util.YailDictionary.getObjectAtKeyPath(java.util.List)", 2, objYailListContents);
        }
    }

    public static YailList yailDictionaryWalk(Object obj, Object obj2) {
        try {
            YailObject yailObject = (YailObject) obj2;
            Object objYailListContents = yailListContents(obj);
            try {
                return YailList.makeList((List) YailDictionary.walkKeyPath(yailObject, (List) objYailListContents));
            } catch (ClassCastException e) {
                throw new WrongType(e, "com.google.appinventor.components.runtime.util.YailDictionary.walkKeyPath(com.google.appinventor.components.runtime.util.YailObject,java.util.List)", 2, objYailListContents);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "com.google.appinventor.components.runtime.util.YailDictionary.walkKeyPath(com.google.appinventor.components.runtime.util.YailObject,java.util.List)", 1, obj2);
        }
    }

    public static Object yailDictionaryRecursiveSet(Object obj, Object obj2, Object obj3) {
        return Scheme.applyToArgs.apply3(GetNamedPart.getNamedPart.apply2(obj2, Lit42), yailListContents(obj), obj3);
    }

    public static YailList yailDictionaryGetKeys(Object obj) {
        return YailList.makeList((Set) ((YailDictionary) obj).keySet());
    }

    public static YailList yailDictionaryGetValues(Object obj) {
        return YailList.makeList(((YailDictionary) obj).values());
    }

    public static boolean yailDictionaryIsKeyIn(Object obj, Object obj2) {
        return ((YailDictionary) obj2).containsKey(obj);
    }

    public static int yailDictionaryLength(Object obj) {
        return ((YailDictionary) obj).size();
    }

    public static Object yailDictionaryAlistToDict(Object obj) throws Throwable {
        Object objYailListContents = yailListContents(obj);
        while (true) {
            if (!lists.isNull(objYailListContents)) {
                if (isPairOk(lists.car.apply1(objYailListContents)) == Boolean.FALSE) {
                    signalRuntimeError(Format.formatToString(0, "List of pairs to dict: the list ~A is not a well-formed list of pairs", getDisplayRepresentation(obj)), "Invalid list of pairs");
                    break;
                }
                objYailListContents = lists.cdr.apply1(objYailListContents);
            }
        }
        try {
            return YailDictionary.alistToDict((YailList) obj);
        } catch (ClassCastException e) {
            throw new WrongType(e, "com.google.appinventor.components.runtime.util.YailDictionary.alistToDict(com.google.appinventor.components.runtime.util.YailList)", 1, obj);
        }
    }

    public static Object yailDictionaryDictToAlist(Object obj) {
        try {
            return YailDictionary.dictToAlist((YailDictionary) obj);
        } catch (ClassCastException e) {
            throw new WrongType(e, "com.google.appinventor.components.runtime.util.YailDictionary.dictToAlist(com.google.appinventor.components.runtime.util.YailDictionary)", 1, obj);
        }
    }

    public static Object yailDictionaryCopy(Object obj) {
        return ((YailDictionary) obj).clone();
    }

    public static void yailDictionaryCombineDicts(Object obj, Object obj2) {
        try {
            ((YailDictionary) obj).putAll((Map) obj2);
        } catch (ClassCastException e) {
            throw new WrongType(e, "com.google.appinventor.components.runtime.util.YailDictionary.putAll(java.util.Map)", 2, obj2);
        }
    }

    public static Object isYailDictionary(Object obj) {
        return obj instanceof YailDictionary ? Boolean.TRUE : Boolean.FALSE;
    }

    public static Object makeDisjunct(Object obj) throws Throwable {
        if (lists.isNull(lists.cdr.apply1(obj))) {
            Object objApply1 = lists.car.apply1(obj);
            return Pattern.quote(objApply1 != null ? objApply1.toString() : null);
        }
        Object[] objArr = new Object[2];
        Object objApply12 = lists.car.apply1(obj);
        objArr[0] = Pattern.quote(objApply12 != null ? objApply12.toString() : null);
        objArr[1] = strings.stringAppend("|", makeDisjunct(lists.cdr.apply1(obj)));
        return strings.stringAppend(objArr);
    }

    public static Object array$To$List(Object obj) {
        try {
            return insertYailListHeader(LList.makeList((Object[]) obj, 0));
        } catch (ClassCastException e) {
            throw new WrongType(e, "gnu.lists.LList.makeList(java.lang.Object[],int)", 1, obj);
        }
    }

    public static int stringStartsAt(Object obj, Object obj2) {
        return obj.toString().indexOf(obj2.toString()) + 1;
    }

    public static Boolean stringContains(Object obj, Object obj2) {
        return stringStartsAt(obj, obj2) == 0 ? Boolean.FALSE : Boolean.TRUE;
    }

    public static Object stringContainsAny(Object obj, Object obj2) throws Throwable {
        for (Object objYailListContents = yailListContents(obj2); !lists.isNull(objYailListContents); objYailListContents = lists.cdr.apply1(objYailListContents)) {
            Boolean boolStringContains = stringContains(obj, lists.car.apply1(objYailListContents));
            if (boolStringContains != Boolean.FALSE) {
                return boolStringContains;
            }
        }
        return Boolean.FALSE;
    }

    public static Object stringContainsAll(Object obj, Object obj2) throws Throwable {
        for (Object objYailListContents = yailListContents(obj2); !lists.isNull(objYailListContents); objYailListContents = lists.cdr.apply1(objYailListContents)) {
            Boolean boolStringContains = stringContains(obj, lists.car.apply1(objYailListContents));
            if (boolStringContains == Boolean.FALSE) {
                return boolStringContains;
            }
        }
        return Boolean.TRUE;
    }

    public static Object stringSplitAtFirst(Object obj, Object obj2) {
        return array$To$List(obj.toString().split(Pattern.quote(obj2 == null ? null : obj2.toString()), 2));
    }

    public static Object stringSplitAtFirstOfAny(Object obj, Object obj2) throws Throwable {
        if (lists.isNull(yailListContents(obj2))) {
            return signalRuntimeError("split at first of any: The list of places to split at is empty.", "Invalid text operation");
        }
        String string = obj.toString();
        Object objMakeDisjunct = makeDisjunct(yailListContents(obj2));
        return array$To$List(string.split(objMakeDisjunct == null ? null : objMakeDisjunct.toString(), 2));
    }

    public static Object stringSplit(Object obj, Object obj2) {
        return array$To$List(obj.toString().split(Pattern.quote(obj2 == null ? null : obj2.toString())));
    }

    public static Object stringSplitAtAny(Object obj, Object obj2) throws Throwable {
        if (lists.isNull(yailListContents(obj2))) {
            return signalRuntimeError("split at any: The list of places to split at is empty.", "Invalid text operation");
        }
        String string = obj.toString();
        Object objMakeDisjunct = makeDisjunct(yailListContents(obj2));
        return array$To$List(string.split(objMakeDisjunct == null ? null : objMakeDisjunct.toString(), -1));
    }

    public static Object stringSplitAtSpaces(Object obj) {
        return array$To$List(obj.toString().trim().split("\\s+", -1));
    }

    public static Object stringSubstring(Object obj, Object obj2, Object obj3) throws Throwable {
        try {
            int iStringLength = strings.stringLength((CharSequence) obj);
            if (Scheme.numLss.apply2(obj2, Lit23) != Boolean.FALSE) {
                return signalRuntimeError(Format.formatToString(0, "Segment: Start is less than 1 (~A).", obj2), "Invalid text operation");
            }
            if (Scheme.numLss.apply2(obj3, Lit24) != Boolean.FALSE) {
                return signalRuntimeError(Format.formatToString(0, "Segment: Length is negative (~A).", obj3), "Invalid text operation");
            }
            if (Scheme.numGrt.apply2(AddOp.$Pl.apply2(AddOp.$Mn.apply2(obj2, Lit23), obj3), Integer.valueOf(iStringLength)) != Boolean.FALSE) {
                return signalRuntimeError(Format.formatToString(0, "Segment: Start (~A) + length (~A) - 1 exceeds text length (~A).", obj2, obj3, Integer.valueOf(iStringLength)), "Invalid text operation");
            }
            try {
                CharSequence charSequence = (CharSequence) obj;
                Object objApply2 = AddOp.$Mn.apply2(obj2, Lit23);
                try {
                    int iIntValue = ((Number) objApply2).intValue();
                    Object objApply22 = AddOp.$Pl.apply2(AddOp.$Mn.apply2(obj2, Lit23), obj3);
                    try {
                        return strings.substring(charSequence, iIntValue, ((Number) objApply22).intValue());
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "substring", 3, objApply22);
                    }
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "substring", 2, objApply2);
                }
            } catch (ClassCastException e3) {
                throw new WrongType(e3, "substring", 1, obj);
            }
        } catch (ClassCastException e4) {
            throw new WrongType(e4, "string-length", 1, obj);
        }
    }

    public static String stringTrim(Object obj) {
        return obj.toString().trim();
    }

    @Override // gnu.expr.ModuleBody
    public Object apply3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3) throws Throwable {
        switch (moduleMethod.selector) {
            case 26:
                return getPropertyAndCheck(obj, obj2, obj3);
            case 42:
                return lambda25(obj, obj2, obj3);
            case 54:
                return sanitizeReturnValue(obj, obj2, obj3);
            case 60:
                return signalRuntimeFormError(obj, obj2, obj3);
            case 64:
                return $PcSetSubformLayoutProperty$Ex(obj, obj2, obj3);
            case 67:
                return coerceArgs(obj, obj2, obj3);
            case 155:
                yailListSetItem$Ex(obj, obj2, obj3);
                return Values.empty;
            case 157:
                yailListInsertItem$Ex(obj, obj2, obj3);
                return Values.empty;
            case 166:
                return yailAlistLookup(obj, obj2, obj3);
            case 171:
                return yailDictionarySetPair(obj, obj2, obj3);
            case 173:
                return yailDictionaryLookup(obj, obj2, obj3);
            case 174:
                return yailDictionaryRecursiveLookup(obj, obj2, obj3);
            case 176:
                return yailDictionaryRecursiveSet(obj, obj2, obj3);
            case 197:
                return stringSubstring(obj, obj2, obj3);
            case 199:
                return stringReplaceAll(obj, obj2, obj3);
            default:
                return super.apply3(moduleMethod, obj, obj2, obj3);
        }
    }

    public static Object stringReplaceAll(Object obj, Object obj2, Object obj3) {
        return obj.toString().replaceAll(Pattern.quote(obj2.toString()), obj3.toString());
    }

    public static Object isStringEmpty(Object obj) {
        try {
            return strings.stringLength((CharSequence) obj) == 0 ? Boolean.TRUE : Boolean.FALSE;
        } catch (ClassCastException e) {
            throw new WrongType(e, "string-length", 1, obj);
        }
    }

    public static Object textDeobfuscate(Object obj, Object obj2) throws Throwable {
        frame8 frame8Var = new frame8();
        frame8Var.text = obj;
        frame8Var.lc = obj2;
        ModuleMethod moduleMethod = frame8Var.cont$Fn16;
        CallCC.callcc.apply1(frame8Var.cont$Fn16);
        Object objApply2 = Lit24;
        LList lListCons = LList.Empty;
        Object obj3 = frame8Var.text;
        try {
            Integer numValueOf = Integer.valueOf(strings.stringLength((CharSequence) obj3));
            while (true) {
                NumberCompare numberCompare = Scheme.numGEq;
                Object obj4 = frame8Var.text;
                try {
                    if (numberCompare.apply2(objApply2, Integer.valueOf(strings.stringLength((CharSequence) obj4))) != Boolean.FALSE) {
                        try {
                            break;
                        } catch (ClassCastException e) {
                            throw new WrongType(e, "reverse", 1, lListCons);
                        }
                    }
                    Object obj5 = frame8Var.text;
                    try {
                        try {
                            int iIntValue = Char.make(strings.stringRef((CharSequence) obj5, ((Number) objApply2).intValue())).intValue();
                            Object objApply22 = BitwiseOp.and.apply2(BitwiseOp.ior.apply2(BitwiseOp.ashiftl.apply2(BitwiseOp.and.apply2(BitwiseOp.xor.apply2(Integer.valueOf(iIntValue >> 8), objApply2), Lit43), Lit44), BitwiseOp.and.apply2(BitwiseOp.xor.apply2(Integer.valueOf(iIntValue), AddOp.$Mn.apply2(numValueOf, objApply2)), Lit43)), Lit43);
                            BitwiseOp bitwiseOp = BitwiseOp.and;
                            BitwiseOp bitwiseOp2 = BitwiseOp.xor;
                            Object obj6 = frame8Var.lc;
                            try {
                                try {
                                    lListCons = lists.cons(bitwiseOp.apply2(bitwiseOp2.apply2(objApply22, Integer.valueOf(Char.make(strings.stringRef((CharSequence) obj6, ((Number) objApply2).intValue())).intValue())), Lit43), lListCons);
                                    objApply2 = AddOp.$Pl.apply2(Lit23, objApply2);
                                } catch (ClassCastException e2) {
                                    throw new WrongType(e2, "string-ref", 2, objApply2);
                                }
                            } catch (ClassCastException e3) {
                                throw new WrongType(e3, "string-ref", 1, obj6);
                            }
                        } catch (ClassCastException e4) {
                            throw new WrongType(e4, "string-ref", 2, objApply2);
                        }
                    } catch (ClassCastException e5) {
                        throw new WrongType(e5, "string-ref", 1, obj5);
                    }
                } catch (ClassCastException e6) {
                    throw new WrongType(e6, "string-length", 1, obj4);
                }
            }
            Object objReverse = lists.reverse(lListCons);
            Object objMake = LList.Empty;
            while (objReverse != LList.Empty) {
                try {
                    Pair pair = (Pair) objReverse;
                    Object cdr = pair.getCdr();
                    Object car = pair.getCar();
                    try {
                        objMake = Pair.make(Char.make(((Number) car).intValue()), objMake);
                        objReverse = cdr;
                    } catch (ClassCastException e7) {
                        throw new WrongType(e7, "integer->char", 1, car);
                    }
                } catch (ClassCastException e8) {
                    throw new WrongType(e8, "arg0", -2, objReverse);
                }
            }
            return strings.list$To$String(LList.reverseInPlace(objMake));
        } catch (ClassCastException e9) {
            throw new WrongType(e9, "string-length", 1, obj3);
        }
    }

    /* compiled from: runtime5309383982059515266.scm */
    public class frame8 extends ModuleBody {
        final ModuleMethod cont$Fn16 = new ModuleMethod(this, 13, runtime.Lit45, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        Object lc;
        Object text;

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            return moduleMethod.selector == 13 ? lambda18cont(obj) : super.apply1(moduleMethod, obj);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            if (moduleMethod.selector != 13) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }

        public Object lambda18cont(Object obj) {
            while (true) {
                Object obj2 = this.lc;
                try {
                    int iStringLength = strings.stringLength((CharSequence) obj2);
                    Object obj3 = this.text;
                    try {
                        if (iStringLength >= strings.stringLength((CharSequence) obj3)) {
                            return null;
                        }
                        Object obj4 = this.lc;
                        this.lc = strings.stringAppend(obj4, obj4);
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "string-length", 1, obj3);
                    }
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "string-length", 1, obj2);
                }
            }
        }
    }

    public static String stringReplaceMappingsDictionary(Object obj, Object obj2) {
        try {
            return JavaStringUtils.replaceAllMappingsDictionaryOrder(obj == null ? null : obj.toString(), (Map) obj2);
        } catch (ClassCastException e) {
            throw new WrongType(e, "com.google.appinventor.components.runtime.util.JavaStringUtils.replaceAllMappingsDictionaryOrder(java.lang.String,java.util.Map)", 2, obj2);
        }
    }

    public static String stringReplaceMappingsLongestString(Object obj, Object obj2) {
        try {
            return JavaStringUtils.replaceAllMappingsLongestStringOrder(obj == null ? null : obj.toString(), (Map) obj2);
        } catch (ClassCastException e) {
            throw new WrongType(e, "com.google.appinventor.components.runtime.util.JavaStringUtils.replaceAllMappingsLongestStringOrder(java.lang.String,java.util.Map)", 2, obj2);
        }
    }

    public static String stringReplaceMappingsEarliestOccurrence(Object obj, Object obj2) {
        try {
            return JavaStringUtils.replaceAllMappingsEarliestOccurrenceOrder(obj == null ? null : obj.toString(), (Map) obj2);
        } catch (ClassCastException e) {
            throw new WrongType(e, "com.google.appinventor.components.runtime.util.JavaStringUtils.replaceAllMappingsEarliestOccurrenceOrder(java.lang.String,java.util.Map)", 2, obj2);
        }
    }

    public static Number makeExactYailInteger(Object obj) throws Throwable {
        Object objCoerceToNumber = coerceToNumber(obj);
        try {
            return numbers.exact(numbers.round(LangObjType.coerceRealNum(objCoerceToNumber)));
        } catch (ClassCastException e) {
            throw new WrongType(e, "round", 1, objCoerceToNumber);
        }
    }

    public static Object makeColor(Object obj) throws Throwable {
        Number numberMakeExactYailInteger;
        Number numberMakeExactYailInteger2 = makeExactYailInteger(yailListGetItem(obj, Lit23));
        Number numberMakeExactYailInteger3 = makeExactYailInteger(yailListGetItem(obj, Lit25));
        Number numberMakeExactYailInteger4 = makeExactYailInteger(yailListGetItem(obj, Lit48));
        if (yailListLength(obj) <= 3) {
            Object obj2 = $Stalpha$Mnopaque$St;
            try {
                numberMakeExactYailInteger = (Number) obj2;
            } catch (ClassCastException e) {
                throw new WrongType(e, "alpha", -2, obj2);
            }
        } else {
            numberMakeExactYailInteger = makeExactYailInteger(yailListGetItem(obj, Lit49));
        }
        return BitwiseOp.ior.apply2(BitwiseOp.ior.apply2(BitwiseOp.ior.apply2(BitwiseOp.ashiftl.apply2(BitwiseOp.and.apply2(numberMakeExactYailInteger, $Stmax$Mncolor$Mncomponent$St), $Stcolor$Mnalpha$Mnposition$St), BitwiseOp.ashiftl.apply2(BitwiseOp.and.apply2(numberMakeExactYailInteger2, $Stmax$Mncolor$Mncomponent$St), $Stcolor$Mnred$Mnposition$St)), BitwiseOp.ashiftl.apply2(BitwiseOp.and.apply2(numberMakeExactYailInteger3, $Stmax$Mncolor$Mncomponent$St), $Stcolor$Mngreen$Mnposition$St)), BitwiseOp.ashiftl.apply2(BitwiseOp.and.apply2(numberMakeExactYailInteger4, $Stmax$Mncolor$Mncomponent$St), $Stcolor$Mnblue$Mnposition$St));
    }

    public static Object splitColor(Object obj) throws Throwable {
        Number numberMakeExactYailInteger = makeExactYailInteger(obj);
        return kawaList$To$YailList(LList.list4(BitwiseOp.and.apply2(BitwiseOp.ashiftr.apply2(numberMakeExactYailInteger, $Stcolor$Mnred$Mnposition$St), $Stmax$Mncolor$Mncomponent$St), BitwiseOp.and.apply2(BitwiseOp.ashiftr.apply2(numberMakeExactYailInteger, $Stcolor$Mngreen$Mnposition$St), $Stmax$Mncolor$Mncomponent$St), BitwiseOp.and.apply2(BitwiseOp.ashiftr.apply2(numberMakeExactYailInteger, $Stcolor$Mnblue$Mnposition$St), $Stmax$Mncolor$Mncomponent$St), BitwiseOp.and.apply2(BitwiseOp.ashiftr.apply2(numberMakeExactYailInteger, $Stcolor$Mnalpha$Mnposition$St), $Stmax$Mncolor$Mncomponent$St)));
    }

    public static void closeScreen() {
        Form.finishActivity();
    }

    public static void closeApplication() {
        Form.finishApplication();
    }

    public static void openAnotherScreen(Object obj) throws Throwable {
        Object objCoerceToString = coerceToString(obj);
        Form.switchForm(objCoerceToString == null ? null : objCoerceToString.toString());
    }

    public static void openAnotherScreenWithStartValue(Object obj, Object obj2) throws Throwable {
        Object objCoerceToString = coerceToString(obj);
        Form.switchFormWithStartValue(objCoerceToString == null ? null : objCoerceToString.toString(), obj2);
    }

    public static Object getStartValue() {
        return sanitizeComponentData(Form.getStartValue());
    }

    public static void closeScreenWithValue(Object obj) {
        Form.finishActivityWithResult(obj);
    }

    public static String getPlainStartText() {
        return Form.getStartText();
    }

    public static void closeScreenWithPlainText(Object obj) {
        Form.finishActivityWithTextResult(obj == null ? null : obj.toString());
    }

    public static String getServerAddressFromWifi() throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        Object slotValue = SlotGet.getSlotValue(false, Scheme.applyToArgs.apply1(GetNamedPart.getNamedPart.apply2(((Context) $Stthis$Mnform$St).getSystemService(Context.WIFI_SERVICE), Lit51)), "ipAddress", "ipAddress", "getIpAddress", "isIpAddress", Scheme.instance);
        try {
            return Formatter.formatIpAddress(((Number) slotValue).intValue());
        } catch (ClassCastException e) {
            throw new WrongType(e, "android.text.format.Formatter.formatIpAddress(int)", 1, slotValue);
        }
    }

    public static Object inUi(Object obj, Object obj2) {
        frame9 frame9Var = new frame9();
        frame9Var.blockid = obj;
        frame9Var.promise = obj2;
        $Stthis$Mnis$Mnthe$Mnrepl$St = Boolean.TRUE;
        return Scheme.applyToArgs.apply2(GetNamedPart.getNamedPart.apply2($Stui$Mnhandler$St, Lit52), thread.runnable(frame9Var.lambda$Fn17));
    }

    /* compiled from: runtime5309383982059515266.scm */
    public class frame9 extends ModuleBody {
        Object blockid;
        final ModuleMethod lambda$Fn17;
        Object promise;

        public frame9() {
            ModuleMethod moduleMethod = new ModuleMethod(this, 14, null, 0);
            moduleMethod.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:3060");
            this.lambda$Fn17 = moduleMethod;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply0(ModuleMethod moduleMethod) {
            return moduleMethod.selector == 14 ? lambda19() : super.apply0(moduleMethod);
        }

        @Override // gnu.expr.ModuleBody
        public int match0(ModuleMethod moduleMethod, CallContext callContext) {
            if (moduleMethod.selector != 14) {
                return super.match0(moduleMethod, callContext);
            }
            callContext.proc = moduleMethod;
            callContext.pc = 0;
            return 0;
        }

        Object lambda19() {
            Pair pairList2;
            String message;
            Object obj = this.blockid;
            try {
                try {
                    try {
                        pairList2 = LList.list2("OK", runtime.getDisplayRepresentation(misc.force(this.promise)));
                    } catch (PermissionException e) {
                        e.printStackTrace();
                        pairList2 = LList.list2("NOK", strings.stringAppend("Failed due to missing permission: ", e.getPermissionNeeded()));
                    }
                } catch (StopBlocksExecution unused) {
                    pairList2 = LList.list2("OK", Boolean.FALSE);
                } catch (YailRuntimeError e2) {
                    runtime.androidLog(e2.getMessage());
                    pairList2 = LList.list2("NOK", e2.getMessage());
                }
            } catch (Throwable th) {
                runtime.androidLog(th.getMessage());
                th.printStackTrace();
                if (th instanceof Error) {
                    message = th.toString();
                } else {
                    message = th.getMessage();
                }
                pairList2 = LList.list2("NOK", message);
            }
            return runtime.sendToBlock(obj, pairList2);
        }
    }

    public static Object sendToBlock(Object obj, Object obj2) throws Throwable {
        Object objApply1 = lists.car.apply1(obj2);
        Object objApply12 = lists.cadr.apply1(obj2);
        RetValManager.appendReturnValue(obj == null ? null : obj.toString(), objApply1 == null ? null : objApply1.toString(), objApply12 != null ? objApply12.toString() : null);
        return Values.empty;
    }

    public static Object clearCurrentForm() throws Throwable {
        if ($Stthis$Mnform$St == null) {
            return Values.empty;
        }
        clearInitThunks();
        resetCurrentFormEnvironment();
        EventDispatcher.unregisterAllEventsForDelegation();
        return Invoke.invoke.apply2($Stthis$Mnform$St, "clear");
    }

    public static Object setFormName(Object obj) {
        return Invoke.invoke.apply3($Stthis$Mnform$St, "setFormName", obj);
    }

    public static Object removeComponent(Object obj) {
        try {
            SimpleSymbol simpleSymbolString$To$Symbol = misc.string$To$Symbol((CharSequence) obj);
            Object objLookupInCurrentFormEnvironment = lookupInCurrentFormEnvironment(simpleSymbolString$To$Symbol);
            deleteFromCurrentFormEnvironment(simpleSymbolString$To$Symbol);
            return $Stthis$Mnform$St != null ? Invoke.invoke.apply3($Stthis$Mnform$St, "deleteComponent", objLookupInCurrentFormEnvironment) : Values.empty;
        } catch (ClassCastException e) {
            throw new WrongType(e, "string->symbol", 1, obj);
        }
    }

    @Override // gnu.expr.ModuleBody
    public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) throws Throwable {
        int i = moduleMethod.selector;
        if (i == 33) {
            try {
                return addToCurrentFormEnvironment((Symbol) obj, obj2);
            } catch (ClassCastException e) {
                throw new WrongType(e, "add-to-current-form-environment", 1, obj);
            }
        }
        if (i == 34) {
            try {
                return lookupInCurrentFormEnvironment((Symbol) obj, obj2);
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "lookup-in-current-form-environment", 1, obj);
            }
        }
        if (i == 83) {
            return joinStrings(obj, obj2);
        }
        if (i == 84) {
            return stringReplace(obj, obj2);
        }
        if (i == 95) {
            return isYailEqual(obj, obj2);
        }
        if (i == 96) {
            return isYailAtomicEqual(obj, obj2);
        }
        if (i == 153) {
            return yailListIndex(obj, obj2);
        }
        if (i == 154) {
            return yailListGetItem(obj, obj2);
        }
        if (i == 217) {
            return inUi(obj, obj2);
        }
        if (i != 218) {
            switch (i) {
                case 19:
                    return addInitThunk(obj, obj2);
                case 24:
                    return getProperty$1(obj, obj2);
                case 59:
                    return signalRuntimeError(obj, obj2);
                case 65:
                    return generateRuntimeTypeError(obj, obj2);
                case 68:
                    return coerceArg(obj, obj2);
                case 71:
                    return coerceToEnum(obj, obj2);
                case 75:
                    return coerceToComponentOfType(obj, obj2);
                case 98:
                    return isYailNotEqual(obj, obj2) ? Boolean.TRUE : Boolean.FALSE;
                case 106:
                    return randomInteger(obj, obj2);
                case 108:
                    return yailDivide(obj, obj2);
                case 119:
                    return atan2Degrees(obj, obj2);
                case 124:
                    return formatAsDecimal(obj, obj2);
                case 139:
                    setYailListContents$Ex(obj, obj2);
                    return Values.empty;
                case 156:
                    yailListRemoveItem$Ex(obj, obj2);
                    return Values.empty;
                case 158:
                    yailListAppend$Ex(obj, obj2);
                    return Values.empty;
                case ComponentConstants.TEXTBOX_PREFERRED_WIDTH /* 160 */:
                    return isYailListMember(obj, obj2);
                case 162:
                    return yailForEach(obj, obj2);
                case 165:
                    return yailNumberRange(obj, obj2);
                case 168:
                    return yailListJoinWithSeparator(obj, obj2);
                case 170:
                    return makeDictionaryPair(obj, obj2);
                case 172:
                    return yailDictionaryDeletePair(obj, obj2);
                case 175:
                    return yailDictionaryWalk(obj, obj2);
                case 179:
                    return yailDictionaryIsKeyIn(obj, obj2) ? Boolean.TRUE : Boolean.FALSE;
                case 184:
                    yailDictionaryCombineDicts(obj, obj2);
                    return Values.empty;
                case 211:
                    openAnotherScreenWithStartValue(obj, obj2);
                    return Values.empty;
                case 222:
                    return renameComponent(obj, obj2);
                default:
                    switch (i) {
                        case 37:
                            try {
                                try {
                                    return renameInCurrentFormEnvironment((Symbol) obj, (Symbol) obj2);
                                } catch (ClassCastException e3) {
                                    throw new WrongType(e3, "rename-in-current-form-environment", 2, obj2);
                                }
                            } catch (ClassCastException e4) {
                                throw new WrongType(e4, "rename-in-current-form-environment", 1, obj);
                            }
                        case 38:
                            try {
                                return addGlobalVarToCurrentFormEnvironment((Symbol) obj, obj2);
                            } catch (ClassCastException e5) {
                                throw new WrongType(e5, "add-global-var-to-current-form-environment", 1, obj);
                            }
                        case 39:
                            try {
                                return lookupGlobalVarInCurrentFormEnvironment((Symbol) obj, obj2);
                            } catch (ClassCastException e6) {
                                throw new WrongType(e6, "lookup-global-var-in-current-form-environment", 1, obj);
                            }
                        default:
                            switch (i) {
                                case 188:
                                    return Integer.valueOf(stringStartsAt(obj, obj2));
                                case FullScreenVideoUtil.FULLSCREEN_VIDEO_DIALOG_FLAG /* 189 */:
                                    return stringContains(obj, obj2);
                                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SEEK /* 190 */:
                                    return stringContainsAny(obj, obj2);
                                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PLAY /* 191 */:
                                    return stringContainsAll(obj, obj2);
                                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE /* 192 */:
                                    return stringSplitAtFirst(obj, obj2);
                                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_STOP /* 193 */:
                                    return stringSplitAtFirstOfAny(obj, obj2);
                                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SOURCE /* 194 */:
                                    return stringSplit(obj, obj2);
                                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN /* 195 */:
                                    return stringSplitAtAny(obj, obj2);
                                default:
                                    switch (i) {
                                        case ErrorMessages.ERROR_CAMERA_NO_IMAGE_RETURNED /* 201 */:
                                            return textDeobfuscate(obj, obj2);
                                        case ErrorMessages.ERROR_NO_CAMERA_PERMISSION /* 202 */:
                                            return stringReplaceMappingsDictionary(obj, obj2);
                                        case 203:
                                            return stringReplaceMappingsLongestString(obj, obj2);
                                        case 204:
                                            return stringReplaceMappingsEarliestOccurrence(obj, obj2);
                                        default:
                                            return super.apply2(moduleMethod, obj, obj2);
                                    }
                            }
                    }
            }
        }
        return sendToBlock(obj, obj2);
    }

    public static Object renameComponent(Object obj, Object obj2) {
        try {
            try {
                return renameInCurrentFormEnvironment(misc.string$To$Symbol((CharSequence) obj), misc.string$To$Symbol((CharSequence) obj2));
            } catch (ClassCastException e) {
                throw new WrongType(e, "string->symbol", 1, obj2);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "string->symbol", 1, obj);
        }
    }

    public static void initRuntime() {
        setThisForm();
        $Stui$Mnhandler$St = new Handler();
    }

    @Override // gnu.expr.ModuleBody
    public Object apply0(ModuleMethod moduleMethod) throws Throwable {
        int i = moduleMethod.selector;
        if (i == 21) {
            clearInitThunks();
            return Values.empty;
        }
        if (i == 41) {
            resetCurrentFormEnvironment();
            return Values.empty;
        }
        if (i == 105) {
            return Double.valueOf(randomFraction());
        }
        if (i == 212) {
            return getStartValue();
        }
        if (i == 214) {
            return getPlainStartText();
        }
        if (i == 216) {
            return getServerAddressFromWifi();
        }
        if (i == 219) {
            return clearCurrentForm();
        }
        if (i == 208) {
            closeScreen();
            return Values.empty;
        }
        if (i == 209) {
            closeApplication();
            return Values.empty;
        }
        if (i == 223) {
            initRuntime();
            return Values.empty;
        }
        if (i != 224) {
            return super.apply0(moduleMethod);
        }
        setThisForm();
        return Values.empty;
    }

    public static void setThisForm() {
        $Stthis$Mnform$St = Form.getActiveForm();
    }

    public static Object clarify(Object obj) {
        return clarify1(yailListContents(obj));
    }

    public static Object clarify1(Object obj) {
        String strApply1;
        if (lists.isNull(obj)) {
            return LList.Empty;
        }
        if (IsEqual.apply(lists.car.apply1(obj), "")) {
            strApply1 = "<empty>";
        } else {
            strApply1 = IsEqual.apply(lists.car.apply1(obj), " ") ? "<space>" : lists.car.apply1(obj);
        }
        return lists.cons(strApply1, clarify1(lists.cdr.apply1(obj)));
    }
}
