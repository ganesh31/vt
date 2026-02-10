package com.niotron.tmk_june.vt118;

import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.fragment.app.FragmentTransaction;
import com.google.appinventor.components.common.FacebookBannerSize;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.ActivityStarter;
import com.google.appinventor.components.runtime.AppInventorCompatActivity;
import com.google.appinventor.components.runtime.Button;
import com.google.appinventor.components.runtime.Clock;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.EventDispatcher;
import com.google.appinventor.components.runtime.FacebookBannerAd;
import com.google.appinventor.components.runtime.Form;
import com.google.appinventor.components.runtime.HandlesEventDispatching;
import com.google.appinventor.components.runtime.HorizontalArrangement;
import com.google.appinventor.components.runtime.HtmlParser;
import com.google.appinventor.components.runtime.Label;
import com.google.appinventor.components.runtime.NiotronCardView;
import com.google.appinventor.components.runtime.NiotronLinearProgressBar;
import com.google.appinventor.components.runtime.Notifier;
import com.google.appinventor.components.runtime.TinyDB;
import com.google.appinventor.components.runtime.VerticalArrangement;
import com.google.appinventor.components.runtime.Web;
import com.google.appinventor.components.runtime.WebViewer;
import com.google.appinventor.components.runtime.errors.PermissionException;
import com.google.appinventor.components.runtime.errors.StopBlocksExecution;
import com.google.appinventor.components.runtime.errors.YailRuntimeError;
import com.google.appinventor.components.runtime.util.RetValManager;
import com.google.appinventor.components.runtime.util.RuntimeErrorAlert;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.youngandroid.runtime;
import com.onesignal.OSInAppMessageContentKt;
import com.onesignal.outcomes.OSOutcomeConstants;
import gnu.expr.Language;
import gnu.expr.ModuleBody;
import gnu.expr.ModuleInfo;
import gnu.expr.ModuleMethod;
import gnu.kawa.functions.AddOp;
import gnu.kawa.functions.Apply;
import gnu.kawa.functions.ApplyToArgs;
import gnu.kawa.functions.Format;
import gnu.kawa.functions.GetNamedPart;
import gnu.kawa.functions.IsEqual;
import gnu.kawa.functions.MultiplyOp;
import gnu.kawa.functions.NumberCompare;
import gnu.kawa.reflect.Invoke;
import gnu.kawa.reflect.SlotGet;
import gnu.kawa.reflect.SlotSet;
import gnu.lists.Consumer;
import gnu.lists.FString;
import gnu.lists.LList;
import gnu.lists.Pair;
import gnu.lists.PairWithPosition;
import gnu.lists.VoidConsumer;
import gnu.mapping.CallContext;
import gnu.mapping.Environment;
import gnu.mapping.Procedure;
import gnu.mapping.SimpleSymbol;
import gnu.mapping.Symbol;
import gnu.mapping.Values;
import gnu.mapping.WrongType;
import gnu.math.IntNum;
import kawa.lang.Promise;
import kawa.lib.lists;
import kawa.lib.misc;
import kawa.lib.strings;
import kawa.standard.Scheme;
import kawa.standard.require;

/* compiled from: scrChart1.yail */
/* loaded from: classes2.dex */
public class scrChart1 extends Form implements Runnable {
    static final SimpleSymbol Lit0;
    static final SimpleSymbol Lit1;
    static final SimpleSymbol Lit10;
    static final PairWithPosition Lit100;
    static final SimpleSymbol Lit101;
    static final PairWithPosition Lit102;
    static final PairWithPosition Lit103;
    static final PairWithPosition Lit104;
    static final PairWithPosition Lit105;
    static final PairWithPosition Lit106;
    static final PairWithPosition Lit107;
    static final PairWithPosition Lit108;
    static final PairWithPosition Lit109;
    static final PairWithPosition Lit11;
    static final PairWithPosition Lit110;
    static final PairWithPosition Lit111;
    static final PairWithPosition Lit112;
    static final PairWithPosition Lit113;
    static final PairWithPosition Lit114;
    static final PairWithPosition Lit115;
    static final PairWithPosition Lit116;
    static final PairWithPosition Lit117;
    static final PairWithPosition Lit118;
    static final PairWithPosition Lit119;
    static final PairWithPosition Lit12;
    static final PairWithPosition Lit120;
    static final PairWithPosition Lit121;
    static final PairWithPosition Lit122;
    static final PairWithPosition Lit123;
    static final SimpleSymbol Lit124;
    static final SimpleSymbol Lit125;
    static final IntNum Lit126;
    static final PairWithPosition Lit127;
    static final PairWithPosition Lit128;
    static final SimpleSymbol Lit129;
    static final SimpleSymbol Lit13;
    static final PairWithPosition Lit130;
    static final PairWithPosition Lit131;
    static final PairWithPosition Lit132;
    static final PairWithPosition Lit133;
    static final PairWithPosition Lit134;
    static final PairWithPosition Lit135;
    static final PairWithPosition Lit136;
    static final PairWithPosition Lit137;
    static final PairWithPosition Lit138;
    static final PairWithPosition Lit139;
    static final SimpleSymbol Lit14;
    static final SimpleSymbol Lit140;
    static final SimpleSymbol Lit141;
    static final IntNum Lit142;
    static final PairWithPosition Lit143;
    static final SimpleSymbol Lit144;
    static final SimpleSymbol Lit145;
    static final PairWithPosition Lit146;
    static final SimpleSymbol Lit147;
    static final PairWithPosition Lit148;
    static final SimpleSymbol Lit149;
    static final SimpleSymbol Lit15;
    static final IntNum Lit150;
    static final PairWithPosition Lit151;
    static final PairWithPosition Lit152;
    static final PairWithPosition Lit153;
    static final PairWithPosition Lit154;
    static final PairWithPosition Lit155;
    static final PairWithPosition Lit156;
    static final PairWithPosition Lit157;
    static final SimpleSymbol Lit158;
    static final PairWithPosition Lit159;
    static final SimpleSymbol Lit16;
    static final SimpleSymbol Lit160;
    static final PairWithPosition Lit161;
    static final PairWithPosition Lit162;
    static final PairWithPosition Lit163;
    static final SimpleSymbol Lit164;
    static final SimpleSymbol Lit165;
    static final PairWithPosition Lit166;
    static final PairWithPosition Lit167;
    static final PairWithPosition Lit168;
    static final PairWithPosition Lit169;
    static final PairWithPosition Lit17;
    static final PairWithPosition Lit170;
    static final PairWithPosition Lit171;
    static final PairWithPosition Lit172;
    static final PairWithPosition Lit173;
    static final PairWithPosition Lit174;
    static final PairWithPosition Lit175;
    static final PairWithPosition Lit176;
    static final PairWithPosition Lit177;
    static final PairWithPosition Lit178;
    static final PairWithPosition Lit179;
    static final SimpleSymbol Lit18;
    static final PairWithPosition Lit180;
    static final PairWithPosition Lit181;
    static final PairWithPosition Lit182;
    static final PairWithPosition Lit183;
    static final PairWithPosition Lit184;
    static final PairWithPosition Lit185;
    static final SimpleSymbol Lit186;
    static final SimpleSymbol Lit187;
    static final PairWithPosition Lit188;
    static final PairWithPosition Lit189;
    static final PairWithPosition Lit19;
    static final PairWithPosition Lit190;
    static final IntNum Lit191;
    static final SimpleSymbol Lit192;
    static final PairWithPosition Lit193;
    static final PairWithPosition Lit194;
    static final SimpleSymbol Lit195;
    static final PairWithPosition Lit196;
    static final PairWithPosition Lit197;
    static final PairWithPosition Lit198;
    static final PairWithPosition Lit199;
    static final SimpleSymbol Lit2;
    static final PairWithPosition Lit20;
    static final SimpleSymbol Lit200;
    static final SimpleSymbol Lit201;
    static final PairWithPosition Lit202;
    static final PairWithPosition Lit203;
    static final PairWithPosition Lit204;
    static final SimpleSymbol Lit205;
    static final PairWithPosition Lit206;
    static final PairWithPosition Lit207;
    static final PairWithPosition Lit208;
    static final PairWithPosition Lit209;
    static final PairWithPosition Lit21;
    static final PairWithPosition Lit210;
    static final PairWithPosition Lit211;
    static final PairWithPosition Lit212;
    static final PairWithPosition Lit213;
    static final PairWithPosition Lit214;
    static final PairWithPosition Lit215;
    static final PairWithPosition Lit216;
    static final PairWithPosition Lit217;
    static final SimpleSymbol Lit218;
    static final SimpleSymbol Lit219;
    static final PairWithPosition Lit22;
    static final PairWithPosition Lit220;
    static final SimpleSymbol Lit221;
    static final PairWithPosition Lit222;
    static final PairWithPosition Lit223;
    static final SimpleSymbol Lit224;
    static final SimpleSymbol Lit225;
    static final PairWithPosition Lit226;
    static final PairWithPosition Lit227;
    static final PairWithPosition Lit228;
    static final PairWithPosition Lit229;
    static final PairWithPosition Lit23;
    static final PairWithPosition Lit230;
    static final PairWithPosition Lit231;
    static final PairWithPosition Lit232;
    static final PairWithPosition Lit233;
    static final PairWithPosition Lit234;
    static final SimpleSymbol Lit235;
    static final PairWithPosition Lit236;
    static final PairWithPosition Lit237;
    static final SimpleSymbol Lit238;
    static final SimpleSymbol Lit239;
    static final SimpleSymbol Lit24;
    static final SimpleSymbol Lit240;
    static final SimpleSymbol Lit241;
    static final SimpleSymbol Lit242;
    static final SimpleSymbol Lit243;
    static final SimpleSymbol Lit244;
    static final PairWithPosition Lit245;
    static final PairWithPosition Lit246;
    static final PairWithPosition Lit247;
    static final PairWithPosition Lit248;
    static final SimpleSymbol Lit249;
    static final SimpleSymbol Lit25;
    static final IntNum Lit250;
    static final SimpleSymbol Lit251;
    static final SimpleSymbol Lit252;
    static final IntNum Lit253;
    static final SimpleSymbol Lit254;
    static final SimpleSymbol Lit255;
    static final SimpleSymbol Lit256;
    static final IntNum Lit257;
    static final SimpleSymbol Lit258;
    static final IntNum Lit259;
    static final PairWithPosition Lit26;
    static final SimpleSymbol Lit260;
    static final SimpleSymbol Lit261;
    static final SimpleSymbol Lit262;
    static final SimpleSymbol Lit263;
    static final SimpleSymbol Lit264;
    static final SimpleSymbol Lit265;
    static final SimpleSymbol Lit266;
    static final SimpleSymbol Lit267;
    static final SimpleSymbol Lit268;
    static final SimpleSymbol Lit269;
    static final PairWithPosition Lit27;
    static final SimpleSymbol Lit270;
    static final SimpleSymbol Lit271;
    static final SimpleSymbol Lit272;
    static final SimpleSymbol Lit273;
    static final SimpleSymbol Lit274;
    static final PairWithPosition Lit275;
    static final PairWithPosition Lit276;
    static final SimpleSymbol Lit277;
    static final SimpleSymbol Lit278;
    static final PairWithPosition Lit279;
    static final PairWithPosition Lit28;
    static final SimpleSymbol Lit280;
    static final SimpleSymbol Lit281;
    static final SimpleSymbol Lit282;
    static final SimpleSymbol Lit283;
    static final FString Lit284;
    static final SimpleSymbol Lit285;
    static final SimpleSymbol Lit286;
    static final IntNum Lit287;
    static final SimpleSymbol Lit288;
    static final IntNum Lit289;
    static final PairWithPosition Lit29;
    static final SimpleSymbol Lit290;
    static final SimpleSymbol Lit291;
    static final SimpleSymbol Lit292;
    static final IntNum Lit293;
    static final SimpleSymbol Lit294;
    static final SimpleSymbol Lit295;
    static final SimpleSymbol Lit296;
    static final SimpleSymbol Lit297;
    static final IntNum Lit298;
    static final FString Lit299;
    static final SimpleSymbol Lit3;
    static final PairWithPosition Lit30;
    static final FString Lit300;
    static final SimpleSymbol Lit301;
    static final SimpleSymbol Lit302;
    static final IntNum Lit303;
    static final IntNum Lit304;
    static final FString Lit305;
    static final FString Lit306;
    static final SimpleSymbol Lit307;
    static final SimpleSymbol Lit308;
    static final IntNum Lit309;
    static final SimpleSymbol Lit31;
    static final SimpleSymbol Lit310;
    static final IntNum Lit311;
    static final SimpleSymbol Lit312;
    static final IntNum Lit313;
    static final IntNum Lit314;
    static final FString Lit315;
    static final SimpleSymbol Lit316;
    static final SimpleSymbol Lit317;
    static final FString Lit318;
    static final SimpleSymbol Lit319;
    static final SimpleSymbol Lit32;
    static final SimpleSymbol Lit320;
    static final IntNum Lit321;
    static final FString Lit322;
    static final FString Lit323;
    static final IntNum Lit324;
    static final IntNum Lit325;
    static final FString Lit326;
    static final SimpleSymbol Lit327;
    static final FString Lit328;
    static final SimpleSymbol Lit329;
    static final SimpleSymbol Lit33;
    static final SimpleSymbol Lit330;
    static final FString Lit331;
    static final FString Lit332;
    static final SimpleSymbol Lit333;
    static final SimpleSymbol Lit334;
    static final FString Lit335;
    static final FString Lit336;
    static final FString Lit337;
    static final SimpleSymbol Lit338;
    static final SimpleSymbol Lit339;
    static final PairWithPosition Lit34;
    static final SimpleSymbol Lit340;
    static final SimpleSymbol Lit341;
    static final FString Lit342;
    static final FString Lit343;
    static final FString Lit344;
    static final IntNum Lit345;
    static final FString Lit346;
    static final FString Lit347;
    static final FString Lit348;
    static final SimpleSymbol Lit349;
    static final PairWithPosition Lit35;
    static final PairWithPosition Lit350;
    static final PairWithPosition Lit351;
    static final PairWithPosition Lit352;
    static final PairWithPosition Lit353;
    static final SimpleSymbol Lit354;
    static final PairWithPosition Lit355;
    static final PairWithPosition Lit356;
    static final PairWithPosition Lit357;
    static final SimpleSymbol Lit358;
    static final SimpleSymbol Lit359;
    static final SimpleSymbol Lit36;
    static final SimpleSymbol Lit360;
    static final SimpleSymbol Lit361;
    static final SimpleSymbol Lit362;
    static final SimpleSymbol Lit363;
    static final SimpleSymbol Lit364;
    static final FString Lit365;
    static final SimpleSymbol Lit366;
    static final IntNum Lit367;
    static final FString Lit368;
    static final PairWithPosition Lit369;
    static final SimpleSymbol Lit37;
    static final PairWithPosition Lit370;
    static final PairWithPosition Lit371;
    static final PairWithPosition Lit372;
    static final PairWithPosition Lit373;
    static final PairWithPosition Lit374;
    static final PairWithPosition Lit375;
    static final PairWithPosition Lit376;
    static final SimpleSymbol Lit377;
    static final SimpleSymbol Lit378;
    static final FString Lit379;
    static final SimpleSymbol Lit38;
    static final FString Lit380;
    static final IntNum Lit381;
    static final SimpleSymbol Lit382;
    static final PairWithPosition Lit383;
    static final PairWithPosition Lit384;
    static final SimpleSymbol Lit385;
    static final PairWithPosition Lit386;
    static final PairWithPosition Lit387;
    static final PairWithPosition Lit388;
    static final PairWithPosition Lit389;
    static final PairWithPosition Lit39;
    static final PairWithPosition Lit390;
    static final PairWithPosition Lit391;
    static final PairWithPosition Lit392;
    static final PairWithPosition Lit393;
    static final PairWithPosition Lit394;
    static final PairWithPosition Lit395;
    static final PairWithPosition Lit396;
    static final SimpleSymbol Lit397;
    static final PairWithPosition Lit398;
    static final PairWithPosition Lit399;
    static final SimpleSymbol Lit4;
    static final PairWithPosition Lit40;
    static final SimpleSymbol Lit400;
    static final PairWithPosition Lit401;
    static final PairWithPosition Lit402;
    static final PairWithPosition Lit403;
    static final PairWithPosition Lit404;
    static final PairWithPosition Lit405;
    static final PairWithPosition Lit406;
    static final PairWithPosition Lit407;
    static final PairWithPosition Lit408;
    static final PairWithPosition Lit409;
    static final PairWithPosition Lit41;
    static final PairWithPosition Lit410;
    static final PairWithPosition Lit411;
    static final PairWithPosition Lit412;
    static final PairWithPosition Lit413;
    static final SimpleSymbol Lit414;
    static final SimpleSymbol Lit415;
    static final FString Lit416;
    static final FString Lit417;
    static final FString Lit418;
    static final FString Lit419;
    static final PairWithPosition Lit42;
    static final FString Lit420;
    static final SimpleSymbol Lit421;
    static final FString Lit422;
    static final FString Lit423;
    static final SimpleSymbol Lit424;
    static final FString Lit425;
    static final SimpleSymbol Lit426;
    static final PairWithPosition Lit427;
    static final PairWithPosition Lit43;
    static final PairWithPosition Lit44;
    static final PairWithPosition Lit45;
    static final PairWithPosition Lit46;
    static final PairWithPosition Lit47;
    static final SimpleSymbol Lit48;
    static final SimpleSymbol Lit49;
    static final SimpleSymbol Lit5;
    static final SimpleSymbol Lit50;
    static final PairWithPosition Lit51;
    static final PairWithPosition Lit52;
    static final PairWithPosition Lit53;
    static final PairWithPosition Lit54;
    static final PairWithPosition Lit55;
    static final PairWithPosition Lit56;
    static final PairWithPosition Lit57;
    static final PairWithPosition Lit58;
    static final PairWithPosition Lit59;
    static final SimpleSymbol Lit6;
    static final PairWithPosition Lit60;
    static final PairWithPosition Lit61;
    static final PairWithPosition Lit62;
    static final PairWithPosition Lit63;
    static final PairWithPosition Lit64;
    static final PairWithPosition Lit65;
    static final PairWithPosition Lit66;
    static final PairWithPosition Lit67;
    static final PairWithPosition Lit68;
    static final PairWithPosition Lit69;
    static final SimpleSymbol Lit7;
    static final PairWithPosition Lit70;
    static final PairWithPosition Lit71;
    static final PairWithPosition Lit72;
    static final PairWithPosition Lit73;
    static final PairWithPosition Lit74;
    static final PairWithPosition Lit75;
    static final PairWithPosition Lit76;
    static final PairWithPosition Lit77;
    static final SimpleSymbol Lit78;
    static final PairWithPosition Lit79;
    static final PairWithPosition Lit8;
    static final PairWithPosition Lit80;
    static final PairWithPosition Lit81;
    static final PairWithPosition Lit82;
    static final PairWithPosition Lit83;
    static final PairWithPosition Lit84;
    static final PairWithPosition Lit85;
    static final PairWithPosition Lit86;
    static final PairWithPosition Lit87;
    static final PairWithPosition Lit88;
    static final PairWithPosition Lit89;
    static final SimpleSymbol Lit9;
    static final PairWithPosition Lit90;
    static final PairWithPosition Lit91;
    static final PairWithPosition Lit92;
    static final PairWithPosition Lit93;
    static final PairWithPosition Lit94;
    static final PairWithPosition Lit95;
    static final PairWithPosition Lit96;
    static final PairWithPosition Lit97;
    static final PairWithPosition Lit98;
    static final PairWithPosition Lit99;
    static final ModuleMethod lambda$Fn1 = null;
    static final ModuleMethod lambda$Fn10 = null;
    static final ModuleMethod lambda$Fn11 = null;
    static final ModuleMethod lambda$Fn12 = null;
    static final ModuleMethod lambda$Fn13 = null;
    static final ModuleMethod lambda$Fn14 = null;
    static final ModuleMethod lambda$Fn15 = null;
    static final ModuleMethod lambda$Fn16 = null;
    static final ModuleMethod lambda$Fn17 = null;
    static final ModuleMethod lambda$Fn18 = null;
    static final ModuleMethod lambda$Fn19 = null;
    static final ModuleMethod lambda$Fn2 = null;
    static final ModuleMethod lambda$Fn20 = null;
    static final ModuleMethod lambda$Fn21 = null;
    static final ModuleMethod lambda$Fn22 = null;
    static final ModuleMethod lambda$Fn23 = null;
    static final ModuleMethod lambda$Fn25 = null;
    static final ModuleMethod lambda$Fn26 = null;
    static final ModuleMethod lambda$Fn28 = null;
    static final ModuleMethod lambda$Fn3 = null;
    static final ModuleMethod lambda$Fn30 = null;
    static final ModuleMethod lambda$Fn31 = null;
    static final ModuleMethod lambda$Fn33 = null;
    static final ModuleMethod lambda$Fn34 = null;
    static final ModuleMethod lambda$Fn35 = null;
    static final ModuleMethod lambda$Fn36 = null;
    static final ModuleMethod lambda$Fn37 = null;
    static final ModuleMethod lambda$Fn38 = null;
    static final ModuleMethod lambda$Fn39 = null;
    static final ModuleMethod lambda$Fn4 = null;
    static final ModuleMethod lambda$Fn40 = null;
    static final ModuleMethod lambda$Fn41 = null;
    static final ModuleMethod lambda$Fn42 = null;
    static final ModuleMethod lambda$Fn43 = null;
    static final ModuleMethod lambda$Fn44 = null;
    static final ModuleMethod lambda$Fn45 = null;
    static final ModuleMethod lambda$Fn46 = null;
    static final ModuleMethod lambda$Fn47 = null;
    static final ModuleMethod lambda$Fn48 = null;
    static final ModuleMethod lambda$Fn49 = null;
    static final ModuleMethod lambda$Fn5 = null;
    static final ModuleMethod lambda$Fn50 = null;
    static final ModuleMethod lambda$Fn51 = null;
    static final ModuleMethod lambda$Fn52 = null;
    static final ModuleMethod lambda$Fn53 = null;
    static final ModuleMethod lambda$Fn54 = null;
    static final ModuleMethod lambda$Fn55 = null;
    static final ModuleMethod lambda$Fn56 = null;
    static final ModuleMethod lambda$Fn57 = null;
    static final ModuleMethod lambda$Fn58 = null;
    static final ModuleMethod lambda$Fn59 = null;
    static final ModuleMethod lambda$Fn6 = null;
    static final ModuleMethod lambda$Fn60 = null;
    static final ModuleMethod lambda$Fn61 = null;
    static final ModuleMethod lambda$Fn62 = null;
    static final ModuleMethod lambda$Fn7 = null;
    static final ModuleMethod lambda$Fn8 = null;
    static final ModuleMethod lambda$Fn9 = null;
    public static scrChart1 scrChart1;
    public Boolean $Stdebug$Mnform$St;
    public final ModuleMethod $define;
    public ActivityStarter Activity_Starter1;
    public Button Button1;
    public final ModuleMethod Button1$Click;
    public NiotronCardView Card_View3;
    public Clock Clock1;
    public final ModuleMethod Clock1$Timer;
    public FacebookBannerAd Facebook_Banner1;
    public HtmlParser HTML_Parser1;
    public final ModuleMethod HTML_Parser1$ErrorOccurred;
    public HorizontalArrangement Horizontal_Arrangement6;
    public HorizontalArrangement Horizontal_Arrangement7;
    public Label Label1;
    public Label Label11;
    public final ModuleMethod Label11$Click;
    public NiotronLinearProgressBar Linear_Progressbar1;
    public Notifier Notifier1;
    public TinyDB TinyDBLogin;
    public VerticalArrangement Vertical_Arrangement1;
    public Web Web1;
    public final ModuleMethod Web1$GotText;
    public WebViewer Web_View1;
    public final ModuleMethod Web_View1$PageLoaded;
    public final ModuleMethod add$Mnto$Mncomponents;
    public final ModuleMethod add$Mnto$Mnevents;
    public final ModuleMethod add$Mnto$Mnform$Mndo$Mnafter$Mncreation;
    public final ModuleMethod add$Mnto$Mnform$Mnenvironment;
    public final ModuleMethod add$Mnto$Mnglobal$Mnvar$Mnenvironment;
    public final ModuleMethod add$Mnto$Mnglobal$Mnvars;
    public final ModuleMethod android$Mnlog$Mnform;
    public LList components$Mnto$Mncreate;
    public final ModuleMethod dispatchEvent;
    public final ModuleMethod dispatchGenericEvent;
    public LList events$Mnto$Mnregister;
    public LList form$Mndo$Mnafter$Mncreation;
    public Environment form$Mnenvironment;
    public Symbol form$Mnname$Mnsymbol;
    public final ModuleMethod get$Mnsimple$Mnname;
    public Environment global$Mnvar$Mnenvironment;
    public LList global$Mnvars$Mnto$Mncreate;
    public final ModuleMethod is$Mnbound$Mnin$Mnform$Mnenvironment;
    public final ModuleMethod lookup$Mnhandler;
    public final ModuleMethod lookup$Mnin$Mnform$Mnenvironment;
    public final ModuleMethod onCreate;
    public final ModuleMethod process$Mnexception;
    public final ModuleMethod scrChart1$BackPressed;
    public final ModuleMethod scrChart1$ErrorOccurred;
    public final ModuleMethod scrChart1$Initialize;
    public final ModuleMethod send$Mnerror;
    public WebViewer wvBanner;
    public final ModuleMethod wvBanner$WebViewStringChange;
    static final SimpleSymbol Lit446 = (SimpleSymbol) new SimpleSymbol("pair").readResolve();
    static final SimpleSymbol Lit445 = (SimpleSymbol) new SimpleSymbol("component").readResolve();
    static final SimpleSymbol Lit444 = (SimpleSymbol) new SimpleSymbol("key").readResolve();
    static final SimpleSymbol Lit443 = (SimpleSymbol) new SimpleSymbol("any").readResolve();
    static final SimpleSymbol Lit442 = (SimpleSymbol) new SimpleSymbol("lookup-handler").readResolve();
    static final SimpleSymbol Lit441 = (SimpleSymbol) new SimpleSymbol("dispatchGenericEvent").readResolve();
    static final SimpleSymbol Lit440 = (SimpleSymbol) new SimpleSymbol("dispatchEvent").readResolve();
    static final SimpleSymbol Lit439 = (SimpleSymbol) new SimpleSymbol("send-error").readResolve();
    static final SimpleSymbol Lit438 = (SimpleSymbol) new SimpleSymbol("add-to-form-do-after-creation").readResolve();
    static final SimpleSymbol Lit437 = (SimpleSymbol) new SimpleSymbol("add-to-global-vars").readResolve();
    static final SimpleSymbol Lit436 = (SimpleSymbol) new SimpleSymbol("add-to-components").readResolve();
    static final SimpleSymbol Lit435 = (SimpleSymbol) new SimpleSymbol("add-to-events").readResolve();
    static final SimpleSymbol Lit434 = (SimpleSymbol) new SimpleSymbol("add-to-global-var-environment").readResolve();
    static final SimpleSymbol Lit433 = (SimpleSymbol) new SimpleSymbol("is-bound-in-form-environment").readResolve();
    static final SimpleSymbol Lit432 = (SimpleSymbol) new SimpleSymbol("lookup-in-form-environment").readResolve();
    static final SimpleSymbol Lit431 = (SimpleSymbol) new SimpleSymbol("add-to-form-environment").readResolve();
    static final SimpleSymbol Lit430 = (SimpleSymbol) new SimpleSymbol("android-log-form").readResolve();
    static final SimpleSymbol Lit429 = (SimpleSymbol) new SimpleSymbol("get-simple-name").readResolve();
    static final SimpleSymbol Lit428 = (SimpleSymbol) new SimpleSymbol("HTML_Parser1$ErrorOccurred").readResolve();

    static {
        SimpleSymbol simpleSymbol = (SimpleSymbol) new SimpleSymbol(PropertyTypeConstants.PROPERTY_TYPE_TEXT).readResolve();
        Lit36 = simpleSymbol;
        Lit427 = PairWithPosition.make(simpleSymbol, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1097830);
        Lit426 = (SimpleSymbol) new SimpleSymbol("$errorMessage").readResolve();
        Lit425 = new FString("com.google.appinventor.components.runtime.HtmlParser");
        Lit424 = (SimpleSymbol) new SimpleSymbol("HTML_Parser1").readResolve();
        Lit423 = new FString("com.google.appinventor.components.runtime.HtmlParser");
        Lit422 = new FString("com.google.appinventor.components.runtime.TinyDB");
        Lit421 = (SimpleSymbol) new SimpleSymbol("Namespace").readResolve();
        Lit420 = new FString("com.google.appinventor.components.runtime.TinyDB");
        Lit419 = new FString("com.google.appinventor.components.runtime.ActivityStarter");
        Lit418 = new FString("com.google.appinventor.components.runtime.ActivityStarter");
        Lit417 = new FString("com.google.appinventor.components.runtime.Notifier");
        Lit416 = new FString("com.google.appinventor.components.runtime.Notifier");
        Lit415 = (SimpleSymbol) new SimpleSymbol("GotText").readResolve();
        Lit414 = (SimpleSymbol) new SimpleSymbol("Web1$GotText").readResolve();
        SimpleSymbol simpleSymbol2 = Lit36;
        Lit413 = PairWithPosition.make(simpleSymbol2, PairWithPosition.make(simpleSymbol2, PairWithPosition.make(simpleSymbol2, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002781), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002776), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002770);
        SimpleSymbol simpleSymbol3 = Lit36;
        Lit412 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002753), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002748), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002743), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002738), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002732);
        SimpleSymbol simpleSymbol4 = (SimpleSymbol) new SimpleSymbol("number").readResolve();
        Lit144 = simpleSymbol4;
        Lit411 = PairWithPosition.make(simpleSymbol4, PairWithPosition.make(simpleSymbol4, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002709), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002701);
        SimpleSymbol simpleSymbol5 = Lit144;
        Lit410 = PairWithPosition.make(simpleSymbol5, PairWithPosition.make(simpleSymbol5, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002671), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002663);
        SimpleSymbol simpleSymbol6 = Lit144;
        Lit409 = PairWithPosition.make(simpleSymbol6, PairWithPosition.make(simpleSymbol6, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002637), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002629);
        SimpleSymbol simpleSymbol7 = Lit443;
        Lit408 = PairWithPosition.make(simpleSymbol7, PairWithPosition.make(simpleSymbol7, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002538), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002533);
        SimpleSymbol simpleSymbol8 = Lit144;
        Lit407 = PairWithPosition.make(simpleSymbol8, PairWithPosition.make(simpleSymbol8, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002429), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002421);
        SimpleSymbol simpleSymbol9 = Lit144;
        Lit406 = PairWithPosition.make(simpleSymbol9, PairWithPosition.make(simpleSymbol9, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002402), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002394);
        SimpleSymbol simpleSymbol10 = Lit144;
        Lit405 = PairWithPosition.make(simpleSymbol10, PairWithPosition.make(simpleSymbol10, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002108), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002100);
        SimpleSymbol simpleSymbol11 = Lit144;
        Lit404 = PairWithPosition.make(simpleSymbol11, PairWithPosition.make(simpleSymbol11, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002081), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1002073);
        SimpleSymbol simpleSymbol12 = Lit144;
        Lit403 = PairWithPosition.make(simpleSymbol12, PairWithPosition.make(simpleSymbol12, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1001890), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1001882);
        SimpleSymbol simpleSymbol13 = Lit144;
        Lit402 = PairWithPosition.make(simpleSymbol13, PairWithPosition.make(simpleSymbol13, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1001854), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1001846);
        SimpleSymbol simpleSymbol14 = Lit144;
        Lit401 = PairWithPosition.make(simpleSymbol14, PairWithPosition.make(simpleSymbol14, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1001827), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1001819);
        Lit400 = (SimpleSymbol) new SimpleSymbol("$pc").readResolve();
        SimpleSymbol simpleSymbol15 = Lit36;
        Lit399 = PairWithPosition.make(simpleSymbol15, PairWithPosition.make(simpleSymbol15, PairWithPosition.make(simpleSymbol15, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1001524), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1001519), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1001513);
        SimpleSymbol simpleSymbol16 = Lit144;
        Lit398 = PairWithPosition.make(simpleSymbol16, PairWithPosition.make(simpleSymbol16, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1001487), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1001479);
        Lit397 = (SimpleSymbol) new SimpleSymbol("$ltp").readResolve();
        SimpleSymbol simpleSymbol17 = Lit36;
        Lit396 = PairWithPosition.make(simpleSymbol17, PairWithPosition.make(simpleSymbol17, PairWithPosition.make(simpleSymbol17, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1001347), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1001342), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1001336);
        SimpleSymbol simpleSymbol18 = Lit444;
        SimpleSymbol simpleSymbol19 = Lit443;
        Lit395 = PairWithPosition.make(simpleSymbol18, PairWithPosition.make(simpleSymbol19, PairWithPosition.make(simpleSymbol19, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1001307), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1001303), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1001298);
        SimpleSymbol simpleSymbol20 = Lit443;
        SimpleSymbol simpleSymbol21 = (SimpleSymbol) new SimpleSymbol("list").readResolve();
        Lit241 = simpleSymbol21;
        Lit394 = PairWithPosition.make(simpleSymbol20, PairWithPosition.make(simpleSymbol21, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000925), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000920), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000915);
        SimpleSymbol simpleSymbol22 = Lit443;
        Lit393 = PairWithPosition.make(simpleSymbol22, PairWithPosition.make(Lit241, PairWithPosition.make(simpleSymbol22, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000795), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000790), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000785);
        SimpleSymbol simpleSymbol23 = Lit443;
        Lit392 = PairWithPosition.make(simpleSymbol23, PairWithPosition.make(Lit241, PairWithPosition.make(simpleSymbol23, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000671), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000666), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000661);
        SimpleSymbol simpleSymbol24 = Lit443;
        Lit391 = PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000563), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000558);
        SimpleSymbol simpleSymbol25 = Lit443;
        Lit390 = PairWithPosition.make(simpleSymbol25, PairWithPosition.make(Lit241, PairWithPosition.make(simpleSymbol25, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000529), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000524), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000519);
        Lit389 = PairWithPosition.make(Lit241, PairWithPosition.make(Lit144, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000291), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000285);
        Lit388 = PairWithPosition.make(Lit241, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("dictionary").readResolve(), PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000244), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000233), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000227);
        Lit387 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000140);
        Lit386 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 1000012);
        Lit385 = (SimpleSymbol) new SimpleSymbol("$responseContent").readResolve();
        SimpleSymbol simpleSymbol26 = Lit36;
        Lit384 = PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 999683), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 999677);
        SimpleSymbol simpleSymbol27 = Lit443;
        Lit383 = PairWithPosition.make(simpleSymbol27, PairWithPosition.make(simpleSymbol27, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 999527), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 999522);
        Lit382 = (SimpleSymbol) new SimpleSymbol("$responseCode").readResolve();
        Lit381 = IntNum.make(200);
        Lit380 = new FString("com.google.appinventor.components.runtime.Web");
        Lit379 = new FString("com.google.appinventor.components.runtime.Web");
        Lit378 = (SimpleSymbol) new SimpleSymbol("Timer").readResolve();
        Lit377 = (SimpleSymbol) new SimpleSymbol("Clock1$Timer").readResolve();
        Lit376 = PairWithPosition.make(Lit241, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 971991);
        Lit375 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 971980);
        SimpleSymbol simpleSymbol28 = Lit36;
        Lit374 = PairWithPosition.make(simpleSymbol28, PairWithPosition.make(simpleSymbol28, PairWithPosition.make(simpleSymbol28, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 971957), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 971952), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 971946);
        SimpleSymbol simpleSymbol29 = Lit444;
        SimpleSymbol simpleSymbol30 = Lit443;
        Lit373 = PairWithPosition.make(simpleSymbol29, PairWithPosition.make(simpleSymbol30, PairWithPosition.make(simpleSymbol30, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 971917), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 971913), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 971908);
        SimpleSymbol simpleSymbol31 = Lit36;
        Lit372 = PairWithPosition.make(simpleSymbol31, PairWithPosition.make(simpleSymbol31, PairWithPosition.make(simpleSymbol31, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 971772), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 971767), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 971761);
        SimpleSymbol simpleSymbol32 = Lit36;
        Lit371 = PairWithPosition.make(simpleSymbol32, PairWithPosition.make(simpleSymbol32, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 971390), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 971384);
        Lit370 = PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 971101);
        SimpleSymbol simpleSymbol33 = Lit443;
        Lit369 = PairWithPosition.make(simpleSymbol33, PairWithPosition.make(simpleSymbol33, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 971077), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 971072);
        Lit368 = new FString("com.google.appinventor.components.runtime.Clock");
        Lit367 = IntNum.make(2000);
        Lit366 = (SimpleSymbol) new SimpleSymbol("TimerInterval").readResolve();
        Lit365 = new FString("com.google.appinventor.components.runtime.Clock");
        Lit364 = (SimpleSymbol) new SimpleSymbol("WebViewStringChange").readResolve();
        Lit363 = (SimpleSymbol) new SimpleSymbol("wvBanner$WebViewStringChange").readResolve();
        Lit362 = (SimpleSymbol) new SimpleSymbol("StartActivity").readResolve();
        Lit361 = (SimpleSymbol) new SimpleSymbol("$content").readResolve();
        Lit360 = (SimpleSymbol) new SimpleSymbol("DataUri").readResolve();
        Lit359 = (SimpleSymbol) new SimpleSymbol("Action").readResolve();
        Lit358 = (SimpleSymbol) new SimpleSymbol("Activity_Starter1").readResolve();
        SimpleSymbol simpleSymbol34 = Lit443;
        Lit357 = PairWithPosition.make(simpleSymbol34, PairWithPosition.make(simpleSymbol34, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 926568), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 926563);
        SimpleSymbol simpleSymbol35 = Lit443;
        Lit356 = PairWithPosition.make(simpleSymbol35, PairWithPosition.make(simpleSymbol35, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 926443), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 926438);
        SimpleSymbol simpleSymbol36 = Lit443;
        Lit355 = PairWithPosition.make(simpleSymbol36, PairWithPosition.make(simpleSymbol36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 926322), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 926317);
        Lit354 = (SimpleSymbol) new SimpleSymbol("$type").readResolve();
        SimpleSymbol simpleSymbol37 = Lit443;
        Lit353 = PairWithPosition.make(simpleSymbol37, PairWithPosition.make(Lit241, PairWithPosition.make(simpleSymbol37, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 926198), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 926193), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 926188);
        Lit352 = PairWithPosition.make(Lit241, PairWithPosition.make(Lit144, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 926155), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 926149);
        SimpleSymbol simpleSymbol38 = Lit443;
        Lit351 = PairWithPosition.make(simpleSymbol38, PairWithPosition.make(Lit241, PairWithPosition.make(simpleSymbol38, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 925937), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 925932), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 925927);
        Lit350 = PairWithPosition.make(Lit241, PairWithPosition.make(Lit144, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 925894), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 925888);
        Lit349 = (SimpleSymbol) new SimpleSymbol("$value").readResolve();
        Lit348 = new FString("com.google.appinventor.components.runtime.WebViewer");
        Lit347 = new FString("com.google.appinventor.components.runtime.WebViewer");
        Lit346 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit345 = IntNum.make(100);
        Lit344 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit343 = new FString("com.google.appinventor.components.runtime.FacebookBannerAd");
        Lit342 = new FString("com.google.appinventor.components.runtime.FacebookBannerAd");
        Lit341 = (SimpleSymbol) new SimpleSymbol("PageLoaded").readResolve();
        Lit340 = (SimpleSymbol) new SimpleSymbol("Web_View1$PageLoaded").readResolve();
        Lit339 = (SimpleSymbol) new SimpleSymbol("TimerEnabled").readResolve();
        Lit338 = (SimpleSymbol) new SimpleSymbol("Clock1").readResolve();
        Lit337 = new FString("com.google.appinventor.components.runtime.WebViewer");
        Lit336 = new FString("com.google.appinventor.components.runtime.WebViewer");
        Lit335 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit334 = (SimpleSymbol) new SimpleSymbol("Height").readResolve();
        Lit333 = (SimpleSymbol) new SimpleSymbol("Vertical_Arrangement1").readResolve();
        Lit332 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit331 = new FString("com.google.appinventor.components.runtime.NiotronLinearProgressBar");
        Lit330 = (SimpleSymbol) new SimpleSymbol("Indeterminate").readResolve();
        Lit329 = (SimpleSymbol) new SimpleSymbol("Linear_Progressbar1").readResolve();
        Lit328 = new FString("com.google.appinventor.components.runtime.NiotronLinearProgressBar");
        Lit327 = (SimpleSymbol) new SimpleSymbol("Button1$Click").readResolve();
        Lit326 = new FString("com.google.appinventor.components.runtime.Button");
        Lit325 = IntNum.make(60);
        Lit324 = IntNum.make(new int[]{-1, 0});
        Lit323 = new FString("com.google.appinventor.components.runtime.Button");
        Lit322 = new FString("com.google.appinventor.components.runtime.Label");
        Lit321 = IntNum.make(new int[]{-6381922, 0});
        Lit320 = (SimpleSymbol) new SimpleSymbol("HTMLFormat").readResolve();
        Lit319 = (SimpleSymbol) new SimpleSymbol("FontBold").readResolve();
        Lit318 = new FString("com.google.appinventor.components.runtime.Label");
        Lit317 = (SimpleSymbol) new SimpleSymbol("Click").readResolve();
        Lit316 = (SimpleSymbol) new SimpleSymbol("Label11$Click").readResolve();
        Lit315 = new FString("com.google.appinventor.components.runtime.Label");
        Lit314 = IntNum.make(40);
        Lit313 = IntNum.make(new int[]{-6381922, 0});
        Lit312 = (SimpleSymbol) new SimpleSymbol("TextAlignment").readResolve();
        Lit311 = IntNum.make(4);
        Lit310 = (SimpleSymbol) new SimpleSymbol("FontTypeface").readResolve();
        Lit309 = IntNum.make(25);
        Lit308 = (SimpleSymbol) new SimpleSymbol("FontSize").readResolve();
        Lit307 = (SimpleSymbol) new SimpleSymbol("Label11").readResolve();
        Lit306 = new FString("com.google.appinventor.components.runtime.Label");
        Lit305 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit304 = IntNum.make(-2);
        Lit303 = IntNum.make(16777215);
        Lit302 = (SimpleSymbol) new SimpleSymbol("AlignVertical").readResolve();
        Lit301 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement6").readResolve();
        Lit300 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit299 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit298 = IntNum.make(-1095);
        Lit297 = (SimpleSymbol) new SimpleSymbol("Width").readResolve();
        Lit296 = (SimpleSymbol) new SimpleSymbol("Radius").readResolve();
        Lit295 = (SimpleSymbol) new SimpleSymbol("HeihPadding").readResolve();
        Lit294 = (SimpleSymbol) new SimpleSymbol("HeihMargin").readResolve();
        Lit293 = IntNum.make(5);
        Lit292 = (SimpleSymbol) new SimpleSymbol("Elevation").readResolve();
        Lit291 = (SimpleSymbol) new SimpleSymbol("ContentPaddingTop").readResolve();
        Lit290 = (SimpleSymbol) new SimpleSymbol("ContentPaddingRight").readResolve();
        Lit289 = IntNum.make(10);
        Lit288 = (SimpleSymbol) new SimpleSymbol("ContentPaddingLeft").readResolve();
        Lit287 = IntNum.make(0);
        Lit286 = (SimpleSymbol) new SimpleSymbol("ContentPaddingBottom").readResolve();
        Lit285 = (SimpleSymbol) new SimpleSymbol("CompatPadding").readResolve();
        Lit284 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit283 = (SimpleSymbol) new SimpleSymbol("BackPressed").readResolve();
        Lit282 = (SimpleSymbol) new SimpleSymbol("scrChart1$BackPressed").readResolve();
        Lit281 = (SimpleSymbol) new SimpleSymbol("ErrorOccurred").readResolve();
        Lit280 = (SimpleSymbol) new SimpleSymbol("scrChart1$ErrorOccurred").readResolve();
        Lit279 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 192851);
        Lit278 = (SimpleSymbol) new SimpleSymbol("ShowAlert").readResolve();
        Lit277 = (SimpleSymbol) new SimpleSymbol("Notifier1").readResolve();
        Lit276 = PairWithPosition.make(Lit443, PairWithPosition.make(Lit241, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 192738), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 192733);
        Lit275 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 192703);
        Lit274 = (SimpleSymbol) new SimpleSymbol("$errorNumber").readResolve();
        Lit273 = (SimpleSymbol) new SimpleSymbol("Initialize").readResolve();
        Lit272 = (SimpleSymbol) new SimpleSymbol("scrChart1$Initialize").readResolve();
        Lit271 = (SimpleSymbol) new SimpleSymbol("KeepScreeenOn").readResolve();
        Lit270 = (SimpleSymbol) new SimpleSymbol("TitleVisible").readResolve();
        Lit269 = (SimpleSymbol) new SimpleSymbol("Title").readResolve();
        Lit268 = (SimpleSymbol) new SimpleSymbol("TargetSdkVersion").readResolve();
        Lit267 = (SimpleSymbol) new SimpleSymbol("StatusBarLightIcons").readResolve();
        Lit266 = (SimpleSymbol) new SimpleSymbol("SplashImage").readResolve();
        Lit265 = (SimpleSymbol) new SimpleSymbol("Sizing").readResolve();
        Lit264 = (SimpleSymbol) new SimpleSymbol("ShowStatusBar").readResolve();
        Lit263 = (SimpleSymbol) new SimpleSymbol("ShowOptionsMenu").readResolve();
        Lit262 = (SimpleSymbol) new SimpleSymbol("ShowNavigationBar").readResolve();
        Lit261 = (SimpleSymbol) new SimpleSymbol("ShowListsAsJson").readResolve();
        Lit260 = (SimpleSymbol) new SimpleSymbol("ShowAboutInMenu").readResolve();
        Lit259 = IntNum.make(new int[]{-16742201, 0});
        Lit258 = (SimpleSymbol) new SimpleSymbol("PrimaryColorDark").readResolve();
        Lit257 = IntNum.make(new int[]{-16602892, 0});
        Lit256 = (SimpleSymbol) new SimpleSymbol("PrimaryColor").readResolve();
        Lit255 = (SimpleSymbol) new SimpleSymbol("Icon").readResolve();
        Lit254 = (SimpleSymbol) new SimpleSymbol("AppName").readResolve();
        Lit253 = IntNum.make(3);
        Lit252 = (SimpleSymbol) new SimpleSymbol("AlignHorizontal").readResolve();
        Lit251 = (SimpleSymbol) new SimpleSymbol("ActionBar").readResolve();
        Lit250 = IntNum.make(new int[]{-16729388, 0});
        Lit249 = (SimpleSymbol) new SimpleSymbol("AccentColor").readResolve();
        Lit248 = PairWithPosition.make(Lit445, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 86705), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 86694);
        SimpleSymbol simpleSymbol39 = (SimpleSymbol) new SimpleSymbol("boolean").readResolve();
        Lit6 = simpleSymbol39;
        Lit247 = PairWithPosition.make(simpleSymbol39, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 86227);
        Lit246 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 86200);
        Lit245 = PairWithPosition.make(Lit445, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 86705), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 86694);
        Lit244 = (SimpleSymbol) new SimpleSymbol("$post").readResolve();
        Lit243 = (SimpleSymbol) new SimpleSymbol("PostText").readResolve();
        Lit242 = (SimpleSymbol) new SimpleSymbol("$url").readResolve();
        Lit240 = (SimpleSymbol) new SimpleSymbol("RequestHeaders").readResolve();
        Lit239 = (SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.Web").readResolve();
        Lit238 = (SimpleSymbol) new SimpleSymbol("$web").readResolve();
        Lit237 = PairWithPosition.make(Lit6, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 86227);
        Lit236 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 86200);
        Lit235 = (SimpleSymbol) new SimpleSymbol("$ReqHeader").readResolve();
        SimpleSymbol simpleSymbol40 = Lit36;
        Lit234 = PairWithPosition.make(simpleSymbol40, PairWithPosition.make(simpleSymbol40, PairWithPosition.make(simpleSymbol40, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82756), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82751), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82745);
        Lit233 = PairWithPosition.make(Lit241, PairWithPosition.make(Lit144, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82715), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82709);
        Lit232 = PairWithPosition.make(Lit443, PairWithPosition.make(Lit241, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82684), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82679);
        SimpleSymbol simpleSymbol41 = Lit443;
        Lit231 = PairWithPosition.make(simpleSymbol41, PairWithPosition.make(simpleSymbol41, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82306), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82301);
        Lit230 = PairWithPosition.make(Lit241, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82274);
        Lit229 = PairWithPosition.make(Lit241, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82161);
        SimpleSymbol simpleSymbol42 = Lit36;
        Lit228 = PairWithPosition.make(simpleSymbol42, PairWithPosition.make(simpleSymbol42, PairWithPosition.make(simpleSymbol42, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82756), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82751), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82745);
        Lit227 = PairWithPosition.make(Lit241, PairWithPosition.make(Lit144, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82715), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82709);
        Lit226 = PairWithPosition.make(Lit443, PairWithPosition.make(Lit241, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82684), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82679);
        Lit225 = (SimpleSymbol) new SimpleSymbol("$keyitem").readResolve();
        Lit224 = (SimpleSymbol) new SimpleSymbol("$result").readResolve();
        SimpleSymbol simpleSymbol43 = Lit443;
        Lit223 = PairWithPosition.make(simpleSymbol43, PairWithPosition.make(simpleSymbol43, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82306), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82301);
        Lit222 = PairWithPosition.make(Lit241, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82274);
        Lit221 = (SimpleSymbol) new SimpleSymbol("$ValueList").readResolve();
        Lit220 = PairWithPosition.make(Lit241, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 82161);
        Lit219 = (SimpleSymbol) new SimpleSymbol("$KeyList").readResolve();
        Lit218 = (SimpleSymbol) new SimpleSymbol("$Text").readResolve();
        Lit217 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 80749);
        SimpleSymbol simpleSymbol44 = Lit443;
        Lit216 = PairWithPosition.make(simpleSymbol44, PairWithPosition.make(simpleSymbol44, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 80725), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 80720);
        Lit215 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 80603);
        SimpleSymbol simpleSymbol45 = Lit144;
        Lit214 = PairWithPosition.make(simpleSymbol45, PairWithPosition.make(simpleSymbol45, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 79036), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 79028);
        SimpleSymbol simpleSymbol46 = Lit36;
        Lit213 = PairWithPosition.make(simpleSymbol46, PairWithPosition.make(simpleSymbol46, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78929), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78923);
        SimpleSymbol simpleSymbol47 = Lit443;
        Lit212 = PairWithPosition.make(simpleSymbol47, PairWithPosition.make(simpleSymbol47, PairWithPosition.make(simpleSymbol47, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78898), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78894), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78889);
        SimpleSymbol simpleSymbol48 = Lit443;
        Lit211 = PairWithPosition.make(simpleSymbol48, PairWithPosition.make(Lit241, PairWithPosition.make(simpleSymbol48, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78861), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78856), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78851);
        SimpleSymbol simpleSymbol49 = Lit443;
        Lit210 = PairWithPosition.make(simpleSymbol49, PairWithPosition.make(simpleSymbol49, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78733), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78728);
        Lit209 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78545);
        SimpleSymbol simpleSymbol50 = Lit443;
        Lit208 = PairWithPosition.make(simpleSymbol50, PairWithPosition.make(Lit241, PairWithPosition.make(simpleSymbol50, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78151), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78146), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78141);
        Lit207 = PairWithPosition.make(Lit241, PairWithPosition.make(Lit144, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78108), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78102);
        Lit206 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78090);
        Lit205 = (SimpleSymbol) new SimpleSymbol("proc").readResolve();
        Lit204 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 80749);
        SimpleSymbol simpleSymbol51 = Lit443;
        Lit203 = PairWithPosition.make(simpleSymbol51, PairWithPosition.make(simpleSymbol51, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 80725), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 80720);
        Lit202 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 80603);
        Lit201 = (SimpleSymbol) new SimpleSymbol("loadHTML").readResolve();
        Lit200 = (SimpleSymbol) new SimpleSymbol("wvBanner").readResolve();
        SimpleSymbol simpleSymbol52 = Lit144;
        Lit199 = PairWithPosition.make(simpleSymbol52, PairWithPosition.make(simpleSymbol52, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 79036), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 79028);
        SimpleSymbol simpleSymbol53 = Lit36;
        Lit198 = PairWithPosition.make(simpleSymbol53, PairWithPosition.make(simpleSymbol53, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78929), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78923);
        SimpleSymbol simpleSymbol54 = Lit443;
        Lit197 = PairWithPosition.make(simpleSymbol54, PairWithPosition.make(simpleSymbol54, PairWithPosition.make(simpleSymbol54, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78898), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78894), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78889);
        SimpleSymbol simpleSymbol55 = Lit443;
        Lit196 = PairWithPosition.make(simpleSymbol55, PairWithPosition.make(Lit241, PairWithPosition.make(simpleSymbol55, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78861), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78856), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78851);
        Lit195 = (SimpleSymbol) new SimpleSymbol("$item").readResolve();
        SimpleSymbol simpleSymbol56 = Lit443;
        Lit194 = PairWithPosition.make(simpleSymbol56, PairWithPosition.make(simpleSymbol56, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78733), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78728);
        Lit193 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78545);
        Lit192 = (SimpleSymbol) new SimpleSymbol("p$replaceAll").readResolve();
        Lit191 = IntNum.make(1);
        SimpleSymbol simpleSymbol57 = Lit443;
        Lit190 = PairWithPosition.make(simpleSymbol57, PairWithPosition.make(Lit241, PairWithPosition.make(simpleSymbol57, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78151), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78146), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78141);
        Lit189 = PairWithPosition.make(Lit241, PairWithPosition.make(Lit144, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78108), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78102);
        Lit188 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 78090);
        Lit187 = (SimpleSymbol) new SimpleSymbol("$json").readResolve();
        Lit186 = (SimpleSymbol) new SimpleSymbol("p$initBanner").readResolve();
        Lit185 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 75817);
        Lit184 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 75664);
        Lit183 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 75409);
        Lit182 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 75228);
        Lit181 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 75029);
        Lit180 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 74856);
        Lit179 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 74621);
        Lit178 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 74424);
        Lit177 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 74243);
        Lit176 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 73923);
        Lit175 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 75817);
        Lit174 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 75664);
        Lit173 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 75409);
        Lit172 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 75228);
        Lit171 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 75029);
        Lit170 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 74856);
        Lit169 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 74621);
        Lit168 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 74424);
        Lit167 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 74243);
        Lit166 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 73923);
        Lit165 = (SimpleSymbol) new SimpleSymbol("RunJavaScript").readResolve();
        Lit164 = (SimpleSymbol) new SimpleSymbol("p$eval").readResolve();
        SimpleSymbol simpleSymbol58 = Lit36;
        Lit163 = PairWithPosition.make(simpleSymbol58, PairWithPosition.make(simpleSymbol58, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 70506), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 70500);
        Lit162 = PairWithPosition.make(Lit6, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 69800);
        Lit161 = PairWithPosition.make(Lit36, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 69792), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 69786);
        Lit160 = (SimpleSymbol) new SimpleSymbol("Get").readResolve();
        SimpleSymbol simpleSymbol59 = Lit36;
        Lit159 = PairWithPosition.make(simpleSymbol59, PairWithPosition.make(simpleSymbol59, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 70506), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 70500);
        Lit158 = (SimpleSymbol) new SimpleSymbol("Url").readResolve();
        Lit157 = PairWithPosition.make(Lit6, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 69800);
        Lit156 = PairWithPosition.make(Lit36, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 69792), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 69786);
        Lit155 = PairWithPosition.make(Lit36, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 66170), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 66164);
        Lit154 = PairWithPosition.make(Lit36, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 66013), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 66007);
        Lit153 = PairWithPosition.make(Lit36, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 65858), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 65852);
        Lit152 = PairWithPosition.make(Lit36, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 65700), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 65694);
        Lit151 = PairWithPosition.make(Lit36, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 66170), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 66164);
        Lit150 = IntNum.make(-10066330);
        Lit149 = (SimpleSymbol) new SimpleSymbol("TextColor").readResolve();
        Lit148 = PairWithPosition.make(Lit36, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 66013), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 66007);
        Lit147 = (SimpleSymbol) new SimpleSymbol("Button1").readResolve();
        Lit146 = PairWithPosition.make(Lit36, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 65858), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 65852);
        Lit145 = (SimpleSymbol) new SimpleSymbol("Card_View3").readResolve();
        Lit143 = PairWithPosition.make(Lit36, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 65700), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 65694);
        Lit142 = IntNum.make(-1);
        Lit141 = (SimpleSymbol) new SimpleSymbol("BackgroundColor").readResolve();
        Lit140 = (SimpleSymbol) new SimpleSymbol("p$darkmode").readResolve();
        SimpleSymbol simpleSymbol60 = Lit446;
        Lit139 = PairWithPosition.make(simpleSymbol60, PairWithPosition.make(simpleSymbol60, PairWithPosition.make(simpleSymbol60, PairWithPosition.make(simpleSymbol60, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61977), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61972), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61967), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61961);
        Lit138 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61937), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61932);
        Lit137 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61827), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61822);
        Lit136 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61716), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61711);
        Lit135 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61607), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61602);
        SimpleSymbol simpleSymbol61 = Lit446;
        Lit134 = PairWithPosition.make(simpleSymbol61, PairWithPosition.make(simpleSymbol61, PairWithPosition.make(simpleSymbol61, PairWithPosition.make(simpleSymbol61, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61977), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61972), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61967), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61961);
        Lit133 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61937), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61932);
        Lit132 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61827), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61822);
        Lit131 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61716), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61711);
        Lit130 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61607), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 61602);
        Lit129 = (SimpleSymbol) new SimpleSymbol("g$exchange").readResolve();
        SimpleSymbol simpleSymbol62 = Lit144;
        Lit128 = PairWithPosition.make(simpleSymbol62, PairWithPosition.make(simpleSymbol62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 57455), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 57447);
        SimpleSymbol simpleSymbol63 = Lit144;
        Lit127 = PairWithPosition.make(simpleSymbol63, PairWithPosition.make(simpleSymbol63, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 57455), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 57447);
        Lit126 = IntNum.make(2);
        Lit125 = (SimpleSymbol) new SimpleSymbol("$x").readResolve();
        Lit124 = (SimpleSymbol) new SimpleSymbol("p$decimal").readResolve();
        SimpleSymbol simpleSymbol64 = Lit446;
        Lit123 = PairWithPosition.make(simpleSymbol64, PairWithPosition.make(simpleSymbol64, PairWithPosition.make(simpleSymbol64, PairWithPosition.make(simpleSymbol64, PairWithPosition.make(simpleSymbol64, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55706), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55701), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55696), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55691), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55685);
        Lit122 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55661), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55656);
        SimpleSymbol simpleSymbol65 = Lit36;
        Lit121 = PairWithPosition.make(simpleSymbol65, PairWithPosition.make(simpleSymbol65, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55627), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55621);
        Lit120 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55191), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55186);
        SimpleSymbol simpleSymbol66 = Lit36;
        Lit119 = PairWithPosition.make(simpleSymbol66, PairWithPosition.make(simpleSymbol66, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55157), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55151);
        Lit118 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 54721), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 54716);
        SimpleSymbol simpleSymbol67 = Lit36;
        Lit117 = PairWithPosition.make(simpleSymbol67, PairWithPosition.make(simpleSymbol67, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 54687), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 54681);
        Lit116 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 54250), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 54245);
        SimpleSymbol simpleSymbol68 = Lit36;
        Lit115 = PairWithPosition.make(simpleSymbol68, PairWithPosition.make(simpleSymbol68, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 54216), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 54210);
        Lit114 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 53780), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 53775);
        SimpleSymbol simpleSymbol69 = Lit36;
        Lit113 = PairWithPosition.make(simpleSymbol69, PairWithPosition.make(simpleSymbol69, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 53746), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 53740);
        SimpleSymbol simpleSymbol70 = Lit446;
        Lit112 = PairWithPosition.make(simpleSymbol70, PairWithPosition.make(simpleSymbol70, PairWithPosition.make(simpleSymbol70, PairWithPosition.make(simpleSymbol70, PairWithPosition.make(simpleSymbol70, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55706), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55701), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55696), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55691), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55685);
        Lit111 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55661), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55656);
        SimpleSymbol simpleSymbol71 = Lit36;
        Lit110 = PairWithPosition.make(simpleSymbol71, PairWithPosition.make(simpleSymbol71, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55627), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55621);
        Lit109 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55191), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55186);
        SimpleSymbol simpleSymbol72 = Lit36;
        Lit108 = PairWithPosition.make(simpleSymbol72, PairWithPosition.make(simpleSymbol72, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55157), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 55151);
        Lit107 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 54721), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 54716);
        SimpleSymbol simpleSymbol73 = Lit36;
        Lit106 = PairWithPosition.make(simpleSymbol73, PairWithPosition.make(simpleSymbol73, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 54687), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 54681);
        Lit105 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 54250), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 54245);
        SimpleSymbol simpleSymbol74 = Lit36;
        Lit104 = PairWithPosition.make(simpleSymbol74, PairWithPosition.make(simpleSymbol74, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 54216), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 54210);
        Lit103 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 53780), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 53775);
        SimpleSymbol simpleSymbol75 = Lit36;
        Lit102 = PairWithPosition.make(simpleSymbol75, PairWithPosition.make(simpleSymbol75, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 53746), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 53740);
        Lit101 = (SimpleSymbol) new SimpleSymbol("g$data_url").readResolve();
        SimpleSymbol simpleSymbol76 = Lit446;
        Lit100 = PairWithPosition.make(simpleSymbol76, PairWithPosition.make(simpleSymbol76, PairWithPosition.make(simpleSymbol76, PairWithPosition.make(simpleSymbol76, PairWithPosition.make(simpleSymbol76, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 51304), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 51299), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 51294), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 51289), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 51283);
        Lit99 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 51259), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 51254);
        SimpleSymbol simpleSymbol77 = Lit36;
        Lit98 = PairWithPosition.make(simpleSymbol77, PairWithPosition.make(simpleSymbol77, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 51225), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 51219);
        Lit97 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50867), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50862);
        SimpleSymbol simpleSymbol78 = Lit36;
        Lit96 = PairWithPosition.make(simpleSymbol78, PairWithPosition.make(simpleSymbol78, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50833), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50827);
        Lit95 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50440), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50435);
        SimpleSymbol simpleSymbol79 = Lit36;
        Lit94 = PairWithPosition.make(simpleSymbol79, PairWithPosition.make(simpleSymbol79, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50406), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50400);
        Lit93 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50036), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50031);
        SimpleSymbol simpleSymbol80 = Lit36;
        Lit92 = PairWithPosition.make(simpleSymbol80, PairWithPosition.make(simpleSymbol80, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50002), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 49996);
        Lit91 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 49609), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 49604);
        SimpleSymbol simpleSymbol81 = Lit36;
        Lit90 = PairWithPosition.make(simpleSymbol81, PairWithPosition.make(simpleSymbol81, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 49575), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 49569);
        SimpleSymbol simpleSymbol82 = Lit446;
        Lit89 = PairWithPosition.make(simpleSymbol82, PairWithPosition.make(simpleSymbol82, PairWithPosition.make(simpleSymbol82, PairWithPosition.make(simpleSymbol82, PairWithPosition.make(simpleSymbol82, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 51304), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 51299), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 51294), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 51289), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 51283);
        Lit88 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 51259), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 51254);
        SimpleSymbol simpleSymbol83 = Lit36;
        Lit87 = PairWithPosition.make(simpleSymbol83, PairWithPosition.make(simpleSymbol83, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 51225), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 51219);
        Lit86 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50867), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50862);
        SimpleSymbol simpleSymbol84 = Lit36;
        Lit85 = PairWithPosition.make(simpleSymbol84, PairWithPosition.make(simpleSymbol84, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50833), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50827);
        Lit84 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50440), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50435);
        SimpleSymbol simpleSymbol85 = Lit36;
        Lit83 = PairWithPosition.make(simpleSymbol85, PairWithPosition.make(simpleSymbol85, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50406), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50400);
        Lit82 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50036), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50031);
        SimpleSymbol simpleSymbol86 = Lit36;
        Lit81 = PairWithPosition.make(simpleSymbol86, PairWithPosition.make(simpleSymbol86, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 50002), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 49996);
        Lit80 = PairWithPosition.make(Lit444, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 49609), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 49604);
        SimpleSymbol simpleSymbol87 = Lit36;
        Lit79 = PairWithPosition.make(simpleSymbol87, PairWithPosition.make(simpleSymbol87, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 49575), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 49569);
        Lit78 = (SimpleSymbol) new SimpleSymbol("g$slidejson").readResolve();
        Lit77 = PairWithPosition.make(Lit36, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 37064), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 37058);
        Lit76 = PairWithPosition.make(Lit36, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36553), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36547);
        Lit75 = PairWithPosition.make(Lit241, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36400);
        Lit74 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36389);
        SimpleSymbol simpleSymbol88 = Lit36;
        Lit73 = PairWithPosition.make(simpleSymbol88, PairWithPosition.make(simpleSymbol88, PairWithPosition.make(simpleSymbol88, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36366), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36361), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36355);
        SimpleSymbol simpleSymbol89 = Lit444;
        SimpleSymbol simpleSymbol90 = Lit443;
        Lit72 = PairWithPosition.make(simpleSymbol89, PairWithPosition.make(simpleSymbol90, PairWithPosition.make(simpleSymbol90, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36326), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36322), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36317);
        SimpleSymbol simpleSymbol91 = Lit36;
        Lit71 = PairWithPosition.make(simpleSymbol91, PairWithPosition.make(simpleSymbol91, PairWithPosition.make(simpleSymbol91, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36181), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36176), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36170);
        SimpleSymbol simpleSymbol92 = Lit36;
        Lit70 = PairWithPosition.make(simpleSymbol92, PairWithPosition.make(simpleSymbol92, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35799), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35793);
        Lit69 = PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35510);
        SimpleSymbol simpleSymbol93 = Lit443;
        Lit68 = PairWithPosition.make(simpleSymbol93, PairWithPosition.make(simpleSymbol93, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35486), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35481);
        SimpleSymbol simpleSymbol94 = Lit36;
        Lit67 = PairWithPosition.make(simpleSymbol94, PairWithPosition.make(simpleSymbol94, PairWithPosition.make(simpleSymbol94, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35258), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35253), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35247);
        SimpleSymbol simpleSymbol95 = Lit444;
        SimpleSymbol simpleSymbol96 = Lit443;
        Lit66 = PairWithPosition.make(simpleSymbol95, PairWithPosition.make(simpleSymbol96, PairWithPosition.make(simpleSymbol96, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35218), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35214), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35209);
        Lit65 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34980);
        SimpleSymbol simpleSymbol97 = Lit36;
        Lit64 = PairWithPosition.make(simpleSymbol97, PairWithPosition.make(simpleSymbol97, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34963), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34957);
        SimpleSymbol simpleSymbol98 = Lit36;
        Lit63 = PairWithPosition.make(simpleSymbol98, PairWithPosition.make(simpleSymbol98, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34927), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34921);
        SimpleSymbol simpleSymbol99 = Lit36;
        Lit62 = PairWithPosition.make(simpleSymbol99, PairWithPosition.make(simpleSymbol99, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34759), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34753);
        Lit61 = PairWithPosition.make(Lit36, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34617), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34611);
        SimpleSymbol simpleSymbol100 = Lit36;
        Lit60 = PairWithPosition.make(simpleSymbol100, PairWithPosition.make(simpleSymbol100, PairWithPosition.make(simpleSymbol100, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34503), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34498), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34492);
        SimpleSymbol simpleSymbol101 = Lit444;
        SimpleSymbol simpleSymbol102 = Lit443;
        Lit59 = PairWithPosition.make(simpleSymbol101, PairWithPosition.make(simpleSymbol102, PairWithPosition.make(simpleSymbol102, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34463), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34459), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34454);
        SimpleSymbol simpleSymbol103 = Lit36;
        Lit58 = PairWithPosition.make(simpleSymbol103, PairWithPosition.make(simpleSymbol103, PairWithPosition.make(simpleSymbol103, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34322), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34317), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34311);
        SimpleSymbol simpleSymbol104 = Lit444;
        SimpleSymbol simpleSymbol105 = Lit443;
        Lit57 = PairWithPosition.make(simpleSymbol104, PairWithPosition.make(simpleSymbol105, PairWithPosition.make(simpleSymbol105, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34282), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34278), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34273);
        SimpleSymbol simpleSymbol106 = Lit444;
        SimpleSymbol simpleSymbol107 = Lit443;
        Lit56 = PairWithPosition.make(simpleSymbol106, PairWithPosition.make(simpleSymbol107, PairWithPosition.make(simpleSymbol107, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34143), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34139), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34134);
        SimpleSymbol simpleSymbol108 = Lit444;
        SimpleSymbol simpleSymbol109 = Lit443;
        Lit55 = PairWithPosition.make(simpleSymbol108, PairWithPosition.make(simpleSymbol109, PairWithPosition.make(simpleSymbol109, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34084), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34080), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34075);
        Lit54 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 33467);
        Lit53 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 33310);
        Lit52 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 33018);
        Lit51 = PairWithPosition.make(Lit36, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 37064), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 37058);
        Lit50 = (SimpleSymbol) new SimpleSymbol("LoadBannerAd").readResolve();
        Lit49 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement7").readResolve();
        Lit48 = (SimpleSymbol) new SimpleSymbol("Facebook_Banner1").readResolve();
        Lit47 = PairWithPosition.make(Lit36, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36553), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36547);
        Lit46 = PairWithPosition.make(Lit241, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36400);
        Lit45 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36389);
        SimpleSymbol simpleSymbol110 = Lit36;
        Lit44 = PairWithPosition.make(simpleSymbol110, PairWithPosition.make(simpleSymbol110, PairWithPosition.make(simpleSymbol110, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36366), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36361), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36355);
        SimpleSymbol simpleSymbol111 = Lit444;
        SimpleSymbol simpleSymbol112 = Lit443;
        Lit43 = PairWithPosition.make(simpleSymbol111, PairWithPosition.make(simpleSymbol112, PairWithPosition.make(simpleSymbol112, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36326), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36322), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36317);
        SimpleSymbol simpleSymbol113 = Lit36;
        Lit42 = PairWithPosition.make(simpleSymbol113, PairWithPosition.make(simpleSymbol113, PairWithPosition.make(simpleSymbol113, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36181), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36176), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 36170);
        SimpleSymbol simpleSymbol114 = Lit36;
        Lit41 = PairWithPosition.make(simpleSymbol114, PairWithPosition.make(simpleSymbol114, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35799), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35793);
        Lit40 = PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35510);
        SimpleSymbol simpleSymbol115 = Lit443;
        Lit39 = PairWithPosition.make(simpleSymbol115, PairWithPosition.make(simpleSymbol115, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35486), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35481);
        Lit38 = (SimpleSymbol) new SimpleSymbol("p$webPost").readResolve();
        Lit37 = (SimpleSymbol) new SimpleSymbol("p$getBanner").readResolve();
        SimpleSymbol simpleSymbol116 = Lit36;
        Lit35 = PairWithPosition.make(simpleSymbol116, PairWithPosition.make(simpleSymbol116, PairWithPosition.make(simpleSymbol116, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35258), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35253), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35247);
        SimpleSymbol simpleSymbol117 = Lit444;
        SimpleSymbol simpleSymbol118 = Lit443;
        Lit34 = PairWithPosition.make(simpleSymbol117, PairWithPosition.make(simpleSymbol118, PairWithPosition.make(simpleSymbol118, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35218), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35214), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 35209);
        Lit33 = (SimpleSymbol) new SimpleSymbol("g$header").readResolve();
        Lit32 = (SimpleSymbol) new SimpleSymbol("Text").readResolve();
        Lit31 = (SimpleSymbol) new SimpleSymbol("Label1").readResolve();
        Lit30 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34980);
        SimpleSymbol simpleSymbol119 = Lit36;
        Lit29 = PairWithPosition.make(simpleSymbol119, PairWithPosition.make(simpleSymbol119, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34963), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34957);
        SimpleSymbol simpleSymbol120 = Lit36;
        Lit28 = PairWithPosition.make(simpleSymbol120, PairWithPosition.make(simpleSymbol120, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34927), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34921);
        SimpleSymbol simpleSymbol121 = Lit36;
        Lit27 = PairWithPosition.make(simpleSymbol121, PairWithPosition.make(simpleSymbol121, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34759), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34753);
        Lit26 = PairWithPosition.make(Lit36, PairWithPosition.make(Lit443, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34617), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34611);
        Lit25 = (SimpleSymbol) new SimpleSymbol("GetValue").readResolve();
        Lit24 = (SimpleSymbol) new SimpleSymbol("TinyDBLogin").readResolve();
        SimpleSymbol simpleSymbol122 = Lit36;
        Lit23 = PairWithPosition.make(simpleSymbol122, PairWithPosition.make(simpleSymbol122, PairWithPosition.make(simpleSymbol122, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34503), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34498), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34492);
        SimpleSymbol simpleSymbol123 = Lit444;
        SimpleSymbol simpleSymbol124 = Lit443;
        Lit22 = PairWithPosition.make(simpleSymbol123, PairWithPosition.make(simpleSymbol124, PairWithPosition.make(simpleSymbol124, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34463), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34459), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34454);
        SimpleSymbol simpleSymbol125 = Lit36;
        Lit21 = PairWithPosition.make(simpleSymbol125, PairWithPosition.make(simpleSymbol125, PairWithPosition.make(simpleSymbol125, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34322), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34317), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34311);
        SimpleSymbol simpleSymbol126 = Lit444;
        SimpleSymbol simpleSymbol127 = Lit443;
        Lit20 = PairWithPosition.make(simpleSymbol126, PairWithPosition.make(simpleSymbol127, PairWithPosition.make(simpleSymbol127, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34282), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34278), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34273);
        SimpleSymbol simpleSymbol128 = Lit444;
        SimpleSymbol simpleSymbol129 = Lit443;
        Lit19 = PairWithPosition.make(simpleSymbol128, PairWithPosition.make(simpleSymbol129, PairWithPosition.make(simpleSymbol129, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34143), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34139), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34134);
        Lit18 = (SimpleSymbol) new SimpleSymbol("g$chart").readResolve();
        SimpleSymbol simpleSymbol130 = Lit444;
        SimpleSymbol simpleSymbol131 = Lit443;
        Lit17 = PairWithPosition.make(simpleSymbol130, PairWithPosition.make(simpleSymbol131, PairWithPosition.make(simpleSymbol131, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34084), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34080), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 34075);
        Lit16 = (SimpleSymbol) new SimpleSymbol("$name").readResolve();
        Lit15 = (SimpleSymbol) new SimpleSymbol("GoToUrl").readResolve();
        Lit14 = (SimpleSymbol) new SimpleSymbol("ClearCaches").readResolve();
        Lit13 = (SimpleSymbol) new SimpleSymbol("ClearCookies").readResolve();
        Lit12 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 33467);
        Lit11 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 33310);
        Lit10 = (SimpleSymbol) new SimpleSymbol("JsonTextDecode").readResolve();
        Lit9 = (SimpleSymbol) new SimpleSymbol("Web1").readResolve();
        Lit8 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrChart1.yail", 33018);
        Lit7 = (SimpleSymbol) new SimpleSymbol("g$selectedSymbol").readResolve();
        Lit5 = (SimpleSymbol) new SimpleSymbol("Visible").readResolve();
        Lit4 = (SimpleSymbol) new SimpleSymbol("Web_View1").readResolve();
        Lit3 = (SimpleSymbol) new SimpleSymbol("p$loadchart").readResolve();
        Lit2 = (SimpleSymbol) new SimpleSymbol("*the-null-value*").readResolve();
        Lit1 = (SimpleSymbol) new SimpleSymbol("getMessage").readResolve();
        Lit0 = (SimpleSymbol) new SimpleSymbol("scrChart1").readResolve();
    }

    public scrChart1() {
        ModuleInfo.register(this);
        frame frameVar = new frame();
        frameVar.$main = this;
        this.get$Mnsimple$Mnname = new ModuleMethod(frameVar, 5, Lit429, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.onCreate = new ModuleMethod(frameVar, 6, "onCreate", FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.android$Mnlog$Mnform = new ModuleMethod(frameVar, 7, Lit430, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.add$Mnto$Mnform$Mnenvironment = new ModuleMethod(frameVar, 8, Lit431, 8194);
        this.lookup$Mnin$Mnform$Mnenvironment = new ModuleMethod(frameVar, 9, Lit432, 8193);
        this.is$Mnbound$Mnin$Mnform$Mnenvironment = new ModuleMethod(frameVar, 11, Lit433, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.add$Mnto$Mnglobal$Mnvar$Mnenvironment = new ModuleMethod(frameVar, 12, Lit434, 8194);
        this.add$Mnto$Mnevents = new ModuleMethod(frameVar, 13, Lit435, 8194);
        this.add$Mnto$Mncomponents = new ModuleMethod(frameVar, 14, Lit436, 16388);
        this.add$Mnto$Mnglobal$Mnvars = new ModuleMethod(frameVar, 15, Lit437, 8194);
        this.add$Mnto$Mnform$Mndo$Mnafter$Mncreation = new ModuleMethod(frameVar, 16, Lit438, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.send$Mnerror = new ModuleMethod(frameVar, 17, Lit439, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.process$Mnexception = new ModuleMethod(frameVar, 18, "process-exception", FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.dispatchEvent = new ModuleMethod(frameVar, 19, Lit440, 16388);
        this.dispatchGenericEvent = new ModuleMethod(frameVar, 20, Lit441, 16388);
        this.lookup$Mnhandler = new ModuleMethod(frameVar, 21, Lit442, 8194);
        ModuleMethod moduleMethod = new ModuleMethod(frameVar, 22, null, 0);
        moduleMethod.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:627");
        lambda$Fn1 = moduleMethod;
        this.$define = new ModuleMethod(frameVar, 23, "$define", 0);
        lambda$Fn2 = new ModuleMethod(frameVar, 24, null, 0);
        lambda$Fn4 = new ModuleMethod(frameVar, 25, null, 0);
        lambda$Fn3 = new ModuleMethod(frameVar, 26, null, 0);
        lambda$Fn5 = new ModuleMethod(frameVar, 27, null, 0);
        lambda$Fn6 = new ModuleMethod(frameVar, 28, null, 0);
        lambda$Fn7 = new ModuleMethod(frameVar, 29, null, 0);
        lambda$Fn8 = new ModuleMethod(frameVar, 30, null, 0);
        lambda$Fn9 = new ModuleMethod(frameVar, 31, null, 0);
        lambda$Fn10 = new ModuleMethod(frameVar, 32, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn12 = new ModuleMethod(frameVar, 33, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn11 = new ModuleMethod(frameVar, 34, null, 0);
        lambda$Fn13 = new ModuleMethod(frameVar, 35, null, 0);
        lambda$Fn14 = new ModuleMethod(frameVar, 36, null, 0);
        lambda$Fn16 = new ModuleMethod(frameVar, 37, null, 0);
        lambda$Fn15 = new ModuleMethod(frameVar, 38, null, 0);
        lambda$Fn17 = new ModuleMethod(frameVar, 39, null, 0);
        lambda$Fn19 = new ModuleMethod(frameVar, 40, null, 0);
        lambda$Fn18 = new ModuleMethod(frameVar, 41, null, 0);
        lambda$Fn20 = new ModuleMethod(frameVar, 42, null, 0);
        lambda$Fn22 = new ModuleMethod(frameVar, 43, null, 0);
        lambda$Fn21 = new ModuleMethod(frameVar, 44, null, 0);
        lambda$Fn23 = new ModuleMethod(frameVar, 45, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn26 = new ModuleMethod(frameVar, 46, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn25 = new ModuleMethod(frameVar, 47, null, 0);
        lambda$Fn28 = new ModuleMethod(frameVar, 48, null, 12291);
        lambda$Fn31 = new ModuleMethod(frameVar, 49, null, 12291);
        lambda$Fn30 = new ModuleMethod(frameVar, 50, null, 0);
        lambda$Fn33 = new ModuleMethod(frameVar, 51, null, 16388);
        lambda$Fn35 = new ModuleMethod(frameVar, 52, null, 16388);
        lambda$Fn34 = new ModuleMethod(frameVar, 53, null, 0);
        lambda$Fn36 = new ModuleMethod(frameVar, 54, null, 0);
        this.scrChart1$Initialize = new ModuleMethod(frameVar, 55, Lit272, 0);
        this.scrChart1$ErrorOccurred = new ModuleMethod(frameVar, 56, Lit280, 16388);
        this.scrChart1$BackPressed = new ModuleMethod(frameVar, 57, Lit282, 0);
        lambda$Fn37 = new ModuleMethod(frameVar, 58, null, 0);
        lambda$Fn38 = new ModuleMethod(frameVar, 59, null, 0);
        lambda$Fn39 = new ModuleMethod(frameVar, 60, null, 0);
        lambda$Fn40 = new ModuleMethod(frameVar, 61, null, 0);
        lambda$Fn41 = new ModuleMethod(frameVar, 62, null, 0);
        lambda$Fn42 = new ModuleMethod(frameVar, 63, null, 0);
        this.Label11$Click = new ModuleMethod(frameVar, 64, Lit316, 0);
        lambda$Fn43 = new ModuleMethod(frameVar, 65, null, 0);
        lambda$Fn44 = new ModuleMethod(frameVar, 66, null, 0);
        lambda$Fn45 = new ModuleMethod(frameVar, 67, null, 0);
        lambda$Fn46 = new ModuleMethod(frameVar, 68, null, 0);
        this.Button1$Click = new ModuleMethod(frameVar, 69, Lit327, 0);
        lambda$Fn47 = new ModuleMethod(frameVar, 70, null, 0);
        lambda$Fn48 = new ModuleMethod(frameVar, 71, null, 0);
        lambda$Fn49 = new ModuleMethod(frameVar, 72, null, 0);
        lambda$Fn50 = new ModuleMethod(frameVar, 73, null, 0);
        lambda$Fn51 = new ModuleMethod(frameVar, 74, null, 0);
        lambda$Fn52 = new ModuleMethod(frameVar, 75, null, 0);
        this.Web_View1$PageLoaded = new ModuleMethod(frameVar, 76, Lit340, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn53 = new ModuleMethod(frameVar, 77, null, 0);
        lambda$Fn54 = new ModuleMethod(frameVar, 78, null, 0);
        lambda$Fn55 = new ModuleMethod(frameVar, 79, null, 0);
        lambda$Fn56 = new ModuleMethod(frameVar, 80, null, 0);
        lambda$Fn57 = new ModuleMethod(frameVar, 81, null, 0);
        lambda$Fn58 = new ModuleMethod(frameVar, 82, null, 0);
        this.wvBanner$WebViewStringChange = new ModuleMethod(frameVar, 83, Lit363, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn59 = new ModuleMethod(frameVar, 84, null, 0);
        lambda$Fn60 = new ModuleMethod(frameVar, 85, null, 0);
        this.Clock1$Timer = new ModuleMethod(frameVar, 86, Lit377, 0);
        this.Web1$GotText = new ModuleMethod(frameVar, 87, Lit414, 16388);
        lambda$Fn61 = new ModuleMethod(frameVar, 88, null, 0);
        lambda$Fn62 = new ModuleMethod(frameVar, 89, null, 0);
        this.HTML_Parser1$ErrorOccurred = new ModuleMethod(frameVar, 90, Lit428, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
    }

    static Object lambda2() {
        return null;
    }

    static String lambda6() {
        return "";
    }

    static String lambda7() {
        return "";
    }

    static String lambda8() {
        return "<big>{ID}</big><br><font color=green> {price}</font><small><font color-gray> {change}</font></small>";
    }

    public void androidLogForm(Object obj) {
    }

    public Object lookupInFormEnvironment(Symbol symbol) {
        return lookupInFormEnvironment(symbol, Boolean.FALSE);
    }

    @Override // java.lang.Runnable
    public void run() {
        CallContext callContext = CallContext.getInstance();
        Consumer consumer = callContext.consumer;
        callContext.consumer = VoidConsumer.instance;
        try {
            run(callContext);
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        ModuleBody.runCleanup(callContext, th, consumer);
    }

    public final void run(CallContext callContext) {
        Consumer consumer;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        scrChart1 scrchart1;
        Object obj6;
        Consumer consumer2 = callContext.consumer;
        Object objFind = require.find("com.google.youngandroid.runtime");
        try {
            ((Runnable) objFind).run();
            this.$Stdebug$Mnform$St = Boolean.FALSE;
            this.form$Mnenvironment = Environment.make(Lit0.toString());
            FString fStringStringAppend = strings.stringAppend(Lit0.toString(), "-global-vars");
            this.global$Mnvar$Mnenvironment = Environment.make(fStringStringAppend == null ? null : fStringStringAppend.toString());
            scrChart1 = null;
            this.form$Mnname$Mnsymbol = Lit0;
            this.events$Mnto$Mnregister = LList.Empty;
            this.components$Mnto$Mncreate = LList.Empty;
            this.global$Mnvars$Mnto$Mncreate = LList.Empty;
            this.form$Mndo$Mnafter$Mncreation = LList.Empty;
            Object objFind2 = require.find("com.google.youngandroid.runtime");
            try {
                ((Runnable) objFind2).run();
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit3, lambda$Fn2), consumer2);
                } else {
                    addToGlobalVars(Lit3, lambda$Fn3);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit7, ""), consumer2);
                } else {
                    addToGlobalVars(Lit7, lambda$Fn5);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit78, ""), consumer2);
                } else {
                    addToGlobalVars(Lit78, lambda$Fn6);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit33, "<big>{ID}</big><br><font color=green> {price}</font><small><font color-gray> {change}</font></small>"), consumer2);
                } else {
                    addToGlobalVars(Lit33, lambda$Fn7);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    SimpleSymbol simpleSymbol = Lit18;
                    ModuleMethod moduleMethod = runtime.make$Mnyail$Mndictionary;
                    obj3 = "hsffejnp";
                    Pair pairList1 = LList.list1(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Stocks", runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("GAWRU\u0012\u0000\u001f0?4-)~>&p&;3$,,o4)$)%3h#<<'?y-73\u001f\f\u0015\u001d\u001bM9;:C\u0010\u001a\u0017\n\u000b4\u001e\r\u000eW:\u0012\u0006\u001c\u0006\u001b\u00044\u000f\r\u0018", "hsffejnp"), Lit79, "deobfuscate text")), Lit80, "make a pair"));
                    obj5 = "Stocks";
                    obj2 = "zqabqgvu";
                    obj4 = "Index";
                    obj = "Future";
                    LList.chain4(pairList1, runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Option", runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("_TOVN\u0014\u0012\u0005RZXSL\u0002&<f9)7; 0\u007f (77*8&m&36(.k,\u0003\u0015?f+)/\u0003\u0019\t\u0017\u000eK#-(\\\u0006\u0010\u0006\u0006\u001f(\u0006\u0012\u001cW%\u0014\u0018\u0000\u001a\u000e\u0018>\u001a\u000b\u0002", "zlpltf"), Lit81, "deobfuscate text")), Lit82, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Index", runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("ZBSWF\u001e\u001b\u001b]<0(:r%\"m%?67 7k#0+&>)/s)%.#({1,9\u0006\u001e\u0011\n\u0019Q\"1#Q\u0014\r\u0015\u0016\u0010>\u0007\u001f\n@8\u000e\u001d\u0016\u001f\t\u0000#\r\u0011\u0003", "zqabqgvu"), Lit83, "deobfuscate text")), Lit84, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Future", runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("_TOVN\u0014\u0012\u0005RZXSL\u0002&<f9)7; 0\u007f)-7+73&m&36(.k,\u0003\u0015?f+)/\u0003\u0019\t\u0017\u000eK#-(\\\u0006\u0010\u0006\u0006\u001f(\u0006\u0012\u001cW%\u0014\u0018\u0000\u001a\u000e\u0018>\u001a\u000b\u0002", "zlpltf"), Lit85, "deobfuscate text")), Lit86, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("ETF", runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("@^]\\\\\t}\u007f0 :>#x46t$6=)*2r%6'7h 9!+7r44-\u001d\u0011\u001d\b\u0013I=%<C\u001b\u0012\u0018\u000e\u000b7\u001b\u0010\u0002_1\u000b\u0005\u0002\u0004\u0006\f!\u0007\t\u001c", "mnjnns"), Lit87, "deobfuscate text")), Lit88, "make a pair"));
                    consumer = consumer2;
                    Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(moduleMethod, pairList1, Lit89, "make a dictionary")), consumer);
                    scrchart1 = this;
                } else {
                    consumer = consumer2;
                    obj = "Future";
                    obj2 = "zqabqgvu";
                    obj3 = "hsffejnp";
                    obj4 = "Index";
                    obj5 = "Stocks";
                    scrchart1 = this;
                    scrchart1.addToGlobalVars(Lit18, lambda$Fn8);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    SimpleSymbol simpleSymbol2 = Lit101;
                    ModuleMethod moduleMethod2 = runtime.make$Mnyail$Mndictionary;
                    Pair pairList12 = LList.list1(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2(obj5, runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("fbvut1!\u0000Q\\UJH\u001d_I\u0011P\u0003\u001aVKW\u0010UJENDPySOBC\nQ\u001a\u0001.5-5/;\f&(7(&&x>&<.?$**l\b\u0004\u000by1  &+\u0001\u0002A9<,;Y\u000b\u001f\u0012\u0017\u0006\u0003$\u000e\r\u000f\u001d\u000f\u001e0\f\u000e\u001b\rY\u0019,#\u0016", obj3), Lit102, "deobfuscate text")), Lit103, "make a pair"));
                    obj6 = "Option";
                    LList.chain4(pairList12, runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Option", runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("IB]DP\n\u0000\u0017DLJAB\fTN\u0010Z\u0002\u000bVZX\rJZ^O +\u00186$\t)?9;j.v{/9-+/+%//! o$;:*(i\u0006\u001d\u0003\u0004\u001d\u001d\u0000\u0000X\u001d\u0013\u001d\u001e\t>\u001f\u0014\u0006\u0003\u0012\u001a\u0005\t1\u0014\u000eH\u0013> \u0006", "zlpltf"), Lit104, "deobfuscate text")), Lit105, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2(obj4, runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("ucpva?8:B]SI]\u0013FC\u0002Q\u0005\u0019CEN\nFKCMQ^`Y\\CE\tD\u0014\u0018T&,3,.\u0002?\"$) %m0?&=>\")?b\u0011\u000e\u0018x7#5(2;\u0011@??95@\u0001\f\u0013\u0011\u0005\u0016*\u000e\u000b\u0011\u0016\u000f\u000b\t2\u0010\u0015\u0011\u0014K\u001d;!\n", obj2), Lit106, "deobfuscate text")), Lit107, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2(obj, runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("IB]DP\n\u0000\u0017DLJAB\fTN\u0010Z\u0002\u000bVZX\rJZ^O +\u00186$\t)?9;j.v{/9-+/+%//! o$;:*(i\u0006\u001d\u0003\u0004\u001d\u001d\u0000\u0000X\u001d\u0013\u001d\u001e\t>\u001f\u0014\u0006\u0003\u0012\u001a\u0005\t1\u0014\u000eH\u0013> \u0006", "zlpltf"), Lit108, "deobfuscate text")), Lit109, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("ETF", runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("f`j`{.&\u0018HU@FX\u001eYH\u0003P\u000f\tZIH\u001aNSVAIKmPMDL\u0004E\n\u001c4(7;8$\u0015\"-631:n>=%.=8?%s\u000f\u001c\u0012p$,0%-\u0000\u0010A5/ 9F\u0001\u0004\u000b\u0004\t\u000e?\u001a\u000e\r\u001b\u0000\u0010$\u001c\u0013\u0001\u0010C\u0017;<\u000f", "hqzsjui"), Lit110, "deobfuscate text")), Lit111, "make a pair"));
                    Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol2, runtime.callYailPrimitive(moduleMethod2, pairList12, Lit112, "make a dictionary")), consumer);
                } else {
                    obj6 = "Option";
                    scrchart1.addToGlobalVars(Lit101, lambda$Fn9);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit124, lambda$Fn10), consumer);
                } else {
                    scrchart1.addToGlobalVars(Lit124, lambda$Fn11);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit129, runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list4(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2(obj6, "NSE_FO"), Lit130, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2(obj5, "NSE_EQ"), Lit131, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2(obj4, "NSE_INDEX"), Lit132, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Futures", "NSE_FO"), Lit133, "make a pair")), Lit134, "make a dictionary")), consumer);
                } else {
                    scrchart1.addToGlobalVars(Lit129, lambda$Fn13);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit140, lambda$Fn14), consumer);
                } else {
                    scrchart1.addToGlobalVars(Lit140, lambda$Fn15);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit37, lambda$Fn17), consumer);
                } else {
                    scrchart1.addToGlobalVars(Lit37, lambda$Fn18);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit164, lambda$Fn20), consumer);
                } else {
                    scrchart1.addToGlobalVars(Lit164, lambda$Fn21);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit186, lambda$Fn23), consumer);
                } else {
                    scrchart1.addToGlobalVars(Lit186, lambda$Fn25);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit192, lambda$Fn28), consumer);
                } else {
                    scrchart1.addToGlobalVars(Lit192, lambda$Fn30);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit38, lambda$Fn33), consumer);
                } else {
                    scrchart1.addToGlobalVars(Lit38, lambda$Fn34);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit249, Lit250, Lit144);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit251, Boolean.TRUE, Lit6);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit252, Lit253, Lit144);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit254, "vt17_4", Lit36);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit255, "VirtualTrading_icon.png", Lit36);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit256, Lit257, Lit144);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit258, Lit259, Lit144);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit260, Boolean.FALSE, Lit6);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit261, Boolean.TRUE, Lit6);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit262, Boolean.FALSE, Lit6);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit263, Boolean.FALSE, Lit6);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit264, Boolean.FALSE, Lit6);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit265, "Responsive", Lit36);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit266, "vt_splash.png", Lit36);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit267, Boolean.FALSE, Lit6);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit268, "31", Lit36);
                    runtime.setAndCoerceProperty$Ex(Lit0, Lit269, "scrChart1", Lit36);
                    Values.writeValues(runtime.setAndCoerceProperty$Ex(Lit0, Lit270, Boolean.FALSE, Lit6), consumer);
                } else {
                    scrchart1.addToFormDoAfterCreation(new Promise(lambda$Fn36));
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    runtime.addToCurrentFormEnvironment(Lit272, scrchart1.scrChart1$Initialize);
                } else {
                    scrchart1.addToFormEnvironment(Lit272, scrchart1.scrChart1$Initialize);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "scrChart1", "Initialize");
                } else {
                    scrchart1.addToEvents(Lit0, Lit273);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    runtime.addToCurrentFormEnvironment(Lit280, scrchart1.scrChart1$ErrorOccurred);
                } else {
                    scrchart1.addToFormEnvironment(Lit280, scrchart1.scrChart1$ErrorOccurred);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "scrChart1", "ErrorOccurred");
                } else {
                    scrchart1.addToEvents(Lit0, Lit281);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    runtime.addToCurrentFormEnvironment(Lit282, scrchart1.scrChart1$BackPressed);
                } else {
                    scrchart1.addToFormEnvironment(Lit282, scrchart1.scrChart1$BackPressed);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "scrChart1", "BackPressed");
                } else {
                    scrchart1.addToEvents(Lit0, Lit283);
                }
                scrchart1.Card_View3 = null;
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit284, Lit145, lambda$Fn37), consumer);
                } else {
                    scrchart1.addToComponents(Lit0, Lit299, Lit145, lambda$Fn38);
                }
                scrchart1.Horizontal_Arrangement6 = null;
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addComponentWithinRepl(Lit145, Lit300, Lit301, lambda$Fn39), consumer);
                } else {
                    scrchart1.addToComponents(Lit145, Lit305, Lit301, lambda$Fn40);
                }
                scrchart1.Label11 = null;
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addComponentWithinRepl(Lit301, Lit306, Lit307, lambda$Fn41), consumer);
                } else {
                    scrchart1.addToComponents(Lit301, Lit315, Lit307, lambda$Fn42);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    runtime.addToCurrentFormEnvironment(Lit316, scrchart1.Label11$Click);
                } else {
                    scrchart1.addToFormEnvironment(Lit316, scrchart1.Label11$Click);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Label11", "Click");
                } else {
                    scrchart1.addToEvents(Lit307, Lit317);
                }
                scrchart1.Label1 = null;
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addComponentWithinRepl(Lit301, Lit318, Lit31, lambda$Fn43), consumer);
                } else {
                    scrchart1.addToComponents(Lit301, Lit322, Lit31, lambda$Fn44);
                }
                scrchart1.Button1 = null;
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addComponentWithinRepl(Lit301, Lit323, Lit147, lambda$Fn45), consumer);
                } else {
                    scrchart1.addToComponents(Lit301, Lit326, Lit147, lambda$Fn46);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    runtime.addToCurrentFormEnvironment(Lit327, scrchart1.Button1$Click);
                } else {
                    scrchart1.addToFormEnvironment(Lit327, scrchart1.Button1$Click);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button1", "Click");
                } else {
                    scrchart1.addToEvents(Lit147, Lit317);
                }
                scrchart1.Linear_Progressbar1 = null;
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit328, Lit329, lambda$Fn47), consumer);
                } else {
                    scrchart1.addToComponents(Lit0, Lit331, Lit329, lambda$Fn48);
                }
                scrchart1.Vertical_Arrangement1 = null;
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit332, Lit333, lambda$Fn49), consumer);
                } else {
                    scrchart1.addToComponents(Lit0, Lit335, Lit333, lambda$Fn50);
                }
                scrchart1.Web_View1 = null;
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addComponentWithinRepl(Lit333, Lit336, Lit4, lambda$Fn51), consumer);
                } else {
                    scrchart1.addToComponents(Lit333, Lit337, Lit4, lambda$Fn52);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    runtime.addToCurrentFormEnvironment(Lit340, scrchart1.Web_View1$PageLoaded);
                } else {
                    scrchart1.addToFormEnvironment(Lit340, scrchart1.Web_View1$PageLoaded);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Web_View1", "PageLoaded");
                } else {
                    scrchart1.addToEvents(Lit4, Lit341);
                }
                scrchart1.Facebook_Banner1 = null;
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit342, Lit48, lambda$Fn53), consumer);
                } else {
                    scrchart1.addToComponents(Lit0, Lit343, Lit48, lambda$Fn54);
                }
                scrchart1.Horizontal_Arrangement7 = null;
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit344, Lit49, lambda$Fn55), consumer);
                } else {
                    scrchart1.addToComponents(Lit0, Lit346, Lit49, lambda$Fn56);
                }
                scrchart1.wvBanner = null;
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addComponentWithinRepl(Lit49, Lit347, Lit200, lambda$Fn57), consumer);
                } else {
                    scrchart1.addToComponents(Lit49, Lit348, Lit200, lambda$Fn58);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    runtime.addToCurrentFormEnvironment(Lit363, scrchart1.wvBanner$WebViewStringChange);
                } else {
                    scrchart1.addToFormEnvironment(Lit363, scrchart1.wvBanner$WebViewStringChange);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "wvBanner", "WebViewStringChange");
                } else {
                    scrchart1.addToEvents(Lit200, Lit364);
                }
                scrchart1.Clock1 = null;
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit365, Lit338, lambda$Fn59), consumer);
                } else {
                    scrchart1.addToComponents(Lit0, Lit368, Lit338, lambda$Fn60);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    runtime.addToCurrentFormEnvironment(Lit377, scrchart1.Clock1$Timer);
                } else {
                    scrchart1.addToFormEnvironment(Lit377, scrchart1.Clock1$Timer);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Clock1", "Timer");
                } else {
                    scrchart1.addToEvents(Lit338, Lit378);
                }
                scrchart1.Web1 = null;
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit379, Lit9, Boolean.FALSE), consumer);
                } else {
                    scrchart1.addToComponents(Lit0, Lit380, Lit9, Boolean.FALSE);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    runtime.addToCurrentFormEnvironment(Lit414, scrchart1.Web1$GotText);
                } else {
                    scrchart1.addToFormEnvironment(Lit414, scrchart1.Web1$GotText);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Web1", "GotText");
                } else {
                    scrchart1.addToEvents(Lit9, Lit415);
                }
                scrchart1.Notifier1 = null;
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit416, Lit277, Boolean.FALSE), consumer);
                } else {
                    scrchart1.addToComponents(Lit0, Lit417, Lit277, Boolean.FALSE);
                }
                scrchart1.Activity_Starter1 = null;
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit418, Lit358, Boolean.FALSE), consumer);
                } else {
                    scrchart1.addToComponents(Lit0, Lit419, Lit358, Boolean.FALSE);
                }
                scrchart1.TinyDBLogin = null;
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit420, Lit24, lambda$Fn61), consumer);
                } else {
                    scrchart1.addToComponents(Lit0, Lit422, Lit24, lambda$Fn62);
                }
                scrchart1.HTML_Parser1 = null;
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit423, Lit424, Boolean.FALSE), consumer);
                } else {
                    scrchart1.addToComponents(Lit0, Lit425, Lit424, Boolean.FALSE);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    runtime.addToCurrentFormEnvironment(Lit428, scrchart1.HTML_Parser1$ErrorOccurred);
                } else {
                    scrchart1.addToFormEnvironment(Lit428, scrchart1.HTML_Parser1$ErrorOccurred);
                }
                if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
                    EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "HTML_Parser1", "ErrorOccurred");
                } else {
                    scrchart1.addToEvents(Lit424, Lit281);
                }
                runtime.initRuntime();
            } catch (ClassCastException e) {
                throw new WrongType(e, "java.lang.Runnable.run()", 1, objFind2);
            }
        } catch (ClassCastException e2) {
            throw new WrongType(e2, "java.lang.Runnable.run()", 1, objFind);
        }
    }

    static Object lambda3() throws Throwable {
        SimpleSymbol simpleSymbol;
        SimpleSymbol simpleSymbol2;
        Pair pairList1;
        PairWithPosition pairWithPosition;
        ModuleMethod moduleMethod;
        Pair pairList2;
        PairWithPosition pairWithPosition2;
        runtime.setAndCoerceProperty$Ex(Lit4, Lit5, Boolean.FALSE, Lit6);
        SimpleSymbol simpleSymbol3 = Lit7;
        if (runtime.callYailPrimitive(runtime.string$Mnempty$Qu, LList.list1(runtime.callYailPrimitive(runtime.get$Mnstart$Mnvalue, LList.Empty, LList.Empty, "get start value")), Lit8, "is text empty?") != Boolean.FALSE) {
            simpleSymbol = Lit9;
            simpleSymbol2 = Lit10;
            pairList1 = LList.list1("{\"entity_type\":\"Stocks\",\"id\":\"INFY\",\"lotsize\":1,\"search_id\":\"infosys-ltd\",\"stream_id\":\"1594_NSE\",\"title\":\"Infosys Ltd.\",\"underlying_search_id\":\"null\",\"token\":\"1@1594\"}");
            pairWithPosition = Lit11;
        } else {
            simpleSymbol = Lit9;
            simpleSymbol2 = Lit10;
            pairList1 = LList.list1(runtime.callYailPrimitive(runtime.get$Mnstart$Mnvalue, LList.Empty, LList.Empty, "get start value"));
            pairWithPosition = Lit12;
        }
        runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol3, runtime.callComponentMethod(simpleSymbol, simpleSymbol2, pairList1, pairWithPosition));
        Object objLookupGlobalVarInCurrentFormEnvironment = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit7, runtime.$Stthe$Mnnull$Mnvalue$St);
        runtime.callComponentMethod(Lit4, Lit13, LList.Empty, LList.Empty);
        runtime.callComponentMethod(Lit4, Lit14, LList.Empty, LList.Empty);
        SimpleSymbol simpleSymbol4 = Lit4;
        SimpleSymbol simpleSymbol5 = Lit15;
        ModuleMethod moduleMethod2 = strings.string$Mnappend;
        boolean z = objLookupGlobalVarInCurrentFormEnvironment instanceof Package;
        Object objCallYailPrimitive = runtime.callYailPrimitive(runtime.string$Mnreplace$Mnall, LList.list3(runtime.callYailPrimitive(runtime.string$Mnreplace$Mnall, LList.list3(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnlookup, LList.list3("entity_type", z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit16), " is not bound in the current context"), "Unbound Variable") : objLookupGlobalVarInCurrentFormEnvironment, ""), Lit17, "dictionary lookup"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit18, runtime.$Stthe$Mnnull$Mnvalue$St), ""), Lit19, "dictionary lookup"), "{ID}", runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnlookup, LList.list3(OSOutcomeConstants.OUTCOME_ID, z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit16), " is not bound in the current context"), "Unbound Variable") : objLookupGlobalVarInCurrentFormEnvironment, ""), Lit20, "dictionary lookup")), Lit21, "replace all"), "{sid}", runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnlookup, LList.list3("search_id", z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit16), " is not bound in the current context"), "Unbound Variable") : objLookupGlobalVarInCurrentFormEnvironment, ""), Lit22, "dictionary lookup")), Lit23, "replace all");
        if (runtime.callComponentMethod(Lit24, Lit25, LList.list2("Darkmode", Boolean.FALSE), Lit26) != Boolean.FALSE) {
            moduleMethod = runtime.text$Mndeobfuscate;
            pairList2 = LList.list2("L\u001d\u0012\u001c\u0005\u000eB\u0007\u0003\u0013\u0019", "acsqomzg");
            pairWithPosition2 = Lit27;
        } else {
            moduleMethod = runtime.text$Mndeobfuscate;
            pairList2 = LList.list2("K\u001c\u0011\u001d\n\u000fA\u000e\f\u0007\u0019\u0004", "acsqomzg");
            pairWithPosition2 = Lit28;
        }
        runtime.callComponentMethod(simpleSymbol4, simpleSymbol5, LList.list1(runtime.callYailPrimitive(moduleMethod2, LList.list2(objCallYailPrimitive, runtime.callYailPrimitive(moduleMethod, pairList2, pairWithPosition2, "deobfuscate text")), Lit29, "join")), Lit30);
        runtime.setAndCoerceProperty$Ex(Lit31, Lit32, runtime.callYailPrimitive(runtime.string$Mnreplace$Mnall, LList.list3(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit33, runtime.$Stthe$Mnnull$Mnvalue$St), "{ID}", runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnlookup, LList.list3(OSOutcomeConstants.OUTCOME_ID, z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit16), " is not bound in the current context"), "Unbound Variable") : objLookupGlobalVarInCurrentFormEnvironment, ""), Lit34, "dictionary lookup")), Lit35, "replace all"), Lit36);
        Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit37, runtime.$Stthe$Mnnull$Mnvalue$St));
        Scheme.applyToArgs.applyN(new Object[]{runtime.lookupGlobalVarInCurrentFormEnvironment(Lit38, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list1(runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list2("content-type", "application/json"), Lit39, "make a list")), Lit40, "make a list"), runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("^DS./\u007fz}(!1.z.55/#2'\"1,#p; +k<=#y3*Q,\u0017\u001a\u0014\u0007\u0004\u001a;\u001f\u0019R7\u0013\f\u0003\u0007\u001c\u0019\u00006\u0011\r\f\u000e\b\u0014\u0003\u000f B", "tqgabxii"), Lit41, "deobfuscate text"), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnalist$Mnto$Mndict, LList.list1(runtime.callComponentMethod(Lit9, Lit10, LList.list1(runtime.callYailPrimitive(runtime.string$Mnreplace$Mnall, LList.list3(runtime.callYailPrimitive(runtime.string$Mnreplace$Mnall, LList.list3("{\"UserId\":\"\",\"SessionId\":\"[key]\",\"MultipleTokens\":\"[tokens]\"}", "[key]", ""), Lit42, "replace all"), "[tokens]", runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnlookup, LList.list3("token", runtime.lookupGlobalVarInCurrentFormEnvironment(Lit7, runtime.$Stthe$Mnnull$Mnvalue$St), ""), Lit43, "dictionary lookup")), Lit44, "replace all")), Lit45)), Lit46, "convert an alist to a dictionary"), runtime.lookupInCurrentFormEnvironment(Lit9)});
        if (runtime.callComponentMethod(Lit24, Lit25, LList.list2("PRO", Boolean.FALSE), Lit47) != Boolean.FALSE) {
            runtime.setAndCoerceProperty$Ex(Lit48, Lit5, Boolean.FALSE, Lit6);
            return runtime.setAndCoerceProperty$Ex(Lit49, Lit5, Boolean.FALSE, Lit6);
        }
        runtime.setAndCoerceProperty$Ex(Lit48, Lit5, Boolean.TRUE, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit49, Lit5, Boolean.TRUE, Lit6);
        return runtime.callComponentMethod(Lit48, Lit50, LList.list2("501783923220874_6208687012530508", FacebookBannerSize.StandardBanner), Lit51);
    }

    static Procedure lambda4() {
        return lambda$Fn4;
    }

    static Object lambda5() throws Throwable {
        SimpleSymbol simpleSymbol;
        SimpleSymbol simpleSymbol2;
        Pair pairList1;
        PairWithPosition pairWithPosition;
        ModuleMethod moduleMethod;
        Pair pairList2;
        PairWithPosition pairWithPosition2;
        runtime.setAndCoerceProperty$Ex(Lit4, Lit5, Boolean.FALSE, Lit6);
        SimpleSymbol simpleSymbol3 = Lit7;
        if (runtime.callYailPrimitive(runtime.string$Mnempty$Qu, LList.list1(runtime.callYailPrimitive(runtime.get$Mnstart$Mnvalue, LList.Empty, LList.Empty, "get start value")), Lit52, "is text empty?") != Boolean.FALSE) {
            simpleSymbol = Lit9;
            simpleSymbol2 = Lit10;
            pairList1 = LList.list1("{\"entity_type\":\"Stocks\",\"id\":\"INFY\",\"lotsize\":1,\"search_id\":\"infosys-ltd\",\"stream_id\":\"1594_NSE\",\"title\":\"Infosys Ltd.\",\"underlying_search_id\":\"null\",\"token\":\"1@1594\"}");
            pairWithPosition = Lit53;
        } else {
            simpleSymbol = Lit9;
            simpleSymbol2 = Lit10;
            pairList1 = LList.list1(runtime.callYailPrimitive(runtime.get$Mnstart$Mnvalue, LList.Empty, LList.Empty, "get start value"));
            pairWithPosition = Lit54;
        }
        runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol3, runtime.callComponentMethod(simpleSymbol, simpleSymbol2, pairList1, pairWithPosition));
        Object objLookupGlobalVarInCurrentFormEnvironment = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit7, runtime.$Stthe$Mnnull$Mnvalue$St);
        runtime.callComponentMethod(Lit4, Lit13, LList.Empty, LList.Empty);
        runtime.callComponentMethod(Lit4, Lit14, LList.Empty, LList.Empty);
        SimpleSymbol simpleSymbol4 = Lit4;
        SimpleSymbol simpleSymbol5 = Lit15;
        ModuleMethod moduleMethod2 = strings.string$Mnappend;
        boolean z = objLookupGlobalVarInCurrentFormEnvironment instanceof Package;
        Object objCallYailPrimitive = runtime.callYailPrimitive(runtime.string$Mnreplace$Mnall, LList.list3(runtime.callYailPrimitive(runtime.string$Mnreplace$Mnall, LList.list3(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnlookup, LList.list3("entity_type", z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit16), " is not bound in the current context"), "Unbound Variable") : objLookupGlobalVarInCurrentFormEnvironment, ""), Lit55, "dictionary lookup"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit18, runtime.$Stthe$Mnnull$Mnvalue$St), ""), Lit56, "dictionary lookup"), "{ID}", runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnlookup, LList.list3(OSOutcomeConstants.OUTCOME_ID, z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit16), " is not bound in the current context"), "Unbound Variable") : objLookupGlobalVarInCurrentFormEnvironment, ""), Lit57, "dictionary lookup")), Lit58, "replace all"), "{sid}", runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnlookup, LList.list3("search_id", z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit16), " is not bound in the current context"), "Unbound Variable") : objLookupGlobalVarInCurrentFormEnvironment, ""), Lit59, "dictionary lookup")), Lit60, "replace all");
        if (runtime.callComponentMethod(Lit24, Lit25, LList.list2("Darkmode", Boolean.FALSE), Lit61) != Boolean.FALSE) {
            moduleMethod = runtime.text$Mndeobfuscate;
            pairList2 = LList.list2("L\u001d\u0012\u001c\u0005\u000eB\u0007\u0003\u0013\u0019", "acsqomzg");
            pairWithPosition2 = Lit62;
        } else {
            moduleMethod = runtime.text$Mndeobfuscate;
            pairList2 = LList.list2("K\u001c\u0011\u001d\n\u000fA\u000e\f\u0007\u0019\u0004", "acsqomzg");
            pairWithPosition2 = Lit63;
        }
        runtime.callComponentMethod(simpleSymbol4, simpleSymbol5, LList.list1(runtime.callYailPrimitive(moduleMethod2, LList.list2(objCallYailPrimitive, runtime.callYailPrimitive(moduleMethod, pairList2, pairWithPosition2, "deobfuscate text")), Lit64, "join")), Lit65);
        runtime.setAndCoerceProperty$Ex(Lit31, Lit32, runtime.callYailPrimitive(runtime.string$Mnreplace$Mnall, LList.list3(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit33, runtime.$Stthe$Mnnull$Mnvalue$St), "{ID}", runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnlookup, LList.list3(OSOutcomeConstants.OUTCOME_ID, z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit16), " is not bound in the current context"), "Unbound Variable") : objLookupGlobalVarInCurrentFormEnvironment, ""), Lit66, "dictionary lookup")), Lit67, "replace all"), Lit36);
        Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit37, runtime.$Stthe$Mnnull$Mnvalue$St));
        Scheme.applyToArgs.applyN(new Object[]{runtime.lookupGlobalVarInCurrentFormEnvironment(Lit38, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list1(runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list2("content-type", "application/json"), Lit68, "make a list")), Lit69, "make a list"), runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("^DS./\u007fz}(!1.z.55/#2'\"1,#p; +k<=#y3*Q,\u0017\u001a\u0014\u0007\u0004\u001a;\u001f\u0019R7\u0013\f\u0003\u0007\u001c\u0019\u00006\u0011\r\f\u000e\b\u0014\u0003\u000f B", "tqgabxii"), Lit70, "deobfuscate text"), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnalist$Mnto$Mndict, LList.list1(runtime.callComponentMethod(Lit9, Lit10, LList.list1(runtime.callYailPrimitive(runtime.string$Mnreplace$Mnall, LList.list3(runtime.callYailPrimitive(runtime.string$Mnreplace$Mnall, LList.list3("{\"UserId\":\"\",\"SessionId\":\"[key]\",\"MultipleTokens\":\"[tokens]\"}", "[key]", ""), Lit71, "replace all"), "[tokens]", runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnlookup, LList.list3("token", runtime.lookupGlobalVarInCurrentFormEnvironment(Lit7, runtime.$Stthe$Mnnull$Mnvalue$St), ""), Lit72, "dictionary lookup")), Lit73, "replace all")), Lit74)), Lit75, "convert an alist to a dictionary"), runtime.lookupInCurrentFormEnvironment(Lit9)});
        if (runtime.callComponentMethod(Lit24, Lit25, LList.list2("PRO", Boolean.FALSE), Lit76) != Boolean.FALSE) {
            runtime.setAndCoerceProperty$Ex(Lit48, Lit5, Boolean.FALSE, Lit6);
            return runtime.setAndCoerceProperty$Ex(Lit49, Lit5, Boolean.FALSE, Lit6);
        }
        runtime.setAndCoerceProperty$Ex(Lit48, Lit5, Boolean.TRUE, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit49, Lit5, Boolean.TRUE, Lit6);
        return runtime.callComponentMethod(Lit48, Lit50, LList.list2("501783923220874_6208687012530508", FacebookBannerSize.StandardBanner), Lit77);
    }

    static Object lambda9() {
        ModuleMethod moduleMethod = runtime.make$Mnyail$Mndictionary;
        Pair pairList1 = LList.list1(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Stocks", runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("GAWRU\u0012\u0000\u001f0?4-)~>&p&;3$,,o4)$)%3h#<<'?y-73\u001f\f\u0015\u001d\u001bM9;:C\u0010\u001a\u0017\n\u000b4\u001e\r\u000eW:\u0012\u0006\u001c\u0006\u001b\u00044\u000f\r\u0018", "hsffejnp"), Lit90, "deobfuscate text")), Lit91, "make a pair"));
        LList.chain4(pairList1, runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Option", runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("_TOVN\u0014\u0012\u0005RZXSL\u0002&<f9)7; 0\u007f (77*8&m&36(.k,\u0003\u0015?f+)/\u0003\u0019\t\u0017\u000eK#-(\\\u0006\u0010\u0006\u0006\u001f(\u0006\u0012\u001cW%\u0014\u0018\u0000\u001a\u000e\u0018>\u001a\u000b\u0002", "zlpltf"), Lit92, "deobfuscate text")), Lit93, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Index", runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("ZBSWF\u001e\u001b\u001b]<0(:r%\"m%?67 7k#0+&>)/s)%.#({1,9\u0006\u001e\u0011\n\u0019Q\"1#Q\u0014\r\u0015\u0016\u0010>\u0007\u001f\n@8\u000e\u001d\u0016\u001f\t\u0000#\r\u0011\u0003", "zqabqgvu"), Lit94, "deobfuscate text")), Lit95, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Future", runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("_TOVN\u0014\u0012\u0005RZXSL\u0002&<f9)7; 0\u007f)-7+73&m&36(.k,\u0003\u0015?f+)/\u0003\u0019\t\u0017\u000eK#-(\\\u0006\u0010\u0006\u0006\u001f(\u0006\u0012\u001cW%\u0014\u0018\u0000\u001a\u000e\u0018>\u001a\u000b\u0002", "zlpltf"), Lit96, "deobfuscate text")), Lit97, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("ETF", runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("@^]\\\\\t}\u007f0 :>#x46t$6=)*2r%6'7h 9!+7r44-\u001d\u0011\u001d\b\u0013I=%<C\u001b\u0012\u0018\u000e\u000b7\u001b\u0010\u0002_1\u000b\u0005\u0002\u0004\u0006\f!\u0007\t\u001c", "mnjnns"), Lit98, "deobfuscate text")), Lit99, "make a pair"));
        return runtime.callYailPrimitive(moduleMethod, pairList1, Lit100, "make a dictionary");
    }

    static Object lambda10() {
        ModuleMethod moduleMethod = runtime.make$Mnyail$Mndictionary;
        Pair pairList1 = LList.list1(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Stocks", runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("fbvut1!\u0000Q\\UJH\u001d_I\u0011P\u0003\u001aVKW\u0010UJENDPySOBC\nQ\u001a\u0001.5-5/;\f&(7(&&x>&<.?$**l\b\u0004\u000by1  &+\u0001\u0002A9<,;Y\u000b\u001f\u0012\u0017\u0006\u0003$\u000e\r\u000f\u001d\u000f\u001e0\f\u000e\u001b\rY\u0019,#\u0016", "hsffejnp"), Lit113, "deobfuscate text")), Lit114, "make a pair"));
        LList.chain4(pairList1, runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Option", runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("IB]DP\n\u0000\u0017DLJAB\fTN\u0010Z\u0002\u000bVZX\rJZ^O +\u00186$\t)?9;j.v{/9-+/+%//! o$;:*(i\u0006\u001d\u0003\u0004\u001d\u001d\u0000\u0000X\u001d\u0013\u001d\u001e\t>\u001f\u0014\u0006\u0003\u0012\u001a\u0005\t1\u0014\u000eH\u0013> \u0006", "zlpltf"), Lit115, "deobfuscate text")), Lit116, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Index", runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("ucpva?8:B]SI]\u0013FC\u0002Q\u0005\u0019CEN\nFKCMQ^`Y\\CE\tD\u0014\u0018T&,3,.\u0002?\"$) %m0?&=>\")?b\u0011\u000e\u0018x7#5(2;\u0011@??95@\u0001\f\u0013\u0011\u0005\u0016*\u000e\u000b\u0011\u0016\u000f\u000b\t2\u0010\u0015\u0011\u0014K\u001d;!\n", "zqabqgvu"), Lit117, "deobfuscate text")), Lit118, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Future", runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("IB]DP\n\u0000\u0017DLJAB\fTN\u0010Z\u0002\u000bVZX\rJZ^O +\u00186$\t)?9;j.v{/9-+/+%//! o$;:*(i\u0006\u001d\u0003\u0004\u001d\u001d\u0000\u0000X\u001d\u0013\u001d\u001e\t>\u001f\u0014\u0006\u0003\u0012\u001a\u0005\t1\u0014\u000eH\u0013> \u0006", "zlpltf"), Lit119, "deobfuscate text")), Lit120, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("ETF", runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("f`j`{.&\u0018HU@FX\u001eYH\u0003P\u000f\tZIH\u001aNSVAIKmPMDL\u0004E\n\u001c4(7;8$\u0015\"-631:n>=%.=8?%s\u000f\u001c\u0012p$,0%-\u0000\u0010A5/ 9F\u0001\u0004\u000b\u0004\t\u000e?\u001a\u000e\r\u001b\u0000\u0010$\u001c\u0013\u0001\u0010C\u0017;<\u000f", "hqzsjui"), Lit121, "deobfuscate text")), Lit122, "make a pair"));
        return runtime.callYailPrimitive(moduleMethod, pairList1, Lit123, "make a dictionary");
    }

    static Object lambda11(Object obj) {
        ModuleMethod moduleMethod = runtime.format$Mnas$Mndecimal;
        if (obj instanceof Package) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit125), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callYailPrimitive(moduleMethod, LList.list2(obj, Lit126), Lit127, "format as decimal");
    }

    static Procedure lambda12() {
        return lambda$Fn12;
    }

    static Object lambda13(Object obj) {
        ModuleMethod moduleMethod = runtime.format$Mnas$Mndecimal;
        if (obj instanceof Package) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit125), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callYailPrimitive(moduleMethod, LList.list2(obj, Lit126), Lit128, "format as decimal");
    }

    static Object lambda14() {
        return runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list4(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Option", "NSE_FO"), Lit135, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Stocks", "NSE_EQ"), Lit136, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Index", "NSE_INDEX"), Lit137, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Futures", "NSE_FO"), Lit138, "make a pair")), Lit139, "make a dictionary");
    }

    static Object lambda15() {
        runtime.setAndCoerceProperty$Ex(Lit0, Lit141, runtime.callComponentMethod(Lit24, Lit25, LList.list2("Level1BG", Lit142), Lit143), Lit144);
        runtime.setAndCoerceProperty$Ex(Lit145, Lit141, runtime.callComponentMethod(Lit24, Lit25, LList.list2("Level2BG", Lit142), Lit146), Lit144);
        runtime.setAndCoerceProperty$Ex(Lit147, Lit141, runtime.callComponentMethod(Lit24, Lit25, LList.list2("Level2BG", Lit142), Lit148), Lit144);
        return runtime.setAndCoerceProperty$Ex(Lit147, Lit149, runtime.callComponentMethod(Lit24, Lit25, LList.list2("LightText", Lit150), Lit151), Lit144);
    }

    static Procedure lambda16() {
        return lambda$Fn16;
    }

    static Object lambda17() {
        runtime.setAndCoerceProperty$Ex(Lit0, Lit141, runtime.callComponentMethod(Lit24, Lit25, LList.list2("Level1BG", Lit142), Lit152), Lit144);
        runtime.setAndCoerceProperty$Ex(Lit145, Lit141, runtime.callComponentMethod(Lit24, Lit25, LList.list2("Level2BG", Lit142), Lit153), Lit144);
        runtime.setAndCoerceProperty$Ex(Lit147, Lit141, runtime.callComponentMethod(Lit24, Lit25, LList.list2("Level2BG", Lit142), Lit154), Lit144);
        return runtime.setAndCoerceProperty$Ex(Lit147, Lit149, runtime.callComponentMethod(Lit24, Lit25, LList.list2("LightText", Lit150), Lit155), Lit144);
    }

    /* compiled from: scrChart1.yail */
    public class frame extends ModuleBody {
        scrChart1 $main;

        @Override // gnu.expr.ModuleBody
        public Object apply0(ModuleMethod moduleMethod) throws Throwable {
            switch (moduleMethod.selector) {
                case 22:
                    return scrChart1.lambda2();
                case 23:
                    this.$main.$define();
                    return Values.empty;
                case 24:
                    return scrChart1.lambda3();
                case 25:
                    return scrChart1.lambda5();
                case 26:
                    return scrChart1.lambda4();
                case 27:
                    return scrChart1.lambda6();
                case 28:
                    return scrChart1.lambda7();
                case 29:
                    return scrChart1.lambda8();
                case 30:
                    return scrChart1.lambda9();
                case 31:
                    return scrChart1.lambda10();
                case 32:
                case 33:
                case 45:
                case 46:
                case 48:
                case 49:
                case 51:
                case 52:
                case 56:
                case 76:
                case 83:
                case 87:
                default:
                    return super.apply0(moduleMethod);
                case 34:
                    return scrChart1.lambda12();
                case 35:
                    return scrChart1.lambda14();
                case 36:
                    return scrChart1.lambda15();
                case 37:
                    return scrChart1.lambda17();
                case 38:
                    return scrChart1.lambda16();
                case 39:
                    return scrChart1.lambda18();
                case 40:
                    return scrChart1.lambda20();
                case 41:
                    return scrChart1.lambda19();
                case 42:
                    return scrChart1.lambda21();
                case 43:
                    return scrChart1.lambda23();
                case 44:
                    return scrChart1.lambda22();
                case 47:
                    return scrChart1.lambda26();
                case 50:
                    return scrChart1.lambda31();
                case 53:
                    return scrChart1.lambda35();
                case 54:
                    return scrChart1.lambda37();
                case 55:
                    return this.$main.scrChart1$Initialize();
                case 57:
                    return this.$main.scrChart1$BackPressed();
                case 58:
                    return scrChart1.lambda38();
                case 59:
                    return scrChart1.lambda39();
                case 60:
                    return scrChart1.lambda40();
                case 61:
                    return scrChart1.lambda41();
                case 62:
                    return scrChart1.lambda42();
                case 63:
                    return scrChart1.lambda43();
                case 64:
                    return this.$main.Label11$Click();
                case 65:
                    return scrChart1.lambda44();
                case 66:
                    return scrChart1.lambda45();
                case 67:
                    return scrChart1.lambda46();
                case 68:
                    return scrChart1.lambda47();
                case 69:
                    return this.$main.Button1$Click();
                case 70:
                    return scrChart1.lambda48();
                case 71:
                    return scrChart1.lambda49();
                case 72:
                    return scrChart1.lambda50();
                case 73:
                    return scrChart1.lambda51();
                case 74:
                    return scrChart1.lambda52();
                case 75:
                    return scrChart1.lambda53();
                case 77:
                    return scrChart1.lambda54();
                case 78:
                    return scrChart1.lambda55();
                case 79:
                    return scrChart1.lambda56();
                case 80:
                    return scrChart1.lambda57();
                case 81:
                    return scrChart1.lambda58();
                case 82:
                    return scrChart1.lambda59();
                case 84:
                    return scrChart1.lambda60();
                case 85:
                    return scrChart1.lambda61();
                case 86:
                    return this.$main.Clock1$Timer();
                case 88:
                    return scrChart1.lambda62();
                case 89:
                    return scrChart1.lambda63();
            }
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) throws Throwable {
            int i = moduleMethod.selector;
            if (i == 5) {
                return this.$main.getSimpleName(obj);
            }
            if (i == 6) {
                try {
                    this.$main.onCreate((Bundle) obj);
                    return Values.empty;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "onCreate", 1, obj);
                }
            }
            if (i == 7) {
                this.$main.androidLogForm(obj);
                return Values.empty;
            }
            if (i == 9) {
                try {
                    return this.$main.lookupInFormEnvironment((Symbol) obj);
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "lookup-in-form-environment", 1, obj);
                }
            }
            if (i == 11) {
                try {
                    return this.$main.isBoundInFormEnvironment((Symbol) obj) ? Boolean.TRUE : Boolean.FALSE;
                } catch (ClassCastException e3) {
                    throw new WrongType(e3, "is-bound-in-form-environment", 1, obj);
                }
            }
            if (i == 76) {
                return this.$main.Web_View1$PageLoaded(obj);
            }
            if (i == 83) {
                return this.$main.wvBanner$WebViewStringChange(obj);
            }
            if (i == 90) {
                return this.$main.HTML_Parser1$ErrorOccurred(obj);
            }
            if (i == 32) {
                return scrChart1.lambda11(obj);
            }
            if (i == 33) {
                return scrChart1.lambda13(obj);
            }
            if (i == 45) {
                return scrChart1.lambda24(obj);
            }
            if (i == 46) {
                return scrChart1.lambda27(obj);
            }
            switch (i) {
                case 16:
                    this.$main.addToFormDoAfterCreation(obj);
                    return Values.empty;
                case 17:
                    this.$main.sendError(obj);
                    return Values.empty;
                case 18:
                    this.$main.processException(obj);
                    return Values.empty;
                default:
                    return super.apply1(moduleMethod, obj);
            }
        }

        @Override // gnu.expr.ModuleBody
        public Object apply3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3) {
            int i = moduleMethod.selector;
            return i != 48 ? i != 49 ? super.apply3(moduleMethod, obj, obj2, obj3) : scrChart1.lambda32(obj, obj2, obj3) : scrChart1.lambda29(obj, obj2, obj3);
        }

        @Override // gnu.expr.ModuleBody
        public int match3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, CallContext callContext) {
            int i = moduleMethod.selector;
            if (i != 48 && i != 49) {
                return super.match3(moduleMethod, obj, obj2, obj3, callContext);
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.value3 = obj3;
            callContext.proc = moduleMethod;
            callContext.pc = 3;
            return 0;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
            int i = moduleMethod.selector;
            if (i == 14) {
                this.$main.addToComponents(obj, obj2, obj3, obj4);
                return Values.empty;
            }
            if (i == 56) {
                return this.$main.scrChart1$ErrorOccurred(obj, obj2, obj3, obj4);
            }
            if (i == 87) {
                return this.$main.Web1$GotText(obj, obj2, obj3, obj4);
            }
            if (i == 19) {
                try {
                    try {
                        try {
                            try {
                                return this.$main.dispatchEvent((Component) obj, (String) obj2, (String) obj3, (Object[]) obj4) ? Boolean.TRUE : Boolean.FALSE;
                            } catch (ClassCastException e) {
                                throw new WrongType(e, "dispatchEvent", 4, obj4);
                            }
                        } catch (ClassCastException e2) {
                            throw new WrongType(e2, "dispatchEvent", 3, obj3);
                        }
                    } catch (ClassCastException e3) {
                        throw new WrongType(e3, "dispatchEvent", 2, obj2);
                    }
                } catch (ClassCastException e4) {
                    throw new WrongType(e4, "dispatchEvent", 1, obj);
                }
            }
            if (i != 20) {
                if (i != 51) {
                    return i != 52 ? super.apply4(moduleMethod, obj, obj2, obj3, obj4) : scrChart1.lambda36(obj, obj2, obj3, obj4);
                }
                return scrChart1.lambda34(obj, obj2, obj3, obj4);
            }
            try {
                try {
                    try {
                        try {
                            this.$main.dispatchGenericEvent((Component) obj, (String) obj2, obj3 != Boolean.FALSE, (Object[]) obj4);
                            return Values.empty;
                        } catch (ClassCastException e5) {
                            throw new WrongType(e5, "dispatchGenericEvent", 4, obj4);
                        }
                    } catch (ClassCastException e6) {
                        throw new WrongType(e6, "dispatchGenericEvent", 3, obj3);
                    }
                } catch (ClassCastException e7) {
                    throw new WrongType(e7, "dispatchGenericEvent", 2, obj2);
                }
            } catch (ClassCastException e8) {
                throw new WrongType(e8, "dispatchGenericEvent", 1, obj);
            }
        }

        @Override // gnu.expr.ModuleBody
        public int match0(ModuleMethod moduleMethod, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 22:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 23:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 24:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 25:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 26:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 27:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 28:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 29:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 30:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 31:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 32:
                case 33:
                case 45:
                case 46:
                case 48:
                case 49:
                case 51:
                case 52:
                case 56:
                case 76:
                case 83:
                case 87:
                default:
                    return super.match0(moduleMethod, callContext);
                case 34:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 35:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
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
                case 42:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 43:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 44:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 47:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 50:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 53:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 54:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 55:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 57:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 58:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 59:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 60:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 61:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 62:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 63:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 64:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 65:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 66:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 67:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 68:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 69:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 70:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 71:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 72:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 73:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 74:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 75:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 77:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 78:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 79:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 80:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 81:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 82:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 84:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 85:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 86:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 88:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 89:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
            }
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            int i = moduleMethod.selector;
            if (i == 5) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 6) {
                if (!(obj instanceof scrChart1)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 7) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 9) {
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 11) {
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 76) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 83) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 90) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 32) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 33) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 45) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 46) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            switch (i) {
                case 16:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 17:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 18:
                    if (!(obj instanceof scrChart1)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                default:
                    return super.match1(moduleMethod, obj, callContext);
            }
        }

        @Override // gnu.expr.ModuleBody
        public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
            int i = moduleMethod.selector;
            if (i == 8) {
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i == 9) {
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i == 12) {
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i == 13) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i == 15) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i != 21) {
                return super.match2(moduleMethod, obj, obj2, callContext);
            }
            callContext.value1 = obj;
            callContext.value2 = obj2;
            callContext.proc = moduleMethod;
            callContext.pc = 2;
            return 0;
        }

        @Override // gnu.expr.ModuleBody
        public int match4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4, CallContext callContext) {
            int i = moduleMethod.selector;
            if (i == 14) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
            }
            if (i == 56) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
            }
            if (i == 87) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
            }
            if (i == 19) {
                if (!(obj instanceof scrChart1)) {
                    return -786431;
                }
                callContext.value1 = obj;
                if (!(obj2 instanceof Component)) {
                    return -786430;
                }
                callContext.value2 = obj2;
                if (!(obj3 instanceof String)) {
                    return -786429;
                }
                callContext.value3 = obj3;
                if (!(obj4 instanceof String)) {
                    return -786428;
                }
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
            }
            if (i == 20) {
                if (!(obj instanceof scrChart1)) {
                    return -786431;
                }
                callContext.value1 = obj;
                if (!(obj2 instanceof Component)) {
                    return -786430;
                }
                callContext.value2 = obj2;
                if (!(obj3 instanceof String)) {
                    return -786429;
                }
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
            if (i != 52) {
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

        @Override // gnu.expr.ModuleBody
        public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) {
            int i = moduleMethod.selector;
            if (i == 8) {
                try {
                    this.$main.addToFormEnvironment((Symbol) obj, obj2);
                    return Values.empty;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "add-to-form-environment", 1, obj);
                }
            }
            if (i == 9) {
                try {
                    return this.$main.lookupInFormEnvironment((Symbol) obj, obj2);
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "lookup-in-form-environment", 1, obj);
                }
            }
            if (i == 12) {
                try {
                    this.$main.addToGlobalVarEnvironment((Symbol) obj, obj2);
                    return Values.empty;
                } catch (ClassCastException e3) {
                    throw new WrongType(e3, "add-to-global-var-environment", 1, obj);
                }
            }
            if (i == 13) {
                this.$main.addToEvents(obj, obj2);
                return Values.empty;
            }
            if (i != 15) {
                return i != 21 ? super.apply2(moduleMethod, obj, obj2) : this.$main.lookupHandler(obj, obj2);
            }
            this.$main.addToGlobalVars(obj, obj2);
            return Values.empty;
        }
    }

    static Object lambda18() {
        if (runtime.callYailPrimitive(runtime.yail$Mnnot, LList.list1(runtime.callComponentMethod(Lit24, Lit25, LList.list2("PRO", Boolean.FALSE), Lit156)), Lit157, "not") == Boolean.FALSE) {
            return Values.empty;
        }
        runtime.setAndCoerceProperty$Ex(Lit9, Lit158, runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("¿³§º¶éáÙ\u009c\u009c\u0099\u009b\u008d\u009fØ\u0099\u0088\u0098\u0084\u0096\u0090Í\u009d\u0089\u0092À\u0096\u0083\u008e\u0089\u0089\u009dØ\u0094Ü«®\u0095\u0097umg@x{3\"KT DcxekqnE}uZLdC`SubUKTiehlAnfzK\u0017ck^\u0003m]cTv\u0014GU^E\u0011^C\u000e\u001bbjh\"\u0019os\u00185>n\u000f\u000e&1\u0012\u0010q:\u007f=\u00180\u0007\u001b\u001e-8e\u0002\u0010\b\u000e\u0016{\u001a\u000e\r<\u001e$'\u0005X#:/G4E\r\u000e\u001a\n\u000f\f\f\u0016\u0003S$\u000f\u0016\u000f\u0011B", "qbwigrni"), Lit159, "deobfuscate text"), Lit36);
        return runtime.callComponentMethod(Lit9, Lit160, LList.Empty, LList.Empty);
    }

    static Procedure lambda19() {
        return lambda$Fn19;
    }

    static Object lambda20() {
        if (runtime.callYailPrimitive(runtime.yail$Mnnot, LList.list1(runtime.callComponentMethod(Lit24, Lit25, LList.list2("PRO", Boolean.FALSE), Lit161)), Lit162, "not") == Boolean.FALSE) {
            return Values.empty;
        }
        runtime.setAndCoerceProperty$Ex(Lit9, Lit158, runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("¿³§º¶éáÙ\u009c\u009c\u0099\u009b\u008d\u009fØ\u0099\u0088\u0098\u0084\u0096\u0090Í\u009d\u0089\u0092À\u0096\u0083\u008e\u0089\u0089\u009dØ\u0094Ü«®\u0095\u0097umg@x{3\"KT DcxekqnE}uZLdC`SubUKTiehlAnfzK\u0017ck^\u0003m]cTv\u0014GU^E\u0011^C\u000e\u001bbjh\"\u0019os\u00185>n\u000f\u000e&1\u0012\u0010q:\u007f=\u00180\u0007\u001b\u001e-8e\u0002\u0010\b\u000e\u0016{\u001a\u000e\r<\u001e$'\u0005X#:/G4E\r\u000e\u001a\n\u000f\f\f\u0016\u0003S$\u000f\u0016\u000f\u0011B", "qbwigrni"), Lit163, "deobfuscate text"), Lit36);
        return runtime.callComponentMethod(Lit9, Lit160, LList.Empty, LList.Empty);
    }

    /* compiled from: scrChart1.yail */
    public class frame0 extends ModuleBody {
        Object $name;
        Object $x;
        final ModuleMethod proc$Fn24 = new ModuleMethod(this, 1, scrChart1.Lit205, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            if (moduleMethod.selector != 1) {
                return super.apply1(moduleMethod, obj);
            }
            lambda25proc(obj);
            return Values.empty;
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            if (moduleMethod.selector != 1) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }

        public void lambda25proc(Object obj) {
            ModuleMethod moduleMethod = strings.string$Mnappend;
            Object objSignalRuntimeError = this.$name;
            if (objSignalRuntimeError instanceof Package) {
                objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrChart1.Lit16), " is not bound in the current context"), "Unbound Variable");
            }
            ApplyToArgs applyToArgs = Scheme.applyToArgs;
            Object objLookupGlobalVarInCurrentFormEnvironment = runtime.lookupGlobalVarInCurrentFormEnvironment(scrChart1.Lit192, runtime.$Stthe$Mnnull$Mnvalue$St);
            Object objCallYailPrimitive = runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("{x},{active},{img}"), scrChart1.Lit193, "list from csv row");
            ModuleMethod moduleMethod2 = runtime.make$Mnyail$Mnlist;
            Object objSignalRuntimeError2 = this.$x;
            if (objSignalRuntimeError2 instanceof Package) {
                objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrChart1.Lit125), " is not bound in the current context"), "Unbound Variable");
            }
            ModuleMethod moduleMethod3 = runtime.yail$Mnequal$Qu;
            Object objSignalRuntimeError3 = this.$x;
            if (objSignalRuntimeError3 instanceof Package) {
                objSignalRuntimeError3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrChart1.Lit125), " is not bound in the current context"), "Unbound Variable");
            }
            String str = runtime.callYailPrimitive(moduleMethod3, LList.list2(objSignalRuntimeError3, scrChart1.Lit191), scrChart1.Lit194, "=") != Boolean.FALSE ? " active" : "";
            ModuleMethod moduleMethod4 = runtime.yail$Mnalist$Mnlookup;
            Object objSignalRuntimeError4 = obj;
            if (objSignalRuntimeError4 instanceof Package) {
                objSignalRuntimeError4 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrChart1.Lit195), " is not bound in the current context"), "Unbound Variable");
            }
            this.$name = runtime.callYailPrimitive(moduleMethod, LList.list2(objSignalRuntimeError, applyToArgs.apply4(objLookupGlobalVarInCurrentFormEnvironment, "<div class=\"item{active}\"> <img onclick=\"myFunc('{x}')\" src=\"{img}\" style=\"width:100%;\"> </div>", objCallYailPrimitive, runtime.callYailPrimitive(moduleMethod2, LList.list3(objSignalRuntimeError2, str, runtime.callYailPrimitive(moduleMethod4, LList.list3("image", objSignalRuntimeError4, ""), scrChart1.Lit196, "lookup in pairs")), scrChart1.Lit197, "make a list"))), scrChart1.Lit198, "join");
            AddOp addOp = AddOp.$Pl;
            Object objSignalRuntimeError5 = this.$x;
            if (objSignalRuntimeError5 instanceof Package) {
                objSignalRuntimeError5 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrChart1.Lit125), " is not bound in the current context"), "Unbound Variable");
            }
            this.$x = runtime.callYailPrimitive(addOp, LList.list2(objSignalRuntimeError5, scrChart1.Lit191), scrChart1.Lit199, "+");
        }
    }

    /* compiled from: scrChart1.yail */
    public class frame1 extends ModuleBody {
        Object $name;
        Object $x;
        final ModuleMethod proc$Fn27 = new ModuleMethod(this, 2, scrChart1.Lit205, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            if (moduleMethod.selector != 2) {
                return super.apply1(moduleMethod, obj);
            }
            lambda28proc(obj);
            return Values.empty;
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

        public void lambda28proc(Object obj) {
            ModuleMethod moduleMethod = strings.string$Mnappend;
            Object objSignalRuntimeError = this.$name;
            if (objSignalRuntimeError instanceof Package) {
                objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrChart1.Lit16), " is not bound in the current context"), "Unbound Variable");
            }
            ApplyToArgs applyToArgs = Scheme.applyToArgs;
            Object objLookupGlobalVarInCurrentFormEnvironment = runtime.lookupGlobalVarInCurrentFormEnvironment(scrChart1.Lit192, runtime.$Stthe$Mnnull$Mnvalue$St);
            Object objCallYailPrimitive = runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("{x},{active},{img}"), scrChart1.Lit209, "list from csv row");
            ModuleMethod moduleMethod2 = runtime.make$Mnyail$Mnlist;
            Object objSignalRuntimeError2 = this.$x;
            if (objSignalRuntimeError2 instanceof Package) {
                objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrChart1.Lit125), " is not bound in the current context"), "Unbound Variable");
            }
            ModuleMethod moduleMethod3 = runtime.yail$Mnequal$Qu;
            Object objSignalRuntimeError3 = this.$x;
            if (objSignalRuntimeError3 instanceof Package) {
                objSignalRuntimeError3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrChart1.Lit125), " is not bound in the current context"), "Unbound Variable");
            }
            String str = runtime.callYailPrimitive(moduleMethod3, LList.list2(objSignalRuntimeError3, scrChart1.Lit191), scrChart1.Lit210, "=") != Boolean.FALSE ? " active" : "";
            ModuleMethod moduleMethod4 = runtime.yail$Mnalist$Mnlookup;
            Object objSignalRuntimeError4 = obj;
            if (objSignalRuntimeError4 instanceof Package) {
                objSignalRuntimeError4 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrChart1.Lit195), " is not bound in the current context"), "Unbound Variable");
            }
            this.$name = runtime.callYailPrimitive(moduleMethod, LList.list2(objSignalRuntimeError, applyToArgs.apply4(objLookupGlobalVarInCurrentFormEnvironment, "<div class=\"item{active}\"> <img onclick=\"myFunc('{x}')\" src=\"{img}\" style=\"width:100%;\"> </div>", objCallYailPrimitive, runtime.callYailPrimitive(moduleMethod2, LList.list3(objSignalRuntimeError2, str, runtime.callYailPrimitive(moduleMethod4, LList.list3("image", objSignalRuntimeError4, ""), scrChart1.Lit211, "lookup in pairs")), scrChart1.Lit212, "make a list"))), scrChart1.Lit213, "join");
            AddOp addOp = AddOp.$Pl;
            Object objSignalRuntimeError5 = this.$x;
            if (objSignalRuntimeError5 instanceof Package) {
                objSignalRuntimeError5 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrChart1.Lit125), " is not bound in the current context"), "Unbound Variable");
            }
            this.$x = runtime.callYailPrimitive(addOp, LList.list2(objSignalRuntimeError5, scrChart1.Lit191), scrChart1.Lit214, "+");
        }
    }

    static Object lambda21() throws Throwable {
        runtime.callComponentMethod(Lit4, Lit165, LList.list1("document.getElementsByClassName(\"nb14NavBar valign-wrapper\")[0].remove(\"nb14NavBar valign-wrapper\");"), Lit166);
        runtime.callComponentMethod(Lit4, Lit165, LList.list1("document.getElementsByClassName(\"ch123Header valign-wrapper\")[0].remove(\"ch123Header valign-wrapper\"); document.getElementsByTagName(\"iframe\")[0].contentDocument.getElementsByClassName(\"group-3uonVBsm\")[0].style.display = \"none\";"), Lit167);
        runtime.callComponentMethod(Lit4, Lit165, LList.list1("document.getElementsByClassName(\"absolute-center cur-po\")[0].remove(\"absolute-center cur-po\");  "), Lit168);
        runtime.callComponentMethod(Lit4, Lit165, LList.list1("document.getElementsByClassName(\"cqmenu55RefreshContainer cur-po\")[0].remove(\"cqmenu55RefreshContainer cur-po\");"), Lit169);
        runtime.callComponentMethod(Lit4, Lit165, LList.list1("document.getElementsByClassName(\"valign-wrapper fs12 cbsc12ActionBtn vspace-between\")[0].remove(\"valign-wrapper fs12 cbsc12ActionBtn vspace-between\");"), Lit170);
        runtime.callComponentMethod(Lit4, Lit165, LList.list1("document.getElementsByClassName(\"sch887HeaderMainDiv\")[0].remove(\"sch887HeaderMainDiv\");"), Lit171);
        runtime.callComponentMethod(Lit4, Lit165, LList.list1("document.getElementsByClassName(\"valign-wrapper fw500 fs16 cur-po\")[0].remove(\"valign-wrapper fw500 fs16 cur-po\");"), Lit172);
        runtime.callComponentMethod(Lit4, Lit165, LList.list1("document.getElementsByClassName(\"valign-wrapper bs142Div\")[0].remove(\"valign-wrapper bs142Div\");"), Lit173);
        runtime.callComponentMethod(Lit4, Lit165, LList.list1("document.getElementsByClassName(\"valign-wrapper  bodyRegular12 cbsc12ActionBtn vspace-between\")[0].remove(\"valign-wrapper  bodyRegular12 cbsc12ActionBtn vspace-between\");"), Lit174);
        return runtime.callComponentMethod(Lit4, Lit165, LList.list1("document.getElementById(\"tv-chart-container\").style.height = \"100%\";"), Lit175);
    }

    static Procedure lambda22() {
        return lambda$Fn22;
    }

    static Object lambda23() throws Throwable {
        runtime.callComponentMethod(Lit4, Lit165, LList.list1("document.getElementsByClassName(\"nb14NavBar valign-wrapper\")[0].remove(\"nb14NavBar valign-wrapper\");"), Lit176);
        runtime.callComponentMethod(Lit4, Lit165, LList.list1("document.getElementsByClassName(\"ch123Header valign-wrapper\")[0].remove(\"ch123Header valign-wrapper\"); document.getElementsByTagName(\"iframe\")[0].contentDocument.getElementsByClassName(\"group-3uonVBsm\")[0].style.display = \"none\";"), Lit177);
        runtime.callComponentMethod(Lit4, Lit165, LList.list1("document.getElementsByClassName(\"absolute-center cur-po\")[0].remove(\"absolute-center cur-po\");  "), Lit178);
        runtime.callComponentMethod(Lit4, Lit165, LList.list1("document.getElementsByClassName(\"cqmenu55RefreshContainer cur-po\")[0].remove(\"cqmenu55RefreshContainer cur-po\");"), Lit179);
        runtime.callComponentMethod(Lit4, Lit165, LList.list1("document.getElementsByClassName(\"valign-wrapper fs12 cbsc12ActionBtn vspace-between\")[0].remove(\"valign-wrapper fs12 cbsc12ActionBtn vspace-between\");"), Lit180);
        runtime.callComponentMethod(Lit4, Lit165, LList.list1("document.getElementsByClassName(\"sch887HeaderMainDiv\")[0].remove(\"sch887HeaderMainDiv\");"), Lit181);
        runtime.callComponentMethod(Lit4, Lit165, LList.list1("document.getElementsByClassName(\"valign-wrapper fw500 fs16 cur-po\")[0].remove(\"valign-wrapper fw500 fs16 cur-po\");"), Lit182);
        runtime.callComponentMethod(Lit4, Lit165, LList.list1("document.getElementsByClassName(\"valign-wrapper bs142Div\")[0].remove(\"valign-wrapper bs142Div\");"), Lit183);
        runtime.callComponentMethod(Lit4, Lit165, LList.list1("document.getElementsByClassName(\"valign-wrapper  bodyRegular12 cbsc12ActionBtn vspace-between\")[0].remove(\"valign-wrapper  bodyRegular12 cbsc12ActionBtn vspace-between\");"), Lit184);
        return runtime.callComponentMethod(Lit4, Lit165, LList.list1("document.getElementById(\"tv-chart-container\").style.height = \"100%\";"), Lit185);
    }

    /* compiled from: scrChart1.yail */
    public class frame2 extends ModuleBody {
        Object $KeyList;
        Object $ValueList;
        Object $result;
        final ModuleMethod proc$Fn29 = new ModuleMethod(this, 3, scrChart1.Lit205, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            if (moduleMethod.selector != 3) {
                return super.apply1(moduleMethod, obj);
            }
            lambda30proc(obj);
            return Values.empty;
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

        public void lambda30proc(Object obj) {
            ModuleMethod moduleMethod = runtime.string$Mnreplace$Mnall;
            Object objSignalRuntimeError = this.$result;
            if (objSignalRuntimeError instanceof Package) {
                objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrChart1.Lit224), " is not bound in the current context"), "Unbound Variable");
            }
            Object objSignalRuntimeError2 = obj;
            boolean z = objSignalRuntimeError2 instanceof Package;
            Object objSignalRuntimeError3 = z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrChart1.Lit225), " is not bound in the current context"), "Unbound Variable") : objSignalRuntimeError2;
            ModuleMethod moduleMethod2 = runtime.yail$Mnlist$Mnget$Mnitem;
            Object objSignalRuntimeError4 = this.$ValueList;
            if (objSignalRuntimeError4 instanceof Package) {
                objSignalRuntimeError4 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrChart1.Lit221), " is not bound in the current context"), "Unbound Variable");
            }
            ModuleMethod moduleMethod3 = runtime.yail$Mnlist$Mnindex;
            if (z) {
                objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrChart1.Lit225), " is not bound in the current context"), "Unbound Variable");
            }
            Object objSignalRuntimeError5 = this.$KeyList;
            if (objSignalRuntimeError5 instanceof Package) {
                objSignalRuntimeError5 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrChart1.Lit219), " is not bound in the current context"), "Unbound Variable");
            }
            this.$result = runtime.callYailPrimitive(moduleMethod, LList.list3(objSignalRuntimeError, objSignalRuntimeError3, runtime.callYailPrimitive(moduleMethod2, LList.list2(objSignalRuntimeError4, runtime.callYailPrimitive(moduleMethod3, LList.list2(objSignalRuntimeError2, objSignalRuntimeError5), scrChart1.Lit226, "index in list")), scrChart1.Lit227, "select list item")), scrChart1.Lit228, "replace all");
        }
    }

    /* compiled from: scrChart1.yail */
    public class frame3 extends ModuleBody {
        Object $KeyList;
        Object $ValueList;
        Object $result;
        final ModuleMethod proc$Fn32 = new ModuleMethod(this, 4, scrChart1.Lit205, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            if (moduleMethod.selector != 4) {
                return super.apply1(moduleMethod, obj);
            }
            lambda33proc(obj);
            return Values.empty;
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

        public void lambda33proc(Object obj) {
            ModuleMethod moduleMethod = runtime.string$Mnreplace$Mnall;
            Object objSignalRuntimeError = this.$result;
            if (objSignalRuntimeError instanceof Package) {
                objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrChart1.Lit224), " is not bound in the current context"), "Unbound Variable");
            }
            Object objSignalRuntimeError2 = obj;
            boolean z = objSignalRuntimeError2 instanceof Package;
            Object objSignalRuntimeError3 = z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrChart1.Lit225), " is not bound in the current context"), "Unbound Variable") : objSignalRuntimeError2;
            ModuleMethod moduleMethod2 = runtime.yail$Mnlist$Mnget$Mnitem;
            Object objSignalRuntimeError4 = this.$ValueList;
            if (objSignalRuntimeError4 instanceof Package) {
                objSignalRuntimeError4 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrChart1.Lit221), " is not bound in the current context"), "Unbound Variable");
            }
            ModuleMethod moduleMethod3 = runtime.yail$Mnlist$Mnindex;
            if (z) {
                objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrChart1.Lit225), " is not bound in the current context"), "Unbound Variable");
            }
            Object objSignalRuntimeError5 = this.$KeyList;
            if (objSignalRuntimeError5 instanceof Package) {
                objSignalRuntimeError5 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrChart1.Lit219), " is not bound in the current context"), "Unbound Variable");
            }
            this.$result = runtime.callYailPrimitive(moduleMethod, LList.list3(objSignalRuntimeError, objSignalRuntimeError3, runtime.callYailPrimitive(moduleMethod2, LList.list2(objSignalRuntimeError4, runtime.callYailPrimitive(moduleMethod3, LList.list2(objSignalRuntimeError2, objSignalRuntimeError5), scrChart1.Lit232, "index in list")), scrChart1.Lit233, "select list item")), scrChart1.Lit234, "replace all");
        }
    }

    static Object lambda24(Object obj) throws Throwable {
        frame0 frame0Var = new frame0();
        SimpleSymbol simpleSymbol = Lit78;
        ModuleMethod moduleMethod = runtime.yail$Mnalist$Mnlookup;
        ModuleMethod moduleMethod2 = runtime.yail$Mnlist$Mnget$Mnitem;
        SimpleSymbol simpleSymbol2 = Lit9;
        SimpleSymbol simpleSymbol3 = Lit10;
        if (obj instanceof Package) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit187), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(moduleMethod, LList.list3(FirebaseAnalytics.Param.ITEMS, runtime.callYailPrimitive(moduleMethod2, LList.list2(runtime.callComponentMethod(simpleSymbol2, simpleSymbol3, LList.list1(obj), Lit188), Lit126), Lit189, "select list item"), ""), Lit190, "lookup in pairs"));
        frame0Var.$x = Lit191;
        frame0Var.$name = "";
        ModuleMethod moduleMethod3 = frame0Var.proc$Fn24;
        runtime.yailForEach(frame0Var.proc$Fn24, runtime.lookupGlobalVarInCurrentFormEnvironment(Lit78, runtime.$Stthe$Mnnull$Mnvalue$St));
        return runtime.callComponentMethod(Lit200, Lit201, LList.list1(Scheme.applyToArgs.apply4(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit192, runtime.$Stthe$Mnnull$Mnvalue$St), "<!DOCTYPE html> <html lang=\"en\"> <head>   <title>Bootstrap Example</title>   <meta charset=\"utf-8\">   <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">   <link rel=\"stylesheet\" href=\"https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/css/bootstrap.min.css\">   <script src=\"https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js\"></script>   <script src=\"https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/js/bootstrap.min.js\"></script> </head> <body style=\"background-color:{BGCOLOR};\">  <div class=\"container\" style=\"width:100%;\">   <div id=\"myCarousel\" class=\"carousel slide\" data-ride=\"carousel\" style=\"width:100%;\">     <!-- Indicators -->       <!-- Wrapper for slides -->     <div class=\"carousel-inner\" style=\"width:100%;\">    {DATA}     </div>      <!-- Left and right controls -->     <a class=\"left carousel-control\" href=\"#myCarousel\" data-slide=\"prev\">       <span class=\"glyphicon glyphicon-chevron-left\"></span>       <span class=\"sr-only\">Previous</span>     </a>     <a class=\"right carousel-control\" href=\"#myCarousel\" data-slide=\"next\">       <span class=\"glyphicon glyphicon-chevron-right\"></span>       <span class=\"sr-only\">Next</span>     </a>   </div> </div> <script> function myFunc(x){  window.Makeroid.setWebViewString(x); } </script> </body> </html>", runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("{BGCOLOR},{DATA}"), Lit202, "list from csv row"), runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list2("white", frame0Var.$name instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit16), " is not bound in the current context"), "Unbound Variable") : frame0Var.$name), Lit203, "make a list"))), Lit204);
    }

    static Procedure lambda26() {
        return lambda$Fn26;
    }

    static Object lambda27(Object obj) throws Throwable {
        frame1 frame1Var = new frame1();
        SimpleSymbol simpleSymbol = Lit78;
        ModuleMethod moduleMethod = runtime.yail$Mnalist$Mnlookup;
        ModuleMethod moduleMethod2 = runtime.yail$Mnlist$Mnget$Mnitem;
        SimpleSymbol simpleSymbol2 = Lit9;
        SimpleSymbol simpleSymbol3 = Lit10;
        if (obj instanceof Package) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit187), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(moduleMethod, LList.list3(FirebaseAnalytics.Param.ITEMS, runtime.callYailPrimitive(moduleMethod2, LList.list2(runtime.callComponentMethod(simpleSymbol2, simpleSymbol3, LList.list1(obj), Lit206), Lit126), Lit207, "select list item"), ""), Lit208, "lookup in pairs"));
        frame1Var.$x = Lit191;
        frame1Var.$name = "";
        ModuleMethod moduleMethod3 = frame1Var.proc$Fn27;
        runtime.yailForEach(frame1Var.proc$Fn27, runtime.lookupGlobalVarInCurrentFormEnvironment(Lit78, runtime.$Stthe$Mnnull$Mnvalue$St));
        return runtime.callComponentMethod(Lit200, Lit201, LList.list1(Scheme.applyToArgs.apply4(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit192, runtime.$Stthe$Mnnull$Mnvalue$St), "<!DOCTYPE html> <html lang=\"en\"> <head>   <title>Bootstrap Example</title>   <meta charset=\"utf-8\">   <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">   <link rel=\"stylesheet\" href=\"https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/css/bootstrap.min.css\">   <script src=\"https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js\"></script>   <script src=\"https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/js/bootstrap.min.js\"></script> </head> <body style=\"background-color:{BGCOLOR};\">  <div class=\"container\" style=\"width:100%;\">   <div id=\"myCarousel\" class=\"carousel slide\" data-ride=\"carousel\" style=\"width:100%;\">     <!-- Indicators -->       <!-- Wrapper for slides -->     <div class=\"carousel-inner\" style=\"width:100%;\">    {DATA}     </div>      <!-- Left and right controls -->     <a class=\"left carousel-control\" href=\"#myCarousel\" data-slide=\"prev\">       <span class=\"glyphicon glyphicon-chevron-left\"></span>       <span class=\"sr-only\">Previous</span>     </a>     <a class=\"right carousel-control\" href=\"#myCarousel\" data-slide=\"next\">       <span class=\"glyphicon glyphicon-chevron-right\"></span>       <span class=\"sr-only\">Next</span>     </a>   </div> </div> <script> function myFunc(x){  window.Makeroid.setWebViewString(x); } </script> </body> </html>", runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("{BGCOLOR},{DATA}"), Lit215, "list from csv row"), runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list2("white", frame1Var.$name instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit16), " is not bound in the current context"), "Unbound Variable") : frame1Var.$name), Lit216, "make a list"))), Lit217);
    }

    static Object lambda29(Object obj, Object obj2, Object obj3) throws Throwable {
        frame2 frame2Var = new frame2();
        frame2Var.$KeyList = obj2;
        frame2Var.$ValueList = obj3;
        if (obj instanceof Package) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit218), " is not bound in the current context"), "Unbound Variable");
        }
        frame2Var.$result = obj;
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnlength, LList.list1(frame2Var.$KeyList instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit219), " is not bound in the current context"), "Unbound Variable") : frame2Var.$KeyList), Lit220, "length of list"), runtime.callYailPrimitive(runtime.yail$Mnlist$Mnlength, LList.list1(frame2Var.$ValueList instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit221), " is not bound in the current context"), "Unbound Variable") : frame2Var.$ValueList), Lit222, "length of list")), Lit223, "=") != Boolean.FALSE) {
            ModuleMethod moduleMethod = frame2Var.proc$Fn29;
            runtime.yailForEach(frame2Var.proc$Fn29, frame2Var.$KeyList instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit219), " is not bound in the current context"), "Unbound Variable") : frame2Var.$KeyList);
        } else {
            frame2Var.$result = "Error";
        }
        return frame2Var.$result instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit224), " is not bound in the current context"), "Unbound Variable") : frame2Var.$result;
    }

    static Procedure lambda31() {
        return lambda$Fn31;
    }

    static Object lambda32(Object obj, Object obj2, Object obj3) throws Throwable {
        frame3 frame3Var = new frame3();
        frame3Var.$KeyList = obj2;
        frame3Var.$ValueList = obj3;
        if (obj instanceof Package) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit218), " is not bound in the current context"), "Unbound Variable");
        }
        frame3Var.$result = obj;
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnlength, LList.list1(frame3Var.$KeyList instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit219), " is not bound in the current context"), "Unbound Variable") : frame3Var.$KeyList), Lit229, "length of list"), runtime.callYailPrimitive(runtime.yail$Mnlist$Mnlength, LList.list1(frame3Var.$ValueList instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit221), " is not bound in the current context"), "Unbound Variable") : frame3Var.$ValueList), Lit230, "length of list")), Lit231, "=") != Boolean.FALSE) {
            ModuleMethod moduleMethod = frame3Var.proc$Fn32;
            runtime.yailForEach(frame3Var.proc$Fn32, frame3Var.$KeyList instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit219), " is not bound in the current context"), "Unbound Variable") : frame3Var.$KeyList);
        } else {
            frame3Var.$result = "Error";
        }
        return frame3Var.$result instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit224), " is not bound in the current context"), "Unbound Variable") : frame3Var.$result;
    }

    static Object lambda34(Object obj, Object obj2, Object obj3, Object obj4) {
        Object objSignalRuntimeError = obj4;
        Object objSignalRuntimeError2 = obj;
        boolean z = objSignalRuntimeError2 instanceof Package;
        if (runtime.callYailPrimitive(runtime.yail$Mnnot, LList.list1(runtime.callYailPrimitive(runtime.string$Mnempty$Qu, LList.list1(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit235), " is not bound in the current context"), "Unbound Variable") : objSignalRuntimeError2), Lit236, "is text empty?")), Lit237, "not") != Boolean.FALSE) {
            Object objSignalRuntimeError3 = objSignalRuntimeError instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit238), " is not bound in the current context"), "Unbound Variable") : objSignalRuntimeError;
            SimpleSymbol simpleSymbol = Lit239;
            SimpleSymbol simpleSymbol2 = Lit240;
            if (z) {
                objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit235), " is not bound in the current context"), "Unbound Variable");
            }
            runtime.setAndCoercePropertyAndCheck$Ex(objSignalRuntimeError3, simpleSymbol, simpleSymbol2, objSignalRuntimeError2, Lit241);
        }
        boolean z2 = objSignalRuntimeError instanceof Package;
        Object objSignalRuntimeError4 = z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit238), " is not bound in the current context"), "Unbound Variable") : objSignalRuntimeError;
        SimpleSymbol simpleSymbol3 = Lit239;
        SimpleSymbol simpleSymbol4 = Lit158;
        Object objSignalRuntimeError5 = obj2;
        if (objSignalRuntimeError5 instanceof Package) {
            objSignalRuntimeError5 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit242), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.setAndCoercePropertyAndCheck$Ex(objSignalRuntimeError4, simpleSymbol3, simpleSymbol4, objSignalRuntimeError5, Lit36);
        if (z2) {
            objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit238), " is not bound in the current context"), "Unbound Variable");
        }
        SimpleSymbol simpleSymbol5 = Lit239;
        SimpleSymbol simpleSymbol6 = Lit243;
        Object objSignalRuntimeError6 = obj3;
        if (objSignalRuntimeError6 instanceof Package) {
            objSignalRuntimeError6 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit244), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callComponentTypeMethod(objSignalRuntimeError, simpleSymbol5, simpleSymbol6, LList.list1(objSignalRuntimeError6), Lit245);
    }

    static Procedure lambda35() {
        return lambda$Fn35;
    }

    static Object lambda36(Object obj, Object obj2, Object obj3, Object obj4) {
        Object objSignalRuntimeError = obj4;
        Object objSignalRuntimeError2 = obj;
        boolean z = objSignalRuntimeError2 instanceof Package;
        if (runtime.callYailPrimitive(runtime.yail$Mnnot, LList.list1(runtime.callYailPrimitive(runtime.string$Mnempty$Qu, LList.list1(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit235), " is not bound in the current context"), "Unbound Variable") : objSignalRuntimeError2), Lit246, "is text empty?")), Lit247, "not") != Boolean.FALSE) {
            Object objSignalRuntimeError3 = objSignalRuntimeError instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit238), " is not bound in the current context"), "Unbound Variable") : objSignalRuntimeError;
            SimpleSymbol simpleSymbol = Lit239;
            SimpleSymbol simpleSymbol2 = Lit240;
            if (z) {
                objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit235), " is not bound in the current context"), "Unbound Variable");
            }
            runtime.setAndCoercePropertyAndCheck$Ex(objSignalRuntimeError3, simpleSymbol, simpleSymbol2, objSignalRuntimeError2, Lit241);
        }
        boolean z2 = objSignalRuntimeError instanceof Package;
        Object objSignalRuntimeError4 = z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit238), " is not bound in the current context"), "Unbound Variable") : objSignalRuntimeError;
        SimpleSymbol simpleSymbol3 = Lit239;
        SimpleSymbol simpleSymbol4 = Lit158;
        Object objSignalRuntimeError5 = obj2;
        if (objSignalRuntimeError5 instanceof Package) {
            objSignalRuntimeError5 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit242), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.setAndCoercePropertyAndCheck$Ex(objSignalRuntimeError4, simpleSymbol3, simpleSymbol4, objSignalRuntimeError5, Lit36);
        if (z2) {
            objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit238), " is not bound in the current context"), "Unbound Variable");
        }
        SimpleSymbol simpleSymbol5 = Lit239;
        SimpleSymbol simpleSymbol6 = Lit243;
        Object objSignalRuntimeError6 = obj3;
        if (objSignalRuntimeError6 instanceof Package) {
            objSignalRuntimeError6 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit244), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callComponentTypeMethod(objSignalRuntimeError, simpleSymbol5, simpleSymbol6, LList.list1(objSignalRuntimeError6), Lit248);
    }

    static Object lambda37() {
        runtime.setAndCoerceProperty$Ex(Lit0, Lit249, Lit250, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit251, Boolean.TRUE, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit252, Lit253, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit254, "vt17_4", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit255, "VirtualTrading_icon.png", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit256, Lit257, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit258, Lit259, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit260, Boolean.FALSE, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit261, Boolean.TRUE, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit262, Boolean.FALSE, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit263, Boolean.FALSE, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit264, Boolean.FALSE, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit265, "Responsive", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit266, "vt_splash.png", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit267, Boolean.FALSE, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit268, "31", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit269, "scrChart1", Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit0, Lit270, Boolean.FALSE, Lit6);
    }

    public Object scrChart1$Initialize() throws Throwable {
        runtime.setThisForm();
        runtime.callComponentMethod(Lit0, Lit271, LList.Empty, LList.Empty);
        Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit3, runtime.$Stthe$Mnnull$Mnvalue$St));
        return Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit140, runtime.$Stthe$Mnnull$Mnvalue$St));
    }

    public Object scrChart1$ErrorOccurred(Object obj, Object obj2, Object obj3, Object obj4) {
        runtime.sanitizeComponentData(obj);
        runtime.sanitizeComponentData(obj2);
        Object objSanitizeComponentData = runtime.sanitizeComponentData(obj3);
        runtime.sanitizeComponentData(obj4);
        runtime.setThisForm();
        ModuleMethod moduleMethod = runtime.yail$Mnlist$Mnmember$Qu;
        if (objSanitizeComponentData instanceof Package) {
            objSanitizeComponentData = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit274), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callYailPrimitive(moduleMethod, LList.list2(objSanitizeComponentData, runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("1101,1102,1103,1104,1105"), Lit275, "list from csv row")), Lit276, "is in list?") != Boolean.FALSE ? runtime.callComponentMethod(Lit277, Lit278, LList.list1("Network Error"), Lit279) : Values.empty;
    }

    public Object scrChart1$BackPressed() {
        runtime.setThisForm();
        return runtime.callYailPrimitive(runtime.close$Mnscreen, LList.Empty, LList.Empty, "close screen");
    }

    static Object lambda38() {
        runtime.setAndCoerceProperty$Ex(Lit145, Lit252, Lit253, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit145, Lit285, Boolean.TRUE, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit145, Lit286, Lit287, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit145, Lit288, Lit289, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit145, Lit290, Lit289, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit145, Lit291, Lit287, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit145, Lit292, Lit293, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit145, Lit294, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit145, Lit295, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit145, Lit296, Lit289, Lit144);
        return runtime.setAndCoerceProperty$Ex(Lit145, Lit297, Lit298, Lit144);
    }

    static Object lambda39() {
        runtime.setAndCoerceProperty$Ex(Lit145, Lit252, Lit253, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit145, Lit285, Boolean.TRUE, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit145, Lit286, Lit287, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit145, Lit288, Lit289, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit145, Lit290, Lit289, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit145, Lit291, Lit287, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit145, Lit292, Lit293, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit145, Lit294, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit145, Lit295, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit145, Lit296, Lit289, Lit144);
        return runtime.setAndCoerceProperty$Ex(Lit145, Lit297, Lit298, Lit144);
    }

    static Object lambda40() {
        runtime.setAndCoerceProperty$Ex(Lit301, Lit302, Lit126, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit301, Lit141, Lit303, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit301, Lit294, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit301, Lit295, "0,0,0,0", Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit301, Lit297, Lit304, Lit144);
    }

    static Object lambda41() {
        runtime.setAndCoerceProperty$Ex(Lit301, Lit302, Lit126, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit301, Lit141, Lit303, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit301, Lit294, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit301, Lit295, "0,0,0,0", Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit301, Lit297, Lit304, Lit144);
    }

    static Object lambda42() {
        runtime.setAndCoerceProperty$Ex(Lit307, Lit308, Lit309, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit307, Lit310, Lit311, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit307, Lit294, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit307, Lit295, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit307, Lit32, "arrow_back", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit307, Lit312, Lit191, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit307, Lit149, Lit313, Lit144);
        return runtime.setAndCoerceProperty$Ex(Lit307, Lit297, Lit314, Lit144);
    }

    static Object lambda43() {
        runtime.setAndCoerceProperty$Ex(Lit307, Lit308, Lit309, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit307, Lit310, Lit311, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit307, Lit294, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit307, Lit295, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit307, Lit32, "arrow_back", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit307, Lit312, Lit191, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit307, Lit149, Lit313, Lit144);
        return runtime.setAndCoerceProperty$Ex(Lit307, Lit297, Lit314, Lit144);
    }

    public Object Label11$Click() {
        runtime.setThisForm();
        return runtime.callYailPrimitive(runtime.close$Mnscreen, LList.Empty, LList.Empty, "close screen");
    }

    static Object lambda44() {
        runtime.setAndCoerceProperty$Ex(Lit31, Lit319, Boolean.TRUE, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit31, Lit320, Boolean.TRUE, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit31, Lit294, "10,10,10,10", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit31, Lit295, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit31, Lit32, "<big>{ID}</big><font color=green> {LTP}</font><small><font color-gray> {change}</font></small>", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit31, Lit149, Lit321, Lit144);
        return runtime.setAndCoerceProperty$Ex(Lit31, Lit297, Lit304, Lit144);
    }

    static Object lambda45() {
        runtime.setAndCoerceProperty$Ex(Lit31, Lit319, Boolean.TRUE, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit31, Lit320, Boolean.TRUE, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit31, Lit294, "10,10,10,10", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit31, Lit295, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit31, Lit32, "<big>{ID}</big><font color=green> {LTP}</font><small><font color-gray> {change}</font></small>", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit31, Lit149, Lit321, Lit144);
        return runtime.setAndCoerceProperty$Ex(Lit31, Lit297, Lit304, Lit144);
    }

    static Object lambda46() {
        runtime.setAndCoerceProperty$Ex(Lit147, Lit141, Lit324, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit147, Lit308, Lit309, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit147, Lit310, Lit311, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit147, Lit294, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit147, Lit295, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit147, Lit32, "refresh", Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit147, Lit297, Lit325, Lit144);
    }

    static Object lambda47() {
        runtime.setAndCoerceProperty$Ex(Lit147, Lit141, Lit324, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit147, Lit308, Lit309, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit147, Lit310, Lit311, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit147, Lit294, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit147, Lit295, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit147, Lit32, "refresh", Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit147, Lit297, Lit325, Lit144);
    }

    public Object Button1$Click() {
        runtime.setThisForm();
        return Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit3, runtime.$Stthe$Mnnull$Mnvalue$St));
    }

    static Object lambda48() {
        runtime.setAndCoerceProperty$Ex(Lit329, Lit294, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit329, Lit295, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit329, Lit330, Boolean.TRUE, Lit6);
        return runtime.setAndCoerceProperty$Ex(Lit329, Lit297, Lit304, Lit144);
    }

    static Object lambda49() {
        runtime.setAndCoerceProperty$Ex(Lit329, Lit294, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit329, Lit295, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit329, Lit330, Boolean.TRUE, Lit6);
        return runtime.setAndCoerceProperty$Ex(Lit329, Lit297, Lit304, Lit144);
    }

    static Object lambda50() {
        runtime.setAndCoerceProperty$Ex(Lit333, Lit334, Lit304, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit333, Lit294, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit333, Lit295, "0,0,0,0", Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit333, Lit297, Lit304, Lit144);
    }

    static Object lambda51() {
        runtime.setAndCoerceProperty$Ex(Lit333, Lit334, Lit304, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit333, Lit294, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit333, Lit295, "0,0,0,0", Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit333, Lit297, Lit304, Lit144);
    }

    static Object lambda52() {
        runtime.setAndCoerceProperty$Ex(Lit4, Lit294, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit4, Lit295, "0,0,0,0", Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit4, Lit5, Boolean.FALSE, Lit6);
    }

    static Object lambda53() {
        runtime.setAndCoerceProperty$Ex(Lit4, Lit294, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit4, Lit295, "0,0,0,0", Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit4, Lit5, Boolean.FALSE, Lit6);
    }

    public Object Web_View1$PageLoaded(Object obj) {
        runtime.sanitizeComponentData(obj);
        runtime.setThisForm();
        return runtime.setAndCoerceProperty$Ex(Lit338, Lit339, Boolean.TRUE, Lit6);
    }

    static Object lambda54() {
        runtime.setAndCoerceProperty$Ex(Lit48, Lit294, "0,0,0,0", Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit48, Lit295, "0,0,0,0", Lit36);
    }

    static Object lambda55() {
        runtime.setAndCoerceProperty$Ex(Lit48, Lit294, "0,0,0,0", Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit48, Lit295, "0,0,0,0", Lit36);
    }

    static Object lambda56() {
        runtime.setAndCoerceProperty$Ex(Lit49, Lit334, Lit345, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit49, Lit294, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit49, Lit295, "0,0,0,0", Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit49, Lit297, Lit304, Lit144);
    }

    static Object lambda57() {
        runtime.setAndCoerceProperty$Ex(Lit49, Lit334, Lit345, Lit144);
        runtime.setAndCoerceProperty$Ex(Lit49, Lit294, "0,0,0,0", Lit36);
        runtime.setAndCoerceProperty$Ex(Lit49, Lit295, "0,0,0,0", Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit49, Lit297, Lit304, Lit144);
    }

    static Object lambda58() {
        runtime.setAndCoerceProperty$Ex(Lit200, Lit294, "0,0,0,0", Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit200, Lit295, "0,0,0,0", Lit36);
    }

    static Object lambda59() {
        runtime.setAndCoerceProperty$Ex(Lit200, Lit294, "0,0,0,0", Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit200, Lit295, "0,0,0,0", Lit36);
    }

    public Object wvBanner$WebViewStringChange(Object obj) {
        Object objSanitizeComponentData = runtime.sanitizeComponentData(obj);
        runtime.setThisForm();
        boolean z = objSanitizeComponentData instanceof Package;
        Object objCallYailPrimitive = runtime.callYailPrimitive(runtime.yail$Mnalist$Mnlookup, LList.list3("type", runtime.callYailPrimitive(runtime.yail$Mnlist$Mnget$Mnitem, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit78, runtime.$Stthe$Mnnull$Mnvalue$St), z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit349), " is not bound in the current context"), "Unbound Variable") : objSanitizeComponentData), Lit350, "select list item"), ""), Lit351, "lookup in pairs");
        ModuleMethod moduleMethod = runtime.yail$Mnalist$Mnlookup;
        ModuleMethod moduleMethod2 = runtime.yail$Mnlist$Mnget$Mnitem;
        Object objLookupGlobalVarInCurrentFormEnvironment = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit78, runtime.$Stthe$Mnnull$Mnvalue$St);
        if (z) {
            objSanitizeComponentData = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit349), " is not bound in the current context"), "Unbound Variable");
        }
        Object objCallYailPrimitive2 = runtime.callYailPrimitive(moduleMethod, LList.list3(FirebaseAnalytics.Param.CONTENT, runtime.callYailPrimitive(moduleMethod2, LList.list2(objLookupGlobalVarInCurrentFormEnvironment, objSanitizeComponentData), Lit352, "select list item"), ""), Lit353, "lookup in pairs");
        boolean z2 = objCallYailPrimitive instanceof Package;
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit354), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive, "link"), Lit355, "=") == Boolean.FALSE) {
            if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit354), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive, OSInAppMessageContentKt.HTML), Lit356, "=") == Boolean.FALSE) {
                ModuleMethod moduleMethod3 = runtime.yail$Mnequal$Qu;
                if (z2) {
                    objCallYailPrimitive = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit354), " is not bound in the current context"), "Unbound Variable");
                }
                if (runtime.callYailPrimitive(moduleMethod3, LList.list2(objCallYailPrimitive, "activity"), Lit357, "=") == Boolean.FALSE) {
                    return Values.empty;
                }
                runtime.setAndCoerceProperty$Ex(Lit358, Lit359, "android.intent.action.VIEW", Lit36);
                SimpleSymbol simpleSymbol = Lit358;
                SimpleSymbol simpleSymbol2 = Lit360;
                if (objCallYailPrimitive2 instanceof Package) {
                    objCallYailPrimitive2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit361), " is not bound in the current context"), "Unbound Variable");
                }
                runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, objCallYailPrimitive2, Lit36);
                return runtime.callComponentMethod(Lit358, Lit362, LList.Empty, LList.Empty);
            }
        }
        return Boolean.FALSE;
    }

    static Object lambda60() {
        runtime.setAndCoerceProperty$Ex(Lit338, Lit339, Boolean.FALSE, Lit6);
        return runtime.setAndCoerceProperty$Ex(Lit338, Lit366, Lit367, Lit144);
    }

    static Object lambda61() {
        runtime.setAndCoerceProperty$Ex(Lit338, Lit339, Boolean.FALSE, Lit6);
        return runtime.setAndCoerceProperty$Ex(Lit338, Lit366, Lit367, Lit144);
    }

    public Object Clock1$Timer() throws Throwable {
        runtime.setThisForm();
        Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit164, runtime.$Stthe$Mnnull$Mnvalue$St));
        runtime.setAndCoerceProperty$Ex(Lit4, Lit5, Boolean.TRUE, Lit6);
        runtime.setAndCoerceProperty$Ex(Lit329, Lit5, Boolean.FALSE, Lit6);
        return Scheme.applyToArgs.applyN(new Object[]{runtime.lookupGlobalVarInCurrentFormEnvironment(Lit38, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list1(runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list2("content-type", "application/json"), Lit369, "make a list")), Lit370, "make a list"), runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("^DS./\u007fz}(!1.z.55/#2'\"1,#p; +k<=#y3*Q,\u0017\u001a\u0014\u0007\u0004\u001a;\u001f\u0019R7\u0013\f\u0003\u0007\u001c\u0019\u00006\u0011\r\f\u000e\b\u0014\u0003\u000f B", "tqgabxii"), Lit371, "deobfuscate text"), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnalist$Mnto$Mndict, LList.list1(runtime.callComponentMethod(Lit9, Lit10, LList.list1(runtime.callYailPrimitive(runtime.string$Mnreplace$Mnall, LList.list3(runtime.callYailPrimitive(runtime.string$Mnreplace$Mnall, LList.list3("{\"UserId\":\"\",\"SessionId\":\"[key]\",\"MultipleTokens\":\"[tokens]\"}", "[key]", ""), Lit372, "replace all"), "[tokens]", runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnlookup, LList.list3("token", runtime.lookupGlobalVarInCurrentFormEnvironment(Lit7, runtime.$Stthe$Mnnull$Mnvalue$St), ""), Lit373, "dictionary lookup")), Lit374, "replace all")), Lit375)), Lit376, "convert an alist to a dictionary"), runtime.lookupInCurrentFormEnvironment(Lit9)});
    }

    public Object Web1$GotText(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        ModuleMethod moduleMethod;
        Pair pairList3;
        PairWithPosition pairWithPosition;
        char c;
        char c2;
        char c3;
        Object objSignalRuntimeError;
        Object objSignalRuntimeError2;
        int i;
        char c4;
        char c5;
        char c6;
        Object objSignalRuntimeError3;
        Object objSignalRuntimeError4;
        Object objCallYailPrimitive;
        Object objSanitizeComponentData = runtime.sanitizeComponentData(obj);
        Object objSanitizeComponentData2 = runtime.sanitizeComponentData(obj2);
        runtime.sanitizeComponentData(obj3);
        Object objSanitizeComponentData3 = runtime.sanitizeComponentData(obj4);
        runtime.setThisForm();
        ModuleMethod moduleMethod2 = runtime.yail$Mnequal$Qu;
        IntNum intNum = Lit381;
        if (objSanitizeComponentData2 instanceof Package) {
            objSanitizeComponentData2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit382), " is not bound in the current context"), "Unbound Variable");
        }
        if (runtime.callYailPrimitive(moduleMethod2, LList.list2(intNum, objSanitizeComponentData2), Lit383, "=") == Boolean.FALSE) {
            return Values.empty;
        }
        ModuleMethod moduleMethod3 = runtime.string$Mncontains;
        if (objSanitizeComponentData instanceof Package) {
            objSanitizeComponentData = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit242), " is not bound in the current context"), "Unbound Variable");
        }
        if (runtime.callYailPrimitive(moduleMethod3, LList.list2(objSanitizeComponentData, "1GYFtV08Jhu8QIqrHE2d9bWkEVEkv2ECBKE5larWlYLs"), Lit384, "string contains") != Boolean.FALSE) {
            ApplyToArgs applyToArgs = Scheme.applyToArgs;
            Object objLookupGlobalVarInCurrentFormEnvironment = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit186, runtime.$Stthe$Mnnull$Mnvalue$St);
            if (objSanitizeComponentData3 instanceof Package) {
                objSanitizeComponentData3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit385), " is not bound in the current context"), "Unbound Variable");
            }
            return applyToArgs.apply2(objLookupGlobalVarInCurrentFormEnvironment, objSanitizeComponentData3);
        }
        ModuleMethod moduleMethod4 = runtime.yail$Mnlist$Mnget$Mnitem;
        ModuleMethod moduleMethod5 = runtime.yail$Mndictionary$Mnrecursive$Mnlookup;
        Object objCallYailPrimitive2 = runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("Response,lMT"), Lit386, "list from csv row");
        SimpleSymbol simpleSymbol = Lit9;
        SimpleSymbol simpleSymbol2 = Lit10;
        if (objSanitizeComponentData3 instanceof Package) {
            objSanitizeComponentData3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit385), " is not bound in the current context"), "Unbound Variable");
        }
        Object objCallYailPrimitive3 = runtime.callYailPrimitive(moduleMethod4, LList.list2(runtime.callYailPrimitive(moduleMethod5, LList.list3(objCallYailPrimitive2, runtime.callComponentMethod(simpleSymbol, simpleSymbol2, LList.list1(objSanitizeComponentData3), Lit387), runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list")), Lit388, "dictionary recursive lookup"), Lit191), Lit389, "select list item");
        Object objLookupGlobalVarInCurrentFormEnvironment2 = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit7, runtime.$Stthe$Mnnull$Mnvalue$St);
        boolean z = objCallYailPrimitive3 instanceof Package;
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.callYailPrimitive(runtime.yail$Mnalist$Mnlookup, LList.list3("LTP", z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit125), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive3, ""), Lit390, "lookup in pairs"), Lit287), Lit391, "=") != Boolean.FALSE) {
            moduleMethod = runtime.yail$Mnalist$Mnlookup;
            pairList3 = LList.list3("PC", z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit125), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive3, "");
            pairWithPosition = Lit392;
        } else {
            moduleMethod = runtime.yail$Mnalist$Mnlookup;
            pairList3 = LList.list3("LTP", z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit125), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive3, "");
            pairWithPosition = Lit393;
        }
        Object objCallYailPrimitive4 = runtime.callYailPrimitive(moduleMethod, pairList3, pairWithPosition, "lookup in pairs");
        ModuleMethod moduleMethod6 = runtime.yail$Mnalist$Mnlookup;
        if (z) {
            objCallYailPrimitive3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit125), " is not bound in the current context"), "Unbound Variable");
        }
        Object objCallYailPrimitive5 = runtime.callYailPrimitive(moduleMethod6, LList.list3("PC", objCallYailPrimitive3, ""), Lit394, "lookup in pairs");
        SimpleSymbol simpleSymbol3 = Lit31;
        SimpleSymbol simpleSymbol4 = Lit32;
        ModuleMethod moduleMethod7 = runtime.string$Mnreplace$Mnall;
        ModuleMethod moduleMethod8 = runtime.string$Mnreplace$Mnall;
        ModuleMethod moduleMethod9 = runtime.string$Mnreplace$Mnall;
        Object objLookupGlobalVarInCurrentFormEnvironment3 = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit33, runtime.$Stthe$Mnnull$Mnvalue$St);
        ModuleMethod moduleMethod10 = runtime.yail$Mndictionary$Mnlookup;
        if (objLookupGlobalVarInCurrentFormEnvironment2 instanceof Package) {
            objLookupGlobalVarInCurrentFormEnvironment2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit16), " is not bound in the current context"), "Unbound Variable");
        }
        Object objCallYailPrimitive6 = runtime.callYailPrimitive(moduleMethod9, LList.list3(objLookupGlobalVarInCurrentFormEnvironment3, "{ID}", runtime.callYailPrimitive(moduleMethod10, LList.list3(OSOutcomeConstants.OUTCOME_ID, objLookupGlobalVarInCurrentFormEnvironment2, ""), Lit395, "dictionary lookup")), Lit396, "replace all");
        ApplyToArgs applyToArgs2 = Scheme.applyToArgs;
        Object objLookupGlobalVarInCurrentFormEnvironment4 = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit124, runtime.$Stthe$Mnnull$Mnvalue$St);
        ModuleMethod moduleMethod11 = runtime.yail$Mndivide;
        boolean z2 = objCallYailPrimitive4 instanceof Package;
        if (z2) {
            objCallYailPrimitive4 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit397), " is not bound in the current context"), "Unbound Variable");
        }
        Object objCallYailPrimitive7 = runtime.callYailPrimitive(moduleMethod8, LList.list3(objCallYailPrimitive6, "{price}", applyToArgs2.apply2(objLookupGlobalVarInCurrentFormEnvironment4, runtime.callYailPrimitive(moduleMethod11, LList.list2(objCallYailPrimitive4, Lit345), Lit398, "yail-divide"))), Lit399, "replace all");
        ModuleMethod moduleMethod12 = strings.string$Mnappend;
        NumberCompare numberCompare = Scheme.numGEq;
        ApplyToArgs applyToArgs3 = Scheme.applyToArgs;
        Object objLookupGlobalVarInCurrentFormEnvironment5 = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit124, runtime.$Stthe$Mnnull$Mnvalue$St);
        ModuleMethod moduleMethod13 = runtime.yail$Mndivide;
        AddOp addOp = AddOp.$Mn;
        Object objSignalRuntimeError5 = z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit397), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive4;
        boolean z3 = objCallYailPrimitive5 instanceof Package;
        if (z3) {
            objCallYailPrimitive5 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit400), " is not bound in the current context"), "Unbound Variable");
        }
        Pair pairList1 = LList.list1(runtime.callYailPrimitive(numberCompare, LList.list2(applyToArgs3.apply2(objLookupGlobalVarInCurrentFormEnvironment5, runtime.callYailPrimitive(moduleMethod13, LList.list2(runtime.callYailPrimitive(addOp, LList.list2(objSignalRuntimeError5, objCallYailPrimitive5), Lit401, "-"), Lit345), Lit402, "yail-divide")), Lit287), Lit403, ">=") != Boolean.FALSE ? "+ " : "");
        ApplyToArgs applyToArgs4 = Scheme.applyToArgs;
        Object objLookupGlobalVarInCurrentFormEnvironment6 = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit124, runtime.$Stthe$Mnnull$Mnvalue$St);
        ModuleMethod moduleMethod14 = runtime.yail$Mndivide;
        AddOp addOp2 = AddOp.$Mn;
        if (z2) {
            c = 0;
            c2 = 1;
            c3 = 2;
            objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit397), " is not bound in the current context"), "Unbound Variable");
        } else {
            c = 0;
            c2 = 1;
            c3 = 2;
            objSignalRuntimeError = objCallYailPrimitive4;
        }
        if (z3) {
            Object[] objArr = new Object[3];
            objArr[c] = "The variable ";
            objArr[c2] = runtime.getDisplayRepresentation(Lit400);
            objArr[c3] = " is not bound in the current context";
            objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend(objArr), "Unbound Variable");
        } else {
            objSignalRuntimeError2 = objCallYailPrimitive5;
        }
        Object objApply2 = applyToArgs4.apply2(objLookupGlobalVarInCurrentFormEnvironment6, runtime.callYailPrimitive(moduleMethod14, LList.list2(runtime.callYailPrimitive(addOp2, LList.list2(objSignalRuntimeError, objSignalRuntimeError2), Lit404, "-"), Lit345), Lit405, "yail-divide"));
        ApplyToArgs applyToArgs5 = Scheme.applyToArgs;
        Object objLookupGlobalVarInCurrentFormEnvironment7 = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit124, runtime.$Stthe$Mnnull$Mnvalue$St);
        MultiplyOp multiplyOp = MultiplyOp.$St;
        ModuleMethod moduleMethod15 = runtime.yail$Mndivide;
        ModuleMethod moduleMethod16 = runtime.yail$Mndivide;
        AddOp addOp3 = AddOp.$Mn;
        if (z2) {
            i = 3;
            c4 = 0;
            c5 = 1;
            c6 = 2;
            objSignalRuntimeError3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit397), " is not bound in the current context"), "Unbound Variable");
        } else {
            i = 3;
            c4 = 0;
            c5 = 1;
            c6 = 2;
            objSignalRuntimeError3 = objCallYailPrimitive4;
        }
        if (z3) {
            Object[] objArr2 = new Object[i];
            objArr2[c4] = "The variable ";
            objArr2[c5] = runtime.getDisplayRepresentation(Lit400);
            objArr2[c6] = " is not bound in the current context";
            objSignalRuntimeError4 = runtime.signalRuntimeError(strings.stringAppend(objArr2), "Unbound Variable");
        } else {
            objSignalRuntimeError4 = objCallYailPrimitive5;
        }
        Object objCallYailPrimitive8 = runtime.callYailPrimitive(moduleMethod16, LList.list2(runtime.callYailPrimitive(addOp3, LList.list2(objSignalRuntimeError3, objSignalRuntimeError4), Lit406, "-"), Lit345), Lit407, "yail-divide");
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(z3 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit400), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive5, Lit287), Lit408, "=") != Boolean.FALSE) {
            objCallYailPrimitive = Lit191;
        } else {
            objCallYailPrimitive = runtime.callYailPrimitive(runtime.yail$Mndivide, LList.list2(z3 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit400), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive5, Lit345), Lit409, "yail-divide");
        }
        LList.chain4(pairList1, objApply2, "  (", applyToArgs5.apply2(objLookupGlobalVarInCurrentFormEnvironment7, runtime.callYailPrimitive(multiplyOp, LList.list2(runtime.callYailPrimitive(moduleMethod15, LList.list2(objCallYailPrimitive8, objCallYailPrimitive), Lit410, "yail-divide"), Lit345), Lit411, "*")), "%)");
        return runtime.setAndCoerceProperty$Ex(simpleSymbol3, simpleSymbol4, runtime.callYailPrimitive(moduleMethod7, LList.list3(objCallYailPrimitive7, "{change}", runtime.callYailPrimitive(moduleMethod12, pairList1, Lit412, "join")), Lit413, "replace all"), Lit36);
    }

    static Object lambda62() {
        return runtime.setAndCoerceProperty$Ex(Lit24, Lit421, "TinyDBLogin", Lit36);
    }

    static Object lambda63() {
        return runtime.setAndCoerceProperty$Ex(Lit24, Lit421, "TinyDBLogin", Lit36);
    }

    public Object HTML_Parser1$ErrorOccurred(Object obj) {
        Object objSanitizeComponentData = runtime.sanitizeComponentData(obj);
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit277;
        SimpleSymbol simpleSymbol2 = Lit278;
        if (objSanitizeComponentData instanceof Package) {
            objSanitizeComponentData = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit426), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callComponentMethod(simpleSymbol, simpleSymbol2, LList.list1(objSanitizeComponentData), Lit427);
    }

    public String getSimpleName(Object obj) {
        return obj.getClass().getSimpleName();
    }

    @Override // com.google.appinventor.components.runtime.Form, com.google.appinventor.components.runtime.AppInventorCompatActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws PackageManager.NameNotFoundException {
        AppInventorCompatActivity.setClassicModeFromYail(true);
        super.onCreate(bundle);
    }

    public void addToFormEnvironment(Symbol symbol, Object obj) {
        androidLogForm(Format.formatToString(0, "Adding ~A to env ~A with value ~A", symbol, this.form$Mnenvironment, obj));
        this.form$Mnenvironment.put(symbol, obj);
    }

    public Object lookupInFormEnvironment(Symbol symbol, Object obj) {
        int i = ((this.form$Mnenvironment == null ? 1 : 0) + 1) & 1;
        if (i != 0) {
            if (!this.form$Mnenvironment.isBound(symbol)) {
                return obj;
            }
        } else if (i == 0) {
            return obj;
        }
        return this.form$Mnenvironment.get(symbol);
    }

    public boolean isBoundInFormEnvironment(Symbol symbol) {
        return this.form$Mnenvironment.isBound(symbol);
    }

    public void addToGlobalVarEnvironment(Symbol symbol, Object obj) {
        androidLogForm(Format.formatToString(0, "Adding ~A to env ~A with value ~A", symbol, this.global$Mnvar$Mnenvironment, obj));
        this.global$Mnvar$Mnenvironment.put(symbol, obj);
    }

    public void addToEvents(Object obj, Object obj2) {
        this.events$Mnto$Mnregister = lists.cons(lists.cons(obj, obj2), this.events$Mnto$Mnregister);
    }

    public void addToComponents(Object obj, Object obj2, Object obj3, Object obj4) {
        this.components$Mnto$Mncreate = lists.cons(LList.list4(obj, obj2, obj3, obj4), this.components$Mnto$Mncreate);
    }

    public void addToGlobalVars(Object obj, Object obj2) {
        this.global$Mnvars$Mnto$Mncreate = lists.cons(LList.list2(obj, obj2), this.global$Mnvars$Mnto$Mncreate);
    }

    public void addToFormDoAfterCreation(Object obj) {
        this.form$Mndo$Mnafter$Mncreation = lists.cons(obj, this.form$Mndo$Mnafter$Mncreation);
    }

    public void sendError(Object obj) {
        RetValManager.sendError(obj == null ? null : obj.toString());
    }

    public void processException(Object obj) throws Throwable {
        Object objApply1 = Scheme.applyToArgs.apply1(GetNamedPart.getNamedPart.apply2(obj, Lit1));
        RuntimeErrorAlert.alert(this, objApply1 == null ? null : objApply1.toString(), obj instanceof YailRuntimeError ? ((YailRuntimeError) obj).getErrorType() : "Runtime Error", "End Application");
    }

    @Override // com.google.appinventor.components.runtime.Form, com.google.appinventor.components.runtime.HandlesEventDispatching
    public boolean dispatchEvent(Component component, String str, String str2, Object[] objArr) throws Throwable {
        Symbol symbolString$To$Symbol = misc.string$To$Symbol(str);
        if (isBoundInFormEnvironment(symbolString$To$Symbol)) {
            if (lookupInFormEnvironment(symbolString$To$Symbol) != component) {
                return false;
            }
            try {
                Scheme.apply.apply2(lookupHandler(str, str2), LList.makeList(objArr, 0));
                return true;
            } catch (PermissionException e) {
                e.printStackTrace();
                boolean z = this == component;
                if (!z ? z : IsEqual.apply(str2, "PermissionNeeded")) {
                    processException(e);
                    return false;
                }
                PermissionDenied(component, str2, e.getPermissionNeeded());
                return false;
            } catch (StopBlocksExecution unused) {
                return false;
            } catch (Throwable th) {
                androidLogForm(th.getMessage());
                th.printStackTrace();
                processException(th);
                return false;
            }
        }
        EventDispatcher.unregisterEventForDelegation(this, str, str2);
        return false;
    }

    @Override // com.google.appinventor.components.runtime.Form, com.google.appinventor.components.runtime.HandlesEventDispatching
    public void dispatchGenericEvent(Component component, String str, boolean z, Object[] objArr) throws Throwable {
        Object objLookupInFormEnvironment = lookupInFormEnvironment(misc.string$To$Symbol(strings.stringAppend("any$", getSimpleName(component), "$", str)));
        if (objLookupInFormEnvironment != Boolean.FALSE) {
            try {
                Scheme.apply.apply2(objLookupInFormEnvironment, lists.cons(component, lists.cons(z ? Boolean.TRUE : Boolean.FALSE, LList.makeList(objArr, 0))));
            } catch (PermissionException e) {
                e.printStackTrace();
                boolean z2 = this == component;
                if (!z2 ? z2 : IsEqual.apply(str, "PermissionNeeded")) {
                    processException(e);
                } else {
                    PermissionDenied(component, str, e.getPermissionNeeded());
                }
            } catch (StopBlocksExecution unused) {
            } catch (Throwable th) {
                androidLogForm(th.getMessage());
                th.printStackTrace();
                processException(th);
            }
        }
    }

    public Object lookupHandler(Object obj, Object obj2) {
        return lookupInFormEnvironment(misc.string$To$Symbol(EventDispatcher.makeFullEventName(obj == null ? null : obj.toString(), obj2 != null ? obj2.toString() : null)));
    }

    public static SimpleSymbol lambda1symbolAppend$V(Object[] objArr) throws Throwable {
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

    @Override // com.google.appinventor.components.runtime.Form
    public void $define() throws Throwable {
        Language.setDefaults(Scheme.getInstance());
        try {
            run();
        } catch (Exception e) {
            androidLogForm(e.getMessage());
            processException(e);
        }
        scrChart1 = this;
        addToFormEnvironment(Lit0, this);
        Object cdr = this.events$Mnto$Mnregister;
        while (cdr != LList.Empty) {
            try {
                Pair pair = (Pair) cdr;
                Object car = pair.getCar();
                Object objApply1 = lists.car.apply1(car);
                String string = null;
                String string2 = objApply1 == null ? null : objApply1.toString();
                Object objApply12 = lists.cdr.apply1(car);
                if (objApply12 != null) {
                    string = objApply12.toString();
                }
                EventDispatcher.registerEventForDelegation(this, string2, string);
                cdr = pair.getCdr();
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "arg0", -2, cdr);
            }
        }
        try {
            Object objReverse = lists.reverse(this.components$Mnto$Mncreate);
            addToGlobalVars(Lit2, lambda$Fn1);
            Object objReverse2 = lists.reverse(this.form$Mndo$Mnafter$Mncreation);
            while (objReverse2 != LList.Empty) {
                try {
                    Pair pair2 = (Pair) objReverse2;
                    misc.force(pair2.getCar());
                    objReverse2 = pair2.getCdr();
                } catch (ClassCastException e3) {
                    throw new WrongType(e3, "arg0", -2, objReverse2);
                }
            }
            Object cdr2 = objReverse;
            while (cdr2 != LList.Empty) {
                try {
                    Pair pair3 = (Pair) cdr2;
                    Object car2 = pair3.getCar();
                    Object objApply13 = lists.caddr.apply1(car2);
                    lists.cadddr.apply1(car2);
                    Object objApply14 = lists.cadr.apply1(car2);
                    Object objApply15 = lists.car.apply1(car2);
                    try {
                        Object objApply2 = Invoke.make.apply2(objApply14, lookupInFormEnvironment((Symbol) objApply15));
                        SlotSet.set$Mnfield$Ex.apply3(this, objApply13, objApply2);
                        try {
                            addToFormEnvironment((Symbol) objApply13, objApply2);
                            cdr2 = pair3.getCdr();
                        } catch (ClassCastException e4) {
                            throw new WrongType(e4, "add-to-form-environment", 0, objApply13);
                        }
                    } catch (ClassCastException e5) {
                        throw new WrongType(e5, "lookup-in-form-environment", 0, objApply15);
                    }
                } catch (ClassCastException e6) {
                    throw new WrongType(e6, "arg0", -2, cdr2);
                }
            }
            Object objReverse3 = lists.reverse(this.global$Mnvars$Mnto$Mncreate);
            while (objReverse3 != LList.Empty) {
                try {
                    Pair pair4 = (Pair) objReverse3;
                    Object car3 = pair4.getCar();
                    Object objApply16 = lists.car.apply1(car3);
                    try {
                        addToGlobalVarEnvironment((Symbol) objApply16, Scheme.applyToArgs.apply1(lists.cadr.apply1(car3)));
                        objReverse3 = pair4.getCdr();
                    } catch (ClassCastException e7) {
                        throw new WrongType(e7, "add-to-global-var-environment", 0, objApply16);
                    }
                } catch (ClassCastException e8) {
                    throw new WrongType(e8, "arg0", -2, objReverse3);
                }
            }
            Object cdr3 = objReverse;
            while (cdr3 != LList.Empty) {
                try {
                    Pair pair5 = (Pair) cdr3;
                    Object car4 = pair5.getCar();
                    lists.caddr.apply1(car4);
                    Object objApply17 = lists.cadddr.apply1(car4);
                    if (objApply17 != Boolean.FALSE) {
                        Scheme.applyToArgs.apply1(objApply17);
                    }
                    cdr3 = pair5.getCdr();
                } catch (ClassCastException e9) {
                    throw new WrongType(e9, "arg0", -2, cdr3);
                }
            }
            while (objReverse != LList.Empty) {
                try {
                    Pair pair6 = (Pair) objReverse;
                    Object car5 = pair6.getCar();
                    Object objApply18 = lists.caddr.apply1(car5);
                    lists.cadddr.apply1(car5);
                    callInitialize(SlotGet.field.apply2(this, objApply18));
                    objReverse = pair6.getCdr();
                } catch (ClassCastException e10) {
                    throw new WrongType(e10, "arg0", -2, objReverse);
                }
            }
        } catch (YailRuntimeError e11) {
            processException(e11);
        }
    }
}
