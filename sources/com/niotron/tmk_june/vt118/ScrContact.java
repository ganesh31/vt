package com.niotron.tmk_june.vt118;

import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.fragment.app.FragmentTransaction;
import cn.kevinkun.RegEx;
import com.dreamers.AlphaDialog.AlphaDialog;
import com.google.appinventor.components.common.FacebookBannerSize;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.AppInventorCompatActivity;
import com.google.appinventor.components.runtime.Clock;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.EventDispatcher;
import com.google.appinventor.components.runtime.FacebookBannerAd;
import com.google.appinventor.components.runtime.Form;
import com.google.appinventor.components.runtime.HandlesEventDispatching;
import com.google.appinventor.components.runtime.HorizontalArrangement;
import com.google.appinventor.components.runtime.Label;
import com.google.appinventor.components.runtime.NiotronCardView;
import com.google.appinventor.components.runtime.NiotronDeviceInfo;
import com.google.appinventor.components.runtime.NiotronMaterialButton;
import com.google.appinventor.components.runtime.NiotronMaterialTextBox;
import com.google.appinventor.components.runtime.NiotronSecurity;
import com.google.appinventor.components.runtime.Spacer;
import com.google.appinventor.components.runtime.TinyDB;
import com.google.appinventor.components.runtime.VerticalArrangement;
import com.google.appinventor.components.runtime.VerticalScrollArrangement;
import com.google.appinventor.components.runtime.Web;
import com.google.appinventor.components.runtime.errors.PermissionException;
import com.google.appinventor.components.runtime.errors.StopBlocksExecution;
import com.google.appinventor.components.runtime.errors.YailRuntimeError;
import com.google.appinventor.components.runtime.util.RetValManager;
import com.google.appinventor.components.runtime.util.RuntimeErrorAlert;
import com.google.youngandroid.runtime;
import com.onesignal.outcomes.OSOutcomeConstants;
import gnu.expr.Language;
import gnu.expr.ModuleBody;
import gnu.expr.ModuleInfo;
import gnu.expr.ModuleMethod;
import gnu.kawa.functions.Apply;
import gnu.kawa.functions.ApplyToArgs;
import gnu.kawa.functions.Format;
import gnu.kawa.functions.GetNamedPart;
import gnu.kawa.functions.IsEqual;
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
import xyz.logicaldevz.Rating.Rating;

/* compiled from: ScrContact.yail */
/* loaded from: classes2.dex */
public class ScrContact extends Form implements Runnable {
    static final SimpleSymbol Lit0;
    static final SimpleSymbol Lit1;
    static final SimpleSymbol Lit10;
    static final SimpleSymbol Lit100;
    static final IntNum Lit101;
    static final SimpleSymbol Lit102;
    static final SimpleSymbol Lit103;
    static final IntNum Lit104;
    static final SimpleSymbol Lit105;
    static final SimpleSymbol Lit106;
    static final SimpleSymbol Lit107;
    static final IntNum Lit108;
    static final SimpleSymbol Lit109;
    static final PairWithPosition Lit11;
    static final IntNum Lit110;
    static final SimpleSymbol Lit111;
    static final SimpleSymbol Lit112;
    static final SimpleSymbol Lit113;
    static final SimpleSymbol Lit114;
    static final SimpleSymbol Lit115;
    static final SimpleSymbol Lit116;
    static final SimpleSymbol Lit117;
    static final SimpleSymbol Lit118;
    static final SimpleSymbol Lit119;
    static final SimpleSymbol Lit12;
    static final IntNum Lit120;
    static final SimpleSymbol Lit121;
    static final SimpleSymbol Lit122;
    static final SimpleSymbol Lit123;
    static final SimpleSymbol Lit124;
    static final IntNum Lit125;
    static final SimpleSymbol Lit126;
    static final SimpleSymbol Lit127;
    static final SimpleSymbol Lit128;
    static final PairWithPosition Lit129;
    static final SimpleSymbol Lit13;
    static final SimpleSymbol Lit130;
    static final SimpleSymbol Lit131;
    static final SimpleSymbol Lit132;
    static final PairWithPosition Lit133;
    static final SimpleSymbol Lit134;
    static final PairWithPosition Lit135;
    static final SimpleSymbol Lit136;
    static final PairWithPosition Lit137;
    static final SimpleSymbol Lit138;
    static final PairWithPosition Lit139;
    static final SimpleSymbol Lit14;
    static final SimpleSymbol Lit140;
    static final PairWithPosition Lit141;
    static final SimpleSymbol Lit142;
    static final PairWithPosition Lit143;
    static final PairWithPosition Lit144;
    static final PairWithPosition Lit145;
    static final PairWithPosition Lit146;
    static final PairWithPosition Lit147;
    static final PairWithPosition Lit148;
    static final PairWithPosition Lit149;
    static final PairWithPosition Lit15;
    static final SimpleSymbol Lit150;
    static final SimpleSymbol Lit151;
    static final SimpleSymbol Lit152;
    static final IntNum Lit153;
    static final PairWithPosition Lit154;
    static final SimpleSymbol Lit155;
    static final PairWithPosition Lit156;
    static final PairWithPosition Lit157;
    static final SimpleSymbol Lit158;
    static final PairWithPosition Lit159;
    static final PairWithPosition Lit16;
    static final SimpleSymbol Lit160;
    static final SimpleSymbol Lit161;
    static final FString Lit162;
    static final SimpleSymbol Lit163;
    static final SimpleSymbol Lit164;
    static final IntNum Lit165;
    static final SimpleSymbol Lit166;
    static final SimpleSymbol Lit167;
    static final FString Lit168;
    static final FString Lit169;
    static final SimpleSymbol Lit17;
    static final IntNum Lit170;
    static final SimpleSymbol Lit171;
    static final FString Lit172;
    static final FString Lit173;
    static final SimpleSymbol Lit174;
    static final SimpleSymbol Lit175;
    static final SimpleSymbol Lit176;
    static final IntNum Lit177;
    static final SimpleSymbol Lit178;
    static final SimpleSymbol Lit179;
    static final PairWithPosition Lit18;
    static final SimpleSymbol Lit180;
    static final IntNum Lit181;
    static final FString Lit182;
    static final FString Lit183;
    static final SimpleSymbol Lit184;
    static final SimpleSymbol Lit185;
    static final IntNum Lit186;
    static final IntNum Lit187;
    static final FString Lit188;
    static final FString Lit189;
    static final SimpleSymbol Lit19;
    static final SimpleSymbol Lit190;
    static final SimpleSymbol Lit191;
    static final SimpleSymbol Lit192;
    static final IntNum Lit193;
    static final SimpleSymbol Lit194;
    static final IntNum Lit195;
    static final IntNum Lit196;
    static final IntNum Lit197;
    static final FString Lit198;
    static final SimpleSymbol Lit199;
    static final SimpleSymbol Lit2;
    static final PairWithPosition Lit20;
    static final SimpleSymbol Lit200;
    static final FString Lit201;
    static final SimpleSymbol Lit202;
    static final IntNum Lit203;
    static final FString Lit204;
    static final FString Lit205;
    static final SimpleSymbol Lit206;
    static final FString Lit207;
    static final FString Lit208;
    static final SimpleSymbol Lit209;
    static final SimpleSymbol Lit21;
    static final SimpleSymbol Lit210;
    static final IntNum Lit211;
    static final FString Lit212;
    static final FString Lit213;
    static final SimpleSymbol Lit214;
    static final FString Lit215;
    static final FString Lit216;
    static final FString Lit217;
    static final FString Lit218;
    static final SimpleSymbol Lit219;
    static final PairWithPosition Lit22;
    static final FString Lit220;
    static final FString Lit221;
    static final SimpleSymbol Lit222;
    static final SimpleSymbol Lit223;
    static final SimpleSymbol Lit224;
    static final IntNum Lit225;
    static final SimpleSymbol Lit226;
    static final SimpleSymbol Lit227;
    static final IntNum Lit228;
    static final FString Lit229;
    static final SimpleSymbol Lit23;
    static final FString Lit230;
    static final SimpleSymbol Lit231;
    static final FString Lit232;
    static final FString Lit233;
    static final SimpleSymbol Lit234;
    static final IntNum Lit235;
    static final SimpleSymbol Lit236;
    static final FString Lit237;
    static final FString Lit238;
    static final SimpleSymbol Lit239;
    static final PairWithPosition Lit24;
    static final FString Lit240;
    static final FString Lit241;
    static final SimpleSymbol Lit242;
    static final FString Lit243;
    static final FString Lit244;
    static final SimpleSymbol Lit245;
    static final IntNum Lit246;
    static final IntNum Lit247;
    static final FString Lit248;
    static final SimpleSymbol Lit249;
    static final PairWithPosition Lit25;
    static final PairWithPosition Lit250;
    static final SimpleSymbol Lit251;
    static final SimpleSymbol Lit252;
    static final PairWithPosition Lit253;
    static final PairWithPosition Lit254;
    static final PairWithPosition Lit255;
    static final PairWithPosition Lit256;
    static final IntNum Lit257;
    static final PairWithPosition Lit258;
    static final PairWithPosition Lit259;
    static final PairWithPosition Lit26;
    static final PairWithPosition Lit260;
    static final SimpleSymbol Lit261;
    static final SimpleSymbol Lit262;
    static final SimpleSymbol Lit263;
    static final PairWithPosition Lit264;
    static final PairWithPosition Lit265;
    static final SimpleSymbol Lit266;
    static final PairWithPosition Lit267;
    static final PairWithPosition Lit268;
    static final PairWithPosition Lit269;
    static final PairWithPosition Lit27;
    static final PairWithPosition Lit28;
    static final PairWithPosition Lit29;
    static final SimpleSymbol Lit3;
    static final PairWithPosition Lit30;
    static final PairWithPosition Lit31;
    static final PairWithPosition Lit32;
    static final PairWithPosition Lit33;
    static final PairWithPosition Lit34;
    static final PairWithPosition Lit35;
    static final PairWithPosition Lit36;
    static final PairWithPosition Lit37;
    static final PairWithPosition Lit38;
    static final SimpleSymbol Lit39;
    static final SimpleSymbol Lit4;
    static final SimpleSymbol Lit40;
    static final PairWithPosition Lit41;
    static final SimpleSymbol Lit42;
    static final PairWithPosition Lit43;
    static final IntNum Lit44;
    static final PairWithPosition Lit45;
    static final IntNum Lit46;
    static final PairWithPosition Lit47;
    static final IntNum Lit48;
    static final SimpleSymbol Lit49;
    static final SimpleSymbol Lit5;
    static final SimpleSymbol Lit50;
    static final SimpleSymbol Lit51;
    static final SimpleSymbol Lit52;
    static final SimpleSymbol Lit53;
    static final SimpleSymbol Lit54;
    static final SimpleSymbol Lit55;
    static final SimpleSymbol Lit56;
    static final SimpleSymbol Lit57;
    static final SimpleSymbol Lit58;
    static final IntNum Lit59;
    static final PairWithPosition Lit6;
    static final PairWithPosition Lit60;
    static final SimpleSymbol Lit61;
    static final SimpleSymbol Lit62;
    static final IntNum Lit63;
    static final SimpleSymbol Lit64;
    static final SimpleSymbol Lit65;
    static final SimpleSymbol Lit66;
    static final SimpleSymbol Lit67;
    static final SimpleSymbol Lit68;
    static final PairWithPosition Lit69;
    static final SimpleSymbol Lit7;
    static final PairWithPosition Lit70;
    static final PairWithPosition Lit71;
    static final PairWithPosition Lit72;
    static final PairWithPosition Lit73;
    static final PairWithPosition Lit74;
    static final PairWithPosition Lit75;
    static final SimpleSymbol Lit76;
    static final SimpleSymbol Lit77;
    static final SimpleSymbol Lit78;
    static final PairWithPosition Lit79;
    static final SimpleSymbol Lit8;
    static final SimpleSymbol Lit80;
    static final SimpleSymbol Lit81;
    static final IntNum Lit82;
    static final PairWithPosition Lit83;
    static final PairWithPosition Lit84;
    static final SimpleSymbol Lit85;
    static final SimpleSymbol Lit86;
    static final PairWithPosition Lit87;
    static final SimpleSymbol Lit88;
    static final PairWithPosition Lit89;
    static final SimpleSymbol Lit9;
    static final SimpleSymbol Lit90;
    static final SimpleSymbol Lit91;
    static final IntNum Lit92;
    static final PairWithPosition Lit93;
    static final PairWithPosition Lit94;
    static final PairWithPosition Lit95;
    static final PairWithPosition Lit96;
    static final PairWithPosition Lit97;
    static final PairWithPosition Lit98;
    static final SimpleSymbol Lit99;
    public static ScrContact ScrContact;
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
    static final ModuleMethod lambda$Fn24 = null;
    static final ModuleMethod lambda$Fn25 = null;
    static final ModuleMethod lambda$Fn26 = null;
    static final ModuleMethod lambda$Fn27 = null;
    static final ModuleMethod lambda$Fn28 = null;
    static final ModuleMethod lambda$Fn29 = null;
    static final ModuleMethod lambda$Fn3 = null;
    static final ModuleMethod lambda$Fn30 = null;
    static final ModuleMethod lambda$Fn31 = null;
    static final ModuleMethod lambda$Fn32 = null;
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
    static final ModuleMethod lambda$Fn63 = null;
    static final ModuleMethod lambda$Fn64 = null;
    static final ModuleMethod lambda$Fn7 = null;
    static final ModuleMethod lambda$Fn8 = null;
    static final ModuleMethod lambda$Fn9 = null;
    public Boolean $Stdebug$Mnform$St;
    public final ModuleMethod $define;
    public AlphaDialog AlphaDialog1;
    public NiotronCardView Card_View3;
    public Clock Clock1;
    public NiotronDeviceInfo Device_Info1;
    public FacebookBannerAd Facebook_Banner1;
    public HorizontalArrangement Horizontal_Arrangement23;
    public HorizontalArrangement Horizontal_Arrangement6;
    public Label Label11;
    public final ModuleMethod Label11$Click;
    public Label Label12;
    public Label Label13;
    public Label Label14;
    public Label Label15;
    public Label Label16;
    public Label Label17;
    public Label Label38;
    public NiotronMaterialButton Material_Button1;
    public final ModuleMethod Material_Button1$Click;
    public Rating Rating1;
    public RegEx RegEx1;
    public final ModuleMethod ScrContact$Initialize;
    public NiotronSecurity Security1;
    public Spacer Spacer1;
    public Spacer Spacer19;
    public Spacer Spacer2;
    public Spacer Spacer20;
    public TinyDB TinyDBLogin;
    public VerticalScrollArrangement Vertical_Scroll_Arrangement1;
    public Web Web1;
    public final ModuleMethod add$Mnto$Mncomponents;
    public final ModuleMethod add$Mnto$Mnevents;
    public final ModuleMethod add$Mnto$Mnform$Mndo$Mnafter$Mncreation;
    public final ModuleMethod add$Mnto$Mnform$Mnenvironment;
    public final ModuleMethod add$Mnto$Mnglobal$Mnvar$Mnenvironment;
    public final ModuleMethod add$Mnto$Mnglobal$Mnvars;
    public final ModuleMethod android$Mnlog$Mnform;
    public final ModuleMethod any$NiotronMaterialTextBox$OnTextChange;
    public LList components$Mnto$Mncreate;
    public NiotronCardView cvToast;
    public final ModuleMethod dispatchEvent;
    public final ModuleMethod dispatchGenericEvent;
    public LList events$Mnto$Mnregister;
    public LList form$Mndo$Mnafter$Mncreation;
    public Environment form$Mnenvironment;
    public Symbol form$Mnname$Mnsymbol;
    public final ModuleMethod get$Mnsimple$Mnname;
    public Environment global$Mnvar$Mnenvironment;
    public LList global$Mnvars$Mnto$Mncreate;
    public HorizontalArrangement haRating;
    public final ModuleMethod is$Mnbound$Mnin$Mnform$Mnenvironment;
    public Label lTitle_copy;
    public final ModuleMethod lookup$Mnhandler;
    public final ModuleMethod lookup$Mnin$Mnform$Mnenvironment;
    public NiotronMaterialTextBox mtxtDesc;
    public NiotronMaterialTextBox mtxtEmail;
    public final ModuleMethod onCreate;
    public final ModuleMethod process$Mnexception;
    public final ModuleMethod send$Mnerror;
    public VerticalArrangement vaMain;
    static final SimpleSymbol Lit326 = (SimpleSymbol) new SimpleSymbol("component").readResolve();
    static final SimpleSymbol Lit325 = (SimpleSymbol) new SimpleSymbol("list").readResolve();
    static final SimpleSymbol Lit324 = (SimpleSymbol) new SimpleSymbol("any").readResolve();
    static final SimpleSymbol Lit323 = (SimpleSymbol) new SimpleSymbol("lookup-handler").readResolve();
    static final SimpleSymbol Lit322 = (SimpleSymbol) new SimpleSymbol("dispatchGenericEvent").readResolve();
    static final SimpleSymbol Lit321 = (SimpleSymbol) new SimpleSymbol("dispatchEvent").readResolve();
    static final SimpleSymbol Lit320 = (SimpleSymbol) new SimpleSymbol("send-error").readResolve();
    static final SimpleSymbol Lit319 = (SimpleSymbol) new SimpleSymbol("add-to-form-do-after-creation").readResolve();
    static final SimpleSymbol Lit318 = (SimpleSymbol) new SimpleSymbol("add-to-global-vars").readResolve();
    static final SimpleSymbol Lit317 = (SimpleSymbol) new SimpleSymbol("add-to-components").readResolve();
    static final SimpleSymbol Lit316 = (SimpleSymbol) new SimpleSymbol("add-to-events").readResolve();
    static final SimpleSymbol Lit315 = (SimpleSymbol) new SimpleSymbol("add-to-global-var-environment").readResolve();
    static final SimpleSymbol Lit314 = (SimpleSymbol) new SimpleSymbol("is-bound-in-form-environment").readResolve();
    static final SimpleSymbol Lit313 = (SimpleSymbol) new SimpleSymbol("lookup-in-form-environment").readResolve();
    static final SimpleSymbol Lit312 = (SimpleSymbol) new SimpleSymbol("add-to-form-environment").readResolve();
    static final SimpleSymbol Lit311 = (SimpleSymbol) new SimpleSymbol("android-log-form").readResolve();
    static final SimpleSymbol Lit310 = (SimpleSymbol) new SimpleSymbol("get-simple-name").readResolve();
    static final FString Lit309 = new FString("com.google.appinventor.components.runtime.NiotronSecurity");
    static final FString Lit308 = new FString("com.google.appinventor.components.runtime.NiotronSecurity");
    static final FString Lit307 = new FString("com.google.appinventor.components.runtime.Web");
    static final FString Lit306 = new FString("com.google.appinventor.components.runtime.Web");
    static final FString Lit305 = new FString("com.google.appinventor.components.runtime.Clock");
    static final SimpleSymbol Lit304 = (SimpleSymbol) new SimpleSymbol("TimerEnabled").readResolve();
    static final FString Lit303 = new FString("com.google.appinventor.components.runtime.Clock");
    static final FString Lit302 = new FString("com.dreamers.AlphaDialog.AlphaDialog");
    static final FString Lit301 = new FString("com.dreamers.AlphaDialog.AlphaDialog");
    static final FString Lit300 = new FString("cn.kevinkun.RegEx");
    static final FString Lit299 = new FString("cn.kevinkun.RegEx");
    static final FString Lit298 = new FString("com.google.appinventor.components.runtime.NiotronDeviceInfo");
    static final FString Lit297 = new FString("com.google.appinventor.components.runtime.NiotronDeviceInfo");
    static final FString Lit296 = new FString("com.google.appinventor.components.runtime.TinyDB");
    static final SimpleSymbol Lit295 = (SimpleSymbol) new SimpleSymbol("Namespace").readResolve();
    static final FString Lit294 = new FString("com.google.appinventor.components.runtime.TinyDB");
    static final FString Lit293 = new FString("xyz.logicaldevz.Rating.Rating");
    static final FString Lit292 = new FString("xyz.logicaldevz.Rating.Rating");
    static final FString Lit291 = new FString("com.google.appinventor.components.runtime.Spacer");
    static final SimpleSymbol Lit290 = (SimpleSymbol) new SimpleSymbol("Spacer20").readResolve();
    static final FString Lit289 = new FString("com.google.appinventor.components.runtime.Spacer");
    static final FString Lit288 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit287 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit286 = new FString("com.google.appinventor.components.runtime.Spacer");
    static final SimpleSymbol Lit285 = (SimpleSymbol) new SimpleSymbol("Spacer19").readResolve();
    static final FString Lit284 = new FString("com.google.appinventor.components.runtime.Spacer");
    static final FString Lit283 = new FString("com.google.appinventor.components.runtime.Label");
    static final IntNum Lit282 = IntNum.make(20);
    static final FString Lit281 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit280 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final IntNum Lit279 = IntNum.make(-1080);
    static final IntNum Lit278 = IntNum.make(60);
    static final SimpleSymbol Lit277 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement23").readResolve();
    static final FString Lit276 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit275 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
    static final SimpleSymbol Lit274 = (SimpleSymbol) new SimpleSymbol("RippleEnabled").readResolve();
    static final FString Lit273 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
    static final FString Lit272 = new FString("com.google.appinventor.components.runtime.FacebookBannerAd");
    static final FString Lit271 = new FString("com.google.appinventor.components.runtime.FacebookBannerAd");
    static final SimpleSymbol Lit270 = (SimpleSymbol) new SimpleSymbol("Material_Button1$Click").readResolve();

    static {
        SimpleSymbol simpleSymbol = Lit325;
        SimpleSymbol simpleSymbol2 = (SimpleSymbol) new SimpleSymbol(PropertyTypeConstants.PROPERTY_TYPE_TEXT).readResolve();
        Lit7 = simpleSymbol2;
        Lit269 = PairWithPosition.make(simpleSymbol, PairWithPosition.make(simpleSymbol2, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1279776), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1279770);
        SimpleSymbol simpleSymbol3 = Lit324;
        Lit268 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1279743), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1279739), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1279735), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1279731), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1279726);
        SimpleSymbol simpleSymbol4 = Lit7;
        Lit267 = PairWithPosition.make(simpleSymbol4, PairWithPosition.make(simpleSymbol4, PairWithPosition.make(simpleSymbol4, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1279708), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1279703), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1279697);
        Lit266 = (SimpleSymbol) new SimpleSymbol("GetDeviceID").readResolve();
        SimpleSymbol simpleSymbol5 = Lit7;
        Lit265 = PairWithPosition.make(simpleSymbol5, PairWithPosition.make(simpleSymbol5, PairWithPosition.make(simpleSymbol5, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1279478), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1279473), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1279467);
        Lit264 = PairWithPosition.make((SimpleSymbol) new SimpleSymbol("InstantInTime").readResolve(), PairWithPosition.make(Lit7, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1279308), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1279293);
        Lit263 = (SimpleSymbol) new SimpleSymbol("Now").readResolve();
        Lit262 = (SimpleSymbol) new SimpleSymbol("FormatDateTime").readResolve();
        Lit261 = (SimpleSymbol) new SimpleSymbol("Clock1").readResolve();
        SimpleSymbol simpleSymbol6 = Lit7;
        Lit260 = PairWithPosition.make(simpleSymbol6, PairWithPosition.make(simpleSymbol6, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1278931), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1278925);
        SimpleSymbol simpleSymbol7 = (SimpleSymbol) new SimpleSymbol("boolean").readResolve();
        Lit65 = simpleSymbol7;
        Lit259 = PairWithPosition.make(simpleSymbol7, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1278675);
        SimpleSymbol simpleSymbol8 = (SimpleSymbol) new SimpleSymbol("number").readResolve();
        Lit55 = simpleSymbol8;
        Lit258 = PairWithPosition.make(simpleSymbol8, PairWithPosition.make(simpleSymbol8, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1278576), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1278568);
        Lit257 = IntNum.make(15);
        Lit256 = PairWithPosition.make(Lit7, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1278546);
        Lit255 = PairWithPosition.make(Lit65, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1278391);
        Lit254 = PairWithPosition.make(Lit65, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1278288);
        Lit253 = PairWithPosition.make(Lit7, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1278278);
        Lit252 = (SimpleSymbol) new SimpleSymbol("IsEmail").readResolve();
        Lit251 = (SimpleSymbol) new SimpleSymbol("RegEx1").readResolve();
        SimpleSymbol simpleSymbol9 = Lit55;
        Lit250 = PairWithPosition.make(simpleSymbol9, PairWithPosition.make(simpleSymbol9, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1278052), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 1278044);
        Lit249 = (SimpleSymbol) new SimpleSymbol("GetRating").readResolve();
        Lit248 = new FString("com.google.appinventor.components.runtime.NiotronMaterialButton");
        Lit247 = IntNum.make(new int[]{-1, 0});
        Lit246 = IntNum.make(new int[]{-12627531, 0});
        Lit245 = (SimpleSymbol) new SimpleSymbol("Material_Button1").readResolve();
        Lit244 = new FString("com.google.appinventor.components.runtime.NiotronMaterialButton");
        Lit243 = new FString("com.google.appinventor.components.runtime.Label");
        Lit242 = (SimpleSymbol) new SimpleSymbol("HTMLFormat").readResolve();
        Lit241 = new FString("com.google.appinventor.components.runtime.Label");
        Lit240 = new FString("com.google.appinventor.components.runtime.Label");
        Lit239 = (SimpleSymbol) new SimpleSymbol("Label16").readResolve();
        Lit238 = new FString("com.google.appinventor.components.runtime.Label");
        Lit237 = new FString("com.google.appinventor.components.runtime.NiotronMaterialTextBox");
        Lit236 = (SimpleSymbol) new SimpleSymbol("SingleLine").readResolve();
        Lit235 = IntNum.make(new int[]{-6381922, 0});
        Lit234 = (SimpleSymbol) new SimpleSymbol("ErrorText").readResolve();
        Lit233 = new FString("com.google.appinventor.components.runtime.NiotronMaterialTextBox");
        Lit232 = new FString("com.google.appinventor.components.runtime.Label");
        Lit231 = (SimpleSymbol) new SimpleSymbol("Label15").readResolve();
        Lit230 = new FString("com.google.appinventor.components.runtime.Label");
        Lit229 = new FString("com.google.appinventor.components.runtime.NiotronMaterialTextBox");
        Lit228 = IntNum.make(new int[]{-6381922, 0});
        Lit227 = (SimpleSymbol) new SimpleSymbol("InputType").readResolve();
        Lit226 = (SimpleSymbol) new SimpleSymbol("Hint").readResolve();
        Lit225 = IntNum.make(new int[]{-6381922, 0});
        Lit224 = (SimpleSymbol) new SimpleSymbol("FocusedBorderColor").readResolve();
        Lit223 = (SimpleSymbol) new SimpleSymbol("Enabled").readResolve();
        Lit222 = (SimpleSymbol) new SimpleSymbol("Bordered").readResolve();
        Lit221 = new FString("com.google.appinventor.components.runtime.NiotronMaterialTextBox");
        Lit220 = new FString("com.google.appinventor.components.runtime.Label");
        Lit219 = (SimpleSymbol) new SimpleSymbol("Label14").readResolve();
        Lit218 = new FString("com.google.appinventor.components.runtime.Label");
        Lit217 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit216 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit215 = new FString("com.google.appinventor.components.runtime.Label");
        Lit214 = (SimpleSymbol) new SimpleSymbol("Label13").readResolve();
        Lit213 = new FString("com.google.appinventor.components.runtime.Label");
        Lit212 = new FString("com.google.appinventor.components.runtime.VerticalScrollArrangement");
        Lit211 = IntNum.make(-1090);
        Lit210 = (SimpleSymbol) new SimpleSymbol("ScrollbarVisible").readResolve();
        Lit209 = (SimpleSymbol) new SimpleSymbol("Vertical_Scroll_Arrangement1").readResolve();
        Lit208 = new FString("com.google.appinventor.components.runtime.VerticalScrollArrangement");
        Lit207 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit206 = (SimpleSymbol) new SimpleSymbol("Spacer2").readResolve();
        Lit205 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit204 = new FString("com.google.appinventor.components.runtime.Label");
        Lit203 = IntNum.make(new int[]{-6381922, 0});
        Lit202 = (SimpleSymbol) new SimpleSymbol("Label12").readResolve();
        Lit201 = new FString("com.google.appinventor.components.runtime.Label");
        Lit200 = (SimpleSymbol) new SimpleSymbol("Click").readResolve();
        Lit199 = (SimpleSymbol) new SimpleSymbol("Label11$Click").readResolve();
        Lit198 = new FString("com.google.appinventor.components.runtime.Label");
        Lit197 = IntNum.make(40);
        Lit196 = IntNum.make(new int[]{-6381922, 0});
        Lit195 = IntNum.make(1);
        Lit194 = (SimpleSymbol) new SimpleSymbol("TextAlignment").readResolve();
        Lit193 = IntNum.make(4);
        Lit192 = (SimpleSymbol) new SimpleSymbol("FontTypeface").readResolve();
        Lit191 = (SimpleSymbol) new SimpleSymbol("FontSize").readResolve();
        Lit190 = (SimpleSymbol) new SimpleSymbol("Label11").readResolve();
        Lit189 = new FString("com.google.appinventor.components.runtime.Label");
        Lit188 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit187 = IntNum.make(50);
        Lit186 = IntNum.make(16777215);
        Lit185 = (SimpleSymbol) new SimpleSymbol("AlignVertical").readResolve();
        Lit184 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement6").readResolve();
        Lit183 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit182 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit181 = IntNum.make(-1095);
        Lit180 = (SimpleSymbol) new SimpleSymbol("Elevation").readResolve();
        Lit179 = (SimpleSymbol) new SimpleSymbol("ContentPaddingTop").readResolve();
        Lit178 = (SimpleSymbol) new SimpleSymbol("ContentPaddingRight").readResolve();
        Lit177 = IntNum.make(10);
        Lit176 = (SimpleSymbol) new SimpleSymbol("ContentPaddingLeft").readResolve();
        Lit175 = (SimpleSymbol) new SimpleSymbol("ContentPaddingBottom").readResolve();
        Lit174 = (SimpleSymbol) new SimpleSymbol("CompatPadding").readResolve();
        Lit173 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit172 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit171 = (SimpleSymbol) new SimpleSymbol("Width").readResolve();
        Lit170 = IntNum.make(-2);
        Lit169 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit168 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit167 = (SimpleSymbol) new SimpleSymbol("HeihPadding").readResolve();
        Lit166 = (SimpleSymbol) new SimpleSymbol("HeihMargin").readResolve();
        Lit165 = IntNum.make(25);
        Lit164 = (SimpleSymbol) new SimpleSymbol("Height").readResolve();
        Lit163 = (SimpleSymbol) new SimpleSymbol("Spacer1").readResolve();
        Lit162 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit161 = (SimpleSymbol) new SimpleSymbol("Initialize").readResolve();
        Lit160 = (SimpleSymbol) new SimpleSymbol("ScrContact$Initialize").readResolve();
        Lit159 = PairWithPosition.make(Lit7, PairWithPosition.make(Lit324, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 170780), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 170774);
        Lit158 = (SimpleSymbol) new SimpleSymbol("LoadBannerAd").readResolve();
        Lit157 = PairWithPosition.make(Lit65, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 170543);
        Lit156 = PairWithPosition.make(Lit7, PairWithPosition.make(Lit324, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 170535), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 170529);
        Lit155 = (SimpleSymbol) new SimpleSymbol("Facebook_Banner1").readResolve();
        Lit154 = PairWithPosition.make(Lit326, PairWithPosition.make(Lit55, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 170285), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 170274);
        Lit153 = IntNum.make(5);
        Lit152 = (SimpleSymbol) new SimpleSymbol("haRating").readResolve();
        Lit151 = (SimpleSymbol) new SimpleSymbol("CreateRatingBar").readResolve();
        Lit150 = (SimpleSymbol) new SimpleSymbol("Rating1").readResolve();
        SimpleSymbol simpleSymbol10 = Lit7;
        Lit149 = PairWithPosition.make(simpleSymbol10, PairWithPosition.make(simpleSymbol10, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 170154), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 170148);
        Lit148 = PairWithPosition.make(Lit325, PairWithPosition.make(Lit7, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 170116), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 170110);
        SimpleSymbol simpleSymbol11 = Lit324;
        Lit147 = PairWithPosition.make(simpleSymbol11, PairWithPosition.make(simpleSymbol11, PairWithPosition.make(simpleSymbol11, PairWithPosition.make(simpleSymbol11, PairWithPosition.make(simpleSymbol11, PairWithPosition.make(simpleSymbol11, PairWithPosition.make(simpleSymbol11, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 170056), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 170052), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 170048), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 170044), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 170040), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 170036), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 170031);
        SimpleSymbol simpleSymbol12 = Lit7;
        Lit146 = PairWithPosition.make(simpleSymbol12, PairWithPosition.make(simpleSymbol12, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 170013), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 170007);
        Lit145 = PairWithPosition.make(Lit7, PairWithPosition.make(Lit324, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 169998), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 169992);
        SimpleSymbol simpleSymbol13 = Lit7;
        Lit144 = PairWithPosition.make(simpleSymbol13, PairWithPosition.make(simpleSymbol13, PairWithPosition.make(simpleSymbol13, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 169975), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 169970), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 169964);
        SimpleSymbol simpleSymbol14 = Lit7;
        Lit143 = PairWithPosition.make(simpleSymbol14, PairWithPosition.make(simpleSymbol14, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 169660), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 169654);
        Lit142 = (SimpleSymbol) new SimpleSymbol("GetLanguageCode").readResolve();
        SimpleSymbol simpleSymbol15 = Lit7;
        Lit141 = PairWithPosition.make(simpleSymbol15, PairWithPosition.make(simpleSymbol15, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 169484), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 169478);
        Lit140 = (SimpleSymbol) new SimpleSymbol("Manufacturer").readResolve();
        SimpleSymbol simpleSymbol16 = Lit7;
        Lit139 = PairWithPosition.make(simpleSymbol16, PairWithPosition.make(simpleSymbol16, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 169307), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 169301);
        Lit138 = (SimpleSymbol) new SimpleSymbol("SDKVersion").readResolve();
        SimpleSymbol simpleSymbol17 = Lit7;
        Lit137 = PairWithPosition.make(simpleSymbol17, PairWithPosition.make(simpleSymbol17, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 169138), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 169132);
        Lit136 = (SimpleSymbol) new SimpleSymbol("ModelName").readResolve();
        SimpleSymbol simpleSymbol18 = Lit7;
        Lit135 = PairWithPosition.make(simpleSymbol18, PairWithPosition.make(simpleSymbol18, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 168971), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 168965);
        Lit134 = (SimpleSymbol) new SimpleSymbol("Brand").readResolve();
        SimpleSymbol simpleSymbol19 = Lit7;
        Lit133 = PairWithPosition.make(simpleSymbol19, PairWithPosition.make(simpleSymbol19, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 168813), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 168807);
        Lit132 = (SimpleSymbol) new SimpleSymbol("AndroidVersion").readResolve();
        Lit131 = (SimpleSymbol) new SimpleSymbol("Device_Info1").readResolve();
        Lit130 = (SimpleSymbol) new SimpleSymbol("Label17").readResolve();
        Lit129 = PairWithPosition.make(Lit7, PairWithPosition.make(Lit324, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 168396), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 168390);
        Lit128 = (SimpleSymbol) new SimpleSymbol("mtxtEmail").readResolve();
        Lit127 = (SimpleSymbol) new SimpleSymbol("BackgroundImage").readResolve();
        Lit126 = (SimpleSymbol) new SimpleSymbol("VersionName").readResolve();
        Lit125 = IntNum.make(2);
        Lit124 = (SimpleSymbol) new SimpleSymbol("VersionCode").readResolve();
        Lit123 = (SimpleSymbol) new SimpleSymbol("TitleVisible").readResolve();
        Lit122 = (SimpleSymbol) new SimpleSymbol("Title").readResolve();
        Lit121 = (SimpleSymbol) new SimpleSymbol("TargetSdkVersion").readResolve();
        Lit120 = IntNum.make(new int[]{-1, 0});
        Lit119 = (SimpleSymbol) new SimpleSymbol("StatusBarColor").readResolve();
        Lit118 = (SimpleSymbol) new SimpleSymbol("SplashImage").readResolve();
        Lit117 = (SimpleSymbol) new SimpleSymbol("Sizing").readResolve();
        Lit116 = (SimpleSymbol) new SimpleSymbol("ShowStatusBar").readResolve();
        Lit115 = (SimpleSymbol) new SimpleSymbol("ShowOptionsMenu").readResolve();
        Lit114 = (SimpleSymbol) new SimpleSymbol("ShowNavigationBar").readResolve();
        Lit113 = (SimpleSymbol) new SimpleSymbol("ShowListsAsJson").readResolve();
        Lit112 = (SimpleSymbol) new SimpleSymbol("ShowAboutInMenu").readResolve();
        Lit111 = (SimpleSymbol) new SimpleSymbol("ScreenOrientation").readResolve();
        Lit110 = IntNum.make(new int[]{-16742201, 0});
        Lit109 = (SimpleSymbol) new SimpleSymbol("PrimaryColorDark").readResolve();
        Lit108 = IntNum.make(new int[]{-16602892, 0});
        Lit107 = (SimpleSymbol) new SimpleSymbol("PrimaryColor").readResolve();
        Lit106 = (SimpleSymbol) new SimpleSymbol("Icon").readResolve();
        Lit105 = (SimpleSymbol) new SimpleSymbol("AppName").readResolve();
        Lit104 = IntNum.make(3);
        Lit103 = (SimpleSymbol) new SimpleSymbol("AlignHorizontal").readResolve();
        Lit102 = (SimpleSymbol) new SimpleSymbol("ActionBar").readResolve();
        Lit101 = IntNum.make(new int[]{-16729388, 0});
        Lit100 = (SimpleSymbol) new SimpleSymbol("AccentColor").readResolve();
        Lit99 = (SimpleSymbol) new SimpleSymbol("g$log").readResolve();
        Lit98 = PairWithPosition.make(Lit7, PairWithPosition.make(Lit324, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 50063), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 50057);
        Lit97 = PairWithPosition.make(Lit7, PairWithPosition.make(Lit324, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 49834), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 49828);
        Lit96 = PairWithPosition.make(Lit7, PairWithPosition.make(Lit324, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 49676), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 49670);
        Lit95 = PairWithPosition.make(Lit7, PairWithPosition.make(Lit324, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 49472), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 49466);
        Lit94 = PairWithPosition.make(Lit7, PairWithPosition.make(Lit324, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 49317), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 49311);
        Lit93 = PairWithPosition.make(Lit7, PairWithPosition.make(Lit324, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 50063), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 50057);
        Lit92 = IntNum.make(-10066330);
        Lit91 = (SimpleSymbol) new SimpleSymbol("mtxtDesc").readResolve();
        Lit90 = (SimpleSymbol) new SimpleSymbol("StatusBarLightIcons").readResolve();
        Lit89 = PairWithPosition.make(Lit7, PairWithPosition.make(Lit324, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 49834), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 49828);
        Lit88 = (SimpleSymbol) new SimpleSymbol("Card_View3").readResolve();
        Lit87 = PairWithPosition.make(Lit7, PairWithPosition.make(Lit324, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 49676), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 49670);
        Lit86 = (SimpleSymbol) new SimpleSymbol(Component.LISTVIEW_KEY_IMAGE).readResolve();
        Lit85 = (SimpleSymbol) new SimpleSymbol("vaMain").readResolve();
        Lit84 = PairWithPosition.make(Lit7, PairWithPosition.make(Lit324, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 49472), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 49466);
        Lit83 = PairWithPosition.make(Lit7, PairWithPosition.make(Lit324, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 49317), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 49311);
        Lit82 = IntNum.make(-1);
        Lit81 = (SimpleSymbol) new SimpleSymbol("p$darkmode").readResolve();
        Lit80 = (SimpleSymbol) new SimpleSymbol("any$NiotronMaterialTextBox$OnTextChange").readResolve();
        Lit79 = PairWithPosition.make(Lit326, PairWithPosition.make(Lit65, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 45236), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 45225);
        Lit78 = (SimpleSymbol) new SimpleSymbol("ShowErrorMessage").readResolve();
        Lit77 = (SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.NiotronMaterialTextBox").readResolve();
        Lit76 = (SimpleSymbol) new SimpleSymbol("$component").readResolve();
        Lit75 = PairWithPosition.make(Lit326, PairWithPosition.make(Lit55, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 38221), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 38210);
        Lit74 = PairWithPosition.make(Lit7, PairWithPosition.make(Lit324, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 37951), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 37945);
        SimpleSymbol simpleSymbol20 = Lit7;
        Lit73 = PairWithPosition.make(simpleSymbol20, PairWithPosition.make(simpleSymbol20, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 37607), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 37601);
        SimpleSymbol simpleSymbol21 = Lit7;
        Lit72 = PairWithPosition.make(simpleSymbol21, PairWithPosition.make(simpleSymbol21, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 37419), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 37413);
        SimpleSymbol simpleSymbol22 = Lit7;
        Lit71 = PairWithPosition.make(simpleSymbol22, PairWithPosition.make(simpleSymbol22, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 37185), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 37179);
        SimpleSymbol simpleSymbol23 = Lit324;
        Lit70 = PairWithPosition.make(simpleSymbol23, PairWithPosition.make(simpleSymbol23, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 37028), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 37023);
        Lit69 = PairWithPosition.make(Lit326, PairWithPosition.make(Lit55, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 38221), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 38210);
        Lit68 = (SimpleSymbol) new SimpleSymbol("LongLength").readResolve();
        Lit67 = (SimpleSymbol) new SimpleSymbol("ShowToast").readResolve();
        Lit66 = (SimpleSymbol) new SimpleSymbol("AlphaDialog1").readResolve();
        Lit64 = (SimpleSymbol) new SimpleSymbol("Visible").readResolve();
        Lit63 = IntNum.make(0);
        Lit62 = (SimpleSymbol) new SimpleSymbol("Radius").readResolve();
        Lit61 = (SimpleSymbol) new SimpleSymbol("cvToast").readResolve();
        Lit60 = PairWithPosition.make(Lit7, PairWithPosition.make(Lit324, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 37951), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 37945);
        Lit59 = IntNum.make(-10066330);
        Lit58 = (SimpleSymbol) new SimpleSymbol("GetValue").readResolve();
        Lit57 = (SimpleSymbol) new SimpleSymbol("TinyDBLogin").readResolve();
        Lit56 = (SimpleSymbol) new SimpleSymbol("TextColor").readResolve();
        Lit54 = (SimpleSymbol) new SimpleSymbol("$x").readResolve();
        Lit53 = (SimpleSymbol) new SimpleSymbol("BackgroundColor").readResolve();
        Lit52 = (SimpleSymbol) new SimpleSymbol("Label38").readResolve();
        Lit51 = (SimpleSymbol) new SimpleSymbol("$name").readResolve();
        Lit50 = (SimpleSymbol) new SimpleSymbol("Text").readResolve();
        Lit49 = (SimpleSymbol) new SimpleSymbol("lTitle_copy").readResolve();
        Lit48 = IntNum.make(-3407872);
        SimpleSymbol simpleSymbol24 = Lit7;
        Lit47 = PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 37607), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 37601);
        Lit46 = IntNum.make(-16738048);
        SimpleSymbol simpleSymbol25 = Lit7;
        Lit45 = PairWithPosition.make(simpleSymbol25, PairWithPosition.make(simpleSymbol25, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 37419), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 37413);
        Lit44 = IntNum.make(-39424);
        SimpleSymbol simpleSymbol26 = Lit7;
        Lit43 = PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 37185), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 37179);
        Lit42 = (SimpleSymbol) new SimpleSymbol("$msg").readResolve();
        SimpleSymbol simpleSymbol27 = Lit324;
        Lit41 = PairWithPosition.make(simpleSymbol27, PairWithPosition.make(simpleSymbol27, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 37028), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 37023);
        Lit40 = (SimpleSymbol) new SimpleSymbol("$SuccessTorF").readResolve();
        Lit39 = (SimpleSymbol) new SimpleSymbol("p$notifiy").readResolve();
        Lit38 = PairWithPosition.make(Lit7, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34260);
        Lit37 = PairWithPosition.make(Lit325, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34250);
        SimpleSymbol simpleSymbol28 = Lit324;
        Lit36 = PairWithPosition.make(simpleSymbol28, PairWithPosition.make(simpleSymbol28, PairWithPosition.make(simpleSymbol28, PairWithPosition.make(simpleSymbol28, PairWithPosition.make(simpleSymbol28, PairWithPosition.make(simpleSymbol28, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34227), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34223), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34219), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34215), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34211), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34206);
        SimpleSymbol simpleSymbol29 = Lit324;
        Lit35 = PairWithPosition.make(simpleSymbol29, PairWithPosition.make(simpleSymbol29, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34182), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34177);
        SimpleSymbol simpleSymbol30 = Lit324;
        Lit34 = PairWithPosition.make(simpleSymbol30, PairWithPosition.make(simpleSymbol30, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34058), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34053);
        SimpleSymbol simpleSymbol31 = Lit324;
        Lit33 = PairWithPosition.make(simpleSymbol31, PairWithPosition.make(simpleSymbol31, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33940), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33935);
        SimpleSymbol simpleSymbol32 = Lit324;
        Lit32 = PairWithPosition.make(simpleSymbol32, PairWithPosition.make(simpleSymbol32, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33820), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33815);
        SimpleSymbol simpleSymbol33 = Lit324;
        Lit31 = PairWithPosition.make(simpleSymbol33, PairWithPosition.make(simpleSymbol33, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33696), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33691);
        Lit30 = PairWithPosition.make(Lit7, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33680);
        SimpleSymbol simpleSymbol34 = Lit324;
        Lit29 = PairWithPosition.make(simpleSymbol34, PairWithPosition.make(simpleSymbol34, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33508), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33503);
        SimpleSymbol simpleSymbol35 = Lit7;
        Lit28 = PairWithPosition.make(simpleSymbol35, PairWithPosition.make(simpleSymbol35, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33203), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33197);
        Lit27 = PairWithPosition.make(Lit7, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34260);
        Lit26 = PairWithPosition.make(Lit325, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34250);
        SimpleSymbol simpleSymbol36 = Lit324;
        Lit25 = PairWithPosition.make(simpleSymbol36, PairWithPosition.make(simpleSymbol36, PairWithPosition.make(simpleSymbol36, PairWithPosition.make(simpleSymbol36, PairWithPosition.make(simpleSymbol36, PairWithPosition.make(simpleSymbol36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34227), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34223), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34219), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34215), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34211), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34206);
        SimpleSymbol simpleSymbol37 = Lit324;
        Lit24 = PairWithPosition.make(simpleSymbol37, PairWithPosition.make(simpleSymbol37, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34182), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34177);
        Lit23 = (SimpleSymbol) new SimpleSymbol("$condition").readResolve();
        SimpleSymbol simpleSymbol38 = Lit324;
        Lit22 = PairWithPosition.make(simpleSymbol38, PairWithPosition.make(simpleSymbol38, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34058), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 34053);
        Lit21 = (SimpleSymbol) new SimpleSymbol("$values").readResolve();
        SimpleSymbol simpleSymbol39 = Lit324;
        Lit20 = PairWithPosition.make(simpleSymbol39, PairWithPosition.make(simpleSymbol39, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33940), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33935);
        Lit19 = (SimpleSymbol) new SimpleSymbol("$columns").readResolve();
        SimpleSymbol simpleSymbol40 = Lit324;
        Lit18 = PairWithPosition.make(simpleSymbol40, PairWithPosition.make(simpleSymbol40, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33820), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33815);
        Lit17 = (SimpleSymbol) new SimpleSymbol("$sheetname").readResolve();
        SimpleSymbol simpleSymbol41 = Lit324;
        Lit16 = PairWithPosition.make(simpleSymbol41, PairWithPosition.make(simpleSymbol41, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33696), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33691);
        Lit15 = PairWithPosition.make(Lit7, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33680);
        Lit14 = (SimpleSymbol) new SimpleSymbol("$id").readResolve();
        Lit13 = (SimpleSymbol) new SimpleSymbol("BASE64Encode").readResolve();
        Lit12 = (SimpleSymbol) new SimpleSymbol("Security1").readResolve();
        SimpleSymbol simpleSymbol42 = Lit324;
        Lit11 = PairWithPosition.make(simpleSymbol42, PairWithPosition.make(simpleSymbol42, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33508), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33503);
        Lit10 = (SimpleSymbol) new SimpleSymbol("$DML").readResolve();
        Lit9 = (SimpleSymbol) new SimpleSymbol("BuildRequestData").readResolve();
        Lit8 = (SimpleSymbol) new SimpleSymbol("PostText").readResolve();
        SimpleSymbol simpleSymbol43 = Lit7;
        Lit6 = PairWithPosition.make(simpleSymbol43, PairWithPosition.make(simpleSymbol43, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33203), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/ScrContact.yail", 33197);
        Lit5 = (SimpleSymbol) new SimpleSymbol("Url").readResolve();
        Lit4 = (SimpleSymbol) new SimpleSymbol("Web1").readResolve();
        Lit3 = (SimpleSymbol) new SimpleSymbol("p$postExec").readResolve();
        Lit2 = (SimpleSymbol) new SimpleSymbol("*the-null-value*").readResolve();
        Lit1 = (SimpleSymbol) new SimpleSymbol("getMessage").readResolve();
        Lit0 = (SimpleSymbol) new SimpleSymbol("ScrContact").readResolve();
    }

    public ScrContact() {
        ModuleInfo.register(this);
        frame frameVar = new frame();
        frameVar.$main = this;
        this.get$Mnsimple$Mnname = new ModuleMethod(frameVar, 1, Lit310, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.onCreate = new ModuleMethod(frameVar, 2, "onCreate", FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.android$Mnlog$Mnform = new ModuleMethod(frameVar, 3, Lit311, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.add$Mnto$Mnform$Mnenvironment = new ModuleMethod(frameVar, 4, Lit312, 8194);
        this.lookup$Mnin$Mnform$Mnenvironment = new ModuleMethod(frameVar, 5, Lit313, 8193);
        this.is$Mnbound$Mnin$Mnform$Mnenvironment = new ModuleMethod(frameVar, 7, Lit314, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.add$Mnto$Mnglobal$Mnvar$Mnenvironment = new ModuleMethod(frameVar, 8, Lit315, 8194);
        this.add$Mnto$Mnevents = new ModuleMethod(frameVar, 9, Lit316, 8194);
        this.add$Mnto$Mncomponents = new ModuleMethod(frameVar, 10, Lit317, 16388);
        this.add$Mnto$Mnglobal$Mnvars = new ModuleMethod(frameVar, 11, Lit318, 8194);
        this.add$Mnto$Mnform$Mndo$Mnafter$Mncreation = new ModuleMethod(frameVar, 12, Lit319, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.send$Mnerror = new ModuleMethod(frameVar, 13, Lit320, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.process$Mnexception = new ModuleMethod(frameVar, 14, "process-exception", FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.dispatchEvent = new ModuleMethod(frameVar, 15, Lit321, 16388);
        this.dispatchGenericEvent = new ModuleMethod(frameVar, 16, Lit322, 16388);
        this.lookup$Mnhandler = new ModuleMethod(frameVar, 17, Lit323, 8194);
        ModuleMethod moduleMethod = new ModuleMethod(frameVar, 18, null, 0);
        moduleMethod.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:627");
        lambda$Fn1 = moduleMethod;
        this.$define = new ModuleMethod(frameVar, 19, "$define", 0);
        lambda$Fn2 = new ModuleMethod(frameVar, 20, null, 24582);
        lambda$Fn4 = new ModuleMethod(frameVar, 21, null, 24582);
        lambda$Fn3 = new ModuleMethod(frameVar, 22, null, 0);
        lambda$Fn5 = new ModuleMethod(frameVar, 23, null, 8194);
        lambda$Fn7 = new ModuleMethod(frameVar, 24, null, 8194);
        lambda$Fn6 = new ModuleMethod(frameVar, 25, null, 0);
        this.any$NiotronMaterialTextBox$OnTextChange = new ModuleMethod(frameVar, 26, Lit80, 12291);
        lambda$Fn8 = new ModuleMethod(frameVar, 27, null, 0);
        lambda$Fn10 = new ModuleMethod(frameVar, 28, null, 0);
        lambda$Fn9 = new ModuleMethod(frameVar, 29, null, 0);
        lambda$Fn11 = new ModuleMethod(frameVar, 30, null, 0);
        lambda$Fn12 = new ModuleMethod(frameVar, 31, null, 0);
        this.ScrContact$Initialize = new ModuleMethod(frameVar, 32, Lit160, 0);
        lambda$Fn13 = new ModuleMethod(frameVar, 33, null, 0);
        lambda$Fn14 = new ModuleMethod(frameVar, 34, null, 0);
        lambda$Fn15 = new ModuleMethod(frameVar, 35, null, 0);
        lambda$Fn16 = new ModuleMethod(frameVar, 36, null, 0);
        lambda$Fn17 = new ModuleMethod(frameVar, 37, null, 0);
        lambda$Fn18 = new ModuleMethod(frameVar, 38, null, 0);
        lambda$Fn19 = new ModuleMethod(frameVar, 39, null, 0);
        lambda$Fn20 = new ModuleMethod(frameVar, 40, null, 0);
        lambda$Fn21 = new ModuleMethod(frameVar, 41, null, 0);
        lambda$Fn22 = new ModuleMethod(frameVar, 42, null, 0);
        this.Label11$Click = new ModuleMethod(frameVar, 43, Lit199, 0);
        lambda$Fn23 = new ModuleMethod(frameVar, 44, null, 0);
        lambda$Fn24 = new ModuleMethod(frameVar, 45, null, 0);
        lambda$Fn25 = new ModuleMethod(frameVar, 46, null, 0);
        lambda$Fn26 = new ModuleMethod(frameVar, 47, null, 0);
        lambda$Fn27 = new ModuleMethod(frameVar, 48, null, 0);
        lambda$Fn28 = new ModuleMethod(frameVar, 49, null, 0);
        lambda$Fn29 = new ModuleMethod(frameVar, 50, null, 0);
        lambda$Fn30 = new ModuleMethod(frameVar, 51, null, 0);
        lambda$Fn31 = new ModuleMethod(frameVar, 52, null, 0);
        lambda$Fn32 = new ModuleMethod(frameVar, 53, null, 0);
        lambda$Fn33 = new ModuleMethod(frameVar, 54, null, 0);
        lambda$Fn34 = new ModuleMethod(frameVar, 55, null, 0);
        lambda$Fn35 = new ModuleMethod(frameVar, 56, null, 0);
        lambda$Fn36 = new ModuleMethod(frameVar, 57, null, 0);
        lambda$Fn37 = new ModuleMethod(frameVar, 58, null, 0);
        lambda$Fn38 = new ModuleMethod(frameVar, 59, null, 0);
        lambda$Fn39 = new ModuleMethod(frameVar, 60, null, 0);
        lambda$Fn40 = new ModuleMethod(frameVar, 61, null, 0);
        lambda$Fn41 = new ModuleMethod(frameVar, 62, null, 0);
        lambda$Fn42 = new ModuleMethod(frameVar, 63, null, 0);
        lambda$Fn43 = new ModuleMethod(frameVar, 64, null, 0);
        lambda$Fn44 = new ModuleMethod(frameVar, 65, null, 0);
        lambda$Fn45 = new ModuleMethod(frameVar, 66, null, 0);
        lambda$Fn46 = new ModuleMethod(frameVar, 67, null, 0);
        this.Material_Button1$Click = new ModuleMethod(frameVar, 68, Lit270, 0);
        lambda$Fn47 = new ModuleMethod(frameVar, 69, null, 0);
        lambda$Fn48 = new ModuleMethod(frameVar, 70, null, 0);
        lambda$Fn49 = new ModuleMethod(frameVar, 71, null, 0);
        lambda$Fn50 = new ModuleMethod(frameVar, 72, null, 0);
        lambda$Fn51 = new ModuleMethod(frameVar, 73, null, 0);
        lambda$Fn52 = new ModuleMethod(frameVar, 74, null, 0);
        lambda$Fn53 = new ModuleMethod(frameVar, 75, null, 0);
        lambda$Fn54 = new ModuleMethod(frameVar, 76, null, 0);
        lambda$Fn55 = new ModuleMethod(frameVar, 77, null, 0);
        lambda$Fn56 = new ModuleMethod(frameVar, 78, null, 0);
        lambda$Fn57 = new ModuleMethod(frameVar, 79, null, 0);
        lambda$Fn58 = new ModuleMethod(frameVar, 80, null, 0);
        lambda$Fn59 = new ModuleMethod(frameVar, 81, null, 0);
        lambda$Fn60 = new ModuleMethod(frameVar, 82, null, 0);
        lambda$Fn61 = new ModuleMethod(frameVar, 83, null, 0);
        lambda$Fn62 = new ModuleMethod(frameVar, 84, null, 0);
        lambda$Fn63 = new ModuleMethod(frameVar, 85, null, 0);
        lambda$Fn64 = new ModuleMethod(frameVar, 86, null, 0);
    }

    static String lambda12() {
        return "";
    }

    static Object lambda2() {
        return null;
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
        Consumer consumer = callContext.consumer;
        runtime.$instance.run();
        this.$Stdebug$Mnform$St = Boolean.FALSE;
        this.form$Mnenvironment = Environment.make(Lit0.toString());
        FString fStringStringAppend = strings.stringAppend(Lit0.toString(), "-global-vars");
        this.global$Mnvar$Mnenvironment = Environment.make(fStringStringAppend == null ? null : fStringStringAppend.toString());
        ScrContact = null;
        this.form$Mnname$Mnsymbol = Lit0;
        this.events$Mnto$Mnregister = LList.Empty;
        this.components$Mnto$Mncreate = LList.Empty;
        this.global$Mnvars$Mnto$Mncreate = LList.Empty;
        this.form$Mndo$Mnafter$Mncreation = LList.Empty;
        runtime.$instance.run();
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit3, lambda$Fn2), consumer);
        } else {
            addToGlobalVars(Lit3, lambda$Fn3);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit39, lambda$Fn5), consumer);
        } else {
            addToGlobalVars(Lit39, lambda$Fn6);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addToCurrentFormEnvironment(Lit80, this.any$NiotronMaterialTextBox$OnTextChange), consumer);
        } else {
            addToFormEnvironment(Lit80, this.any$NiotronMaterialTextBox$OnTextChange);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit81, lambda$Fn8), consumer);
        } else {
            addToGlobalVars(Lit81, lambda$Fn9);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit99, ""), consumer);
        } else {
            addToGlobalVars(Lit99, lambda$Fn11);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.setAndCoerceProperty$Ex(Lit0, Lit100, Lit101, Lit55);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit102, Boolean.TRUE, Lit65);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit103, Lit104, Lit55);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit105, "vt17_2", Lit7);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit106, "VirtualTrading_icon.png", Lit7);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit107, Lit108, Lit55);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit109, Lit110, Lit55);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit111, "portrait", Lit7);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit112, Boolean.FALSE, Lit65);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit113, Boolean.TRUE, Lit65);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit114, Boolean.FALSE, Lit65);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit115, Boolean.FALSE, Lit65);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit116, Boolean.FALSE, Lit65);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit117, "Responsive", Lit7);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit118, "vt_splash.png", Lit7);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit119, Lit120, Lit55);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit90, Boolean.FALSE, Lit65);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit121, "31", Lit7);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit122, "ScrContact", Lit7);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit123, Boolean.FALSE, Lit65);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit124, Lit125, Lit55);
            Values.writeValues(runtime.setAndCoerceProperty$Ex(Lit0, Lit126, "1.0.2", Lit7), consumer);
        } else {
            addToFormDoAfterCreation(new Promise(lambda$Fn12));
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit160, this.ScrContact$Initialize);
        } else {
            addToFormEnvironment(Lit160, this.ScrContact$Initialize);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "ScrContact", "Initialize");
        } else {
            addToEvents(Lit0, Lit161);
        }
        this.Spacer1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit162, Lit163, lambda$Fn13), consumer);
        } else {
            addToComponents(Lit0, Lit168, Lit163, lambda$Fn14);
        }
        this.vaMain = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit169, Lit85, lambda$Fn15), consumer);
        } else {
            addToComponents(Lit0, Lit172, Lit85, lambda$Fn16);
        }
        this.Card_View3 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit85, Lit173, Lit88, lambda$Fn17), consumer);
        } else {
            addToComponents(Lit85, Lit182, Lit88, lambda$Fn18);
        }
        this.Horizontal_Arrangement6 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit88, Lit183, Lit184, lambda$Fn19), consumer);
        } else {
            addToComponents(Lit88, Lit188, Lit184, lambda$Fn20);
        }
        this.Label11 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit184, Lit189, Lit190, lambda$Fn21), consumer);
        } else {
            addToComponents(Lit184, Lit198, Lit190, lambda$Fn22);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit199, this.Label11$Click);
        } else {
            addToFormEnvironment(Lit199, this.Label11$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Label11", "Click");
        } else {
            addToEvents(Lit190, Lit200);
        }
        this.Label12 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit184, Lit201, Lit202, lambda$Fn23), consumer);
        } else {
            addToComponents(Lit184, Lit204, Lit202, lambda$Fn24);
        }
        this.Spacer2 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit85, Lit205, Lit206, lambda$Fn25), consumer);
        } else {
            addToComponents(Lit85, Lit207, Lit206, lambda$Fn26);
        }
        this.Vertical_Scroll_Arrangement1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit85, Lit208, Lit209, lambda$Fn27), consumer);
        } else {
            addToComponents(Lit85, Lit212, Lit209, lambda$Fn28);
        }
        this.Label13 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit209, Lit213, Lit214, lambda$Fn29), consumer);
        } else {
            addToComponents(Lit209, Lit215, Lit214, lambda$Fn30);
        }
        this.haRating = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit209, Lit216, Lit152, lambda$Fn31), consumer);
        } else {
            addToComponents(Lit209, Lit217, Lit152, lambda$Fn32);
        }
        this.Label14 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit209, Lit218, Lit219, lambda$Fn33), consumer);
        } else {
            addToComponents(Lit209, Lit220, Lit219, lambda$Fn34);
        }
        this.mtxtEmail = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit209, Lit221, Lit128, lambda$Fn35), consumer);
        } else {
            addToComponents(Lit209, Lit229, Lit128, lambda$Fn36);
        }
        this.Label15 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit209, Lit230, Lit231, lambda$Fn37), consumer);
        } else {
            addToComponents(Lit209, Lit232, Lit231, lambda$Fn38);
        }
        this.mtxtDesc = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit209, Lit233, Lit91, lambda$Fn39), consumer);
        } else {
            addToComponents(Lit209, Lit237, Lit91, lambda$Fn40);
        }
        this.Label16 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit209, Lit238, Lit239, lambda$Fn41), consumer);
        } else {
            addToComponents(Lit209, Lit240, Lit239, lambda$Fn42);
        }
        this.Label17 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit209, Lit241, Lit130, lambda$Fn43), consumer);
        } else {
            addToComponents(Lit209, Lit243, Lit130, lambda$Fn44);
        }
        this.Material_Button1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit209, Lit244, Lit245, lambda$Fn45), consumer);
        } else {
            addToComponents(Lit209, Lit248, Lit245, lambda$Fn46);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit270, this.Material_Button1$Click);
        } else {
            addToFormEnvironment(Lit270, this.Material_Button1$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Material_Button1", "Click");
        } else {
            addToEvents(Lit245, Lit200);
        }
        this.Facebook_Banner1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit85, Lit271, Lit155, lambda$Fn47), consumer);
        } else {
            addToComponents(Lit85, Lit272, Lit155, lambda$Fn48);
        }
        this.cvToast = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit273, Lit61, lambda$Fn49), consumer);
        } else {
            addToComponents(Lit0, Lit275, Lit61, lambda$Fn50);
        }
        this.Horizontal_Arrangement23 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit61, Lit276, Lit277, lambda$Fn51), consumer);
        } else {
            addToComponents(Lit61, Lit280, Lit277, lambda$Fn52);
        }
        this.Label38 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit277, Lit281, Lit52, lambda$Fn53), consumer);
        } else {
            addToComponents(Lit277, Lit283, Lit52, lambda$Fn54);
        }
        this.Spacer19 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit277, Lit284, Lit285, lambda$Fn55), consumer);
        } else {
            addToComponents(Lit277, Lit286, Lit285, lambda$Fn56);
        }
        this.lTitle_copy = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit277, Lit287, Lit49, lambda$Fn57), consumer);
        } else {
            addToComponents(Lit277, Lit288, Lit49, lambda$Fn58);
        }
        this.Spacer20 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit277, Lit289, Lit290, lambda$Fn59), consumer);
        } else {
            addToComponents(Lit277, Lit291, Lit290, lambda$Fn60);
        }
        this.Rating1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit292, Lit150, Boolean.FALSE), consumer);
        } else {
            addToComponents(Lit0, Lit293, Lit150, Boolean.FALSE);
        }
        this.TinyDBLogin = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit294, Lit57, lambda$Fn61), consumer);
        } else {
            addToComponents(Lit0, Lit296, Lit57, lambda$Fn62);
        }
        this.Device_Info1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit297, Lit131, Boolean.FALSE), consumer);
        } else {
            addToComponents(Lit0, Lit298, Lit131, Boolean.FALSE);
        }
        this.RegEx1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit299, Lit251, Boolean.FALSE), consumer);
        } else {
            addToComponents(Lit0, Lit300, Lit251, Boolean.FALSE);
        }
        this.AlphaDialog1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit301, Lit66, Boolean.FALSE), consumer);
        } else {
            addToComponents(Lit0, Lit302, Lit66, Boolean.FALSE);
        }
        this.Clock1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit303, Lit261, lambda$Fn63), consumer);
        } else {
            addToComponents(Lit0, Lit305, Lit261, lambda$Fn64);
        }
        this.Web1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit306, Lit4, Boolean.FALSE), consumer);
        } else {
            addToComponents(Lit0, Lit307, Lit4, Boolean.FALSE);
        }
        this.Security1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit308, Lit12, Boolean.FALSE), consumer);
        } else {
            addToComponents(Lit0, Lit309, Lit12, Boolean.FALSE);
        }
        runtime.initRuntime();
    }

    /* compiled from: ScrContact.yail */
    public class frame extends ModuleBody {
        ScrContact $main;

        @Override // gnu.expr.ModuleBody
        public Object apply3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3) {
            return moduleMethod.selector == 26 ? this.$main.any$NiotronMaterialTextBox$OnTextChange(obj, obj2, obj3) : super.apply3(moduleMethod, obj, obj2, obj3);
        }

        @Override // gnu.expr.ModuleBody
        public int match3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, CallContext callContext) {
            if (moduleMethod.selector != 26) {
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
        public Object applyN(ModuleMethod moduleMethod, Object[] objArr) {
            int i = moduleMethod.selector;
            return i != 20 ? i != 21 ? super.applyN(moduleMethod, objArr) : ScrContact.lambda5(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]) : ScrContact.lambda3(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]);
        }

        @Override // gnu.expr.ModuleBody
        public int matchN(ModuleMethod moduleMethod, Object[] objArr, CallContext callContext) {
            int i = moduleMethod.selector;
            if (i != 20 && i != 21) {
                return super.matchN(moduleMethod, objArr, callContext);
            }
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }

        @Override // gnu.expr.ModuleBody
        public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) {
            int i = moduleMethod.selector;
            if (i == 4) {
                try {
                    this.$main.addToFormEnvironment((Symbol) obj, obj2);
                    return Values.empty;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "add-to-form-environment", 1, obj);
                }
            }
            if (i == 5) {
                try {
                    return this.$main.lookupInFormEnvironment((Symbol) obj, obj2);
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "lookup-in-form-environment", 1, obj);
                }
            }
            if (i == 8) {
                try {
                    this.$main.addToGlobalVarEnvironment((Symbol) obj, obj2);
                    return Values.empty;
                } catch (ClassCastException e3) {
                    throw new WrongType(e3, "add-to-global-var-environment", 1, obj);
                }
            }
            if (i == 9) {
                this.$main.addToEvents(obj, obj2);
                return Values.empty;
            }
            if (i == 11) {
                this.$main.addToGlobalVars(obj, obj2);
                return Values.empty;
            }
            if (i == 17) {
                return this.$main.lookupHandler(obj, obj2);
            }
            if (i != 23) {
                return i != 24 ? super.apply2(moduleMethod, obj, obj2) : ScrContact.lambda8(obj, obj2);
            }
            return ScrContact.lambda6(obj, obj2);
        }

        @Override // gnu.expr.ModuleBody
        public Object apply0(ModuleMethod moduleMethod) throws Throwable {
            int i = moduleMethod.selector;
            if (i == 18) {
                return ScrContact.lambda2();
            }
            if (i == 19) {
                this.$main.$define();
                return Values.empty;
            }
            if (i == 22) {
                return ScrContact.lambda4();
            }
            if (i == 25) {
                return ScrContact.lambda7();
            }
            switch (i) {
                case 27:
                    return ScrContact.lambda9();
                case 28:
                    return ScrContact.lambda11();
                case 29:
                    return ScrContact.lambda10();
                case 30:
                    return ScrContact.lambda12();
                case 31:
                    return ScrContact.lambda13();
                case 32:
                    return this.$main.ScrContact$Initialize();
                case 33:
                    return ScrContact.lambda14();
                case 34:
                    return ScrContact.lambda15();
                case 35:
                    return ScrContact.lambda16();
                case 36:
                    return ScrContact.lambda17();
                case 37:
                    return ScrContact.lambda18();
                case 38:
                    return ScrContact.lambda19();
                case 39:
                    return ScrContact.lambda20();
                case 40:
                    return ScrContact.lambda21();
                case 41:
                    return ScrContact.lambda22();
                case 42:
                    return ScrContact.lambda23();
                case 43:
                    return this.$main.Label11$Click();
                case 44:
                    return ScrContact.lambda24();
                case 45:
                    return ScrContact.lambda25();
                case 46:
                    return ScrContact.lambda26();
                case 47:
                    return ScrContact.lambda27();
                case 48:
                    return ScrContact.lambda28();
                case 49:
                    return ScrContact.lambda29();
                case 50:
                    return ScrContact.lambda30();
                case 51:
                    return ScrContact.lambda31();
                case 52:
                    return ScrContact.lambda32();
                case 53:
                    return ScrContact.lambda33();
                case 54:
                    return ScrContact.lambda34();
                case 55:
                    return ScrContact.lambda35();
                case 56:
                    return ScrContact.lambda36();
                case 57:
                    return ScrContact.lambda37();
                case 58:
                    return ScrContact.lambda38();
                case 59:
                    return ScrContact.lambda39();
                case 60:
                    return ScrContact.lambda40();
                case 61:
                    return ScrContact.lambda41();
                case 62:
                    return ScrContact.lambda42();
                case 63:
                    return ScrContact.lambda43();
                case 64:
                    return ScrContact.lambda44();
                case 65:
                    return ScrContact.lambda45();
                case 66:
                    return ScrContact.lambda46();
                case 67:
                    return ScrContact.lambda47();
                case 68:
                    return this.$main.Material_Button1$Click();
                case 69:
                    return ScrContact.lambda48();
                case 70:
                    return ScrContact.lambda49();
                case 71:
                    return ScrContact.lambda50();
                case 72:
                    return ScrContact.lambda51();
                case 73:
                    return ScrContact.lambda52();
                case 74:
                    return ScrContact.lambda53();
                case 75:
                    return ScrContact.lambda54();
                case 76:
                    return ScrContact.lambda55();
                case 77:
                    return ScrContact.lambda56();
                case 78:
                    return ScrContact.lambda57();
                case 79:
                    return ScrContact.lambda58();
                case 80:
                    return ScrContact.lambda59();
                case 81:
                    return ScrContact.lambda60();
                case 82:
                    return ScrContact.lambda61();
                case 83:
                    return ScrContact.lambda62();
                case 84:
                    return ScrContact.lambda63();
                case 85:
                    return ScrContact.lambda64();
                case 86:
                    return ScrContact.lambda65();
                default:
                    return super.apply0(moduleMethod);
            }
        }

        @Override // gnu.expr.ModuleBody
        public int match0(ModuleMethod moduleMethod, CallContext callContext) {
            int i = moduleMethod.selector;
            if (i == 18) {
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            }
            if (i == 19) {
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            }
            if (i == 22) {
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            }
            if (i == 25) {
                callContext.proc = moduleMethod;
                callContext.pc = 0;
                return 0;
            }
            switch (i) {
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
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 33:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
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
                case 45:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 46:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 47:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 48:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 49:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 50:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 51:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 52:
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
                case 56:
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
                case 76:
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
                case 83:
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
                default:
                    return super.match0(moduleMethod, callContext);
            }
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            int i = moduleMethod.selector;
            if (i == 1) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 2) {
                if (!(obj instanceof ScrContact)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 3) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 5) {
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i != 7) {
                switch (i) {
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
                    case 14:
                        if (!(obj instanceof ScrContact)) {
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
            if (!(obj instanceof Symbol)) {
                return -786431;
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }

        @Override // gnu.expr.ModuleBody
        public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
            int i = moduleMethod.selector;
            if (i == 4) {
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i == 5) {
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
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
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i == 11) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i == 17) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i == 23) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i == 24) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            return super.match2(moduleMethod, obj, obj2, callContext);
        }

        @Override // gnu.expr.ModuleBody
        public int match4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4, CallContext callContext) {
            int i = moduleMethod.selector;
            if (i == 10) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
            }
            if (i != 15) {
                if (i != 16) {
                    return super.match4(moduleMethod, obj, obj2, obj3, obj4, callContext);
                }
                if (!(obj instanceof ScrContact)) {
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
            if (!(obj instanceof ScrContact)) {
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

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) throws Throwable {
            int i = moduleMethod.selector;
            if (i == 1) {
                return this.$main.getSimpleName(obj);
            }
            if (i == 2) {
                try {
                    this.$main.onCreate((Bundle) obj);
                    return Values.empty;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "onCreate", 1, obj);
                }
            }
            if (i == 3) {
                this.$main.androidLogForm(obj);
                return Values.empty;
            }
            if (i == 5) {
                try {
                    return this.$main.lookupInFormEnvironment((Symbol) obj);
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "lookup-in-form-environment", 1, obj);
                }
            }
            if (i == 7) {
                try {
                    return this.$main.isBoundInFormEnvironment((Symbol) obj) ? Boolean.TRUE : Boolean.FALSE;
                } catch (ClassCastException e3) {
                    throw new WrongType(e3, "is-bound-in-form-environment", 1, obj);
                }
            }
            switch (i) {
                case 12:
                    this.$main.addToFormDoAfterCreation(obj);
                    return Values.empty;
                case 13:
                    this.$main.sendError(obj);
                    return Values.empty;
                case 14:
                    this.$main.processException(obj);
                    return Values.empty;
                default:
                    return super.apply1(moduleMethod, obj);
            }
        }

        @Override // gnu.expr.ModuleBody
        public Object apply4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
            int i = moduleMethod.selector;
            if (i == 10) {
                this.$main.addToComponents(obj, obj2, obj3, obj4);
                return Values.empty;
            }
            if (i == 15) {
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
            if (i != 16) {
                return super.apply4(moduleMethod, obj, obj2, obj3, obj4);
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
    }

    static Object lambda3(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        runtime.setAndCoerceProperty$Ex(Lit4, Lit5, runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("^[QFN\u0013\u001f\u0006\\_ANJW\u0007]FRCQV\u000eLTC\u0018POFCGBh't\u000e\u0019-813?8\"\t3z\u0016\u0015g\f\u0017ul1,+\t5\u001f8\u0006\u001f$\u0011[.+\u0019<\u001bS9\u001f>0\rW*\u001b'5\u0011\u0013\u000b\u0002@#-$C\u0010\u0003\r\u0004", "iqxjfs"), Lit6, "deobfuscate text"), Lit7);
        SimpleSymbol simpleSymbol = Lit4;
        SimpleSymbol simpleSymbol2 = Lit8;
        SimpleSymbol simpleSymbol3 = Lit9;
        ModuleMethod moduleMethod = runtime.make$Mnyail$Mnlist;
        ModuleMethod moduleMethod2 = runtime.make$Mnyail$Mnlist;
        Object objSignalRuntimeError = obj;
        if (objSignalRuntimeError instanceof Package) {
            objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit10), " is not bound in the current context"), "Unbound Variable");
        }
        Pair pairList1 = LList.list1(runtime.callYailPrimitive(moduleMethod2, LList.list2("DML", objSignalRuntimeError), Lit11, "make a list"));
        ModuleMethod moduleMethod3 = runtime.make$Mnyail$Mnlist;
        SimpleSymbol simpleSymbol4 = Lit12;
        SimpleSymbol simpleSymbol5 = Lit13;
        Object objSignalRuntimeError2 = obj2;
        if (objSignalRuntimeError2 instanceof Package) {
            objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit14), " is not bound in the current context"), "Unbound Variable");
        }
        Object objCallYailPrimitive = runtime.callYailPrimitive(moduleMethod3, LList.list2(OSOutcomeConstants.OUTCOME_ID, runtime.callComponentMethod(simpleSymbol4, simpleSymbol5, LList.list1(objSignalRuntimeError2), Lit15)), Lit16, "make a list");
        ModuleMethod moduleMethod4 = runtime.make$Mnyail$Mnlist;
        Object objSignalRuntimeError3 = obj3;
        if (objSignalRuntimeError3 instanceof Package) {
            objSignalRuntimeError3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit17), " is not bound in the current context"), "Unbound Variable");
        }
        Object objCallYailPrimitive2 = runtime.callYailPrimitive(moduleMethod4, LList.list2("sheetname", objSignalRuntimeError3), Lit18, "make a list");
        ModuleMethod moduleMethod5 = runtime.make$Mnyail$Mnlist;
        Object objSignalRuntimeError4 = obj4;
        if (objSignalRuntimeError4 instanceof Package) {
            objSignalRuntimeError4 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit19), " is not bound in the current context"), "Unbound Variable");
        }
        LList.chain1(LList.chain4(pairList1, objCallYailPrimitive, objCallYailPrimitive2, runtime.callYailPrimitive(moduleMethod5, LList.list2("columns", objSignalRuntimeError4), Lit20, "make a list"), runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list2("values", obj5 instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit21), " is not bound in the current context"), "Unbound Variable") : obj5), Lit22, "make a list")), runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list2("condition", obj6 instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit23), " is not bound in the current context"), "Unbound Variable") : obj6), Lit24, "make a list"));
        return runtime.callComponentMethod(simpleSymbol, simpleSymbol2, LList.list1(runtime.callComponentMethod(simpleSymbol, simpleSymbol3, LList.list1(runtime.callYailPrimitive(moduleMethod, pairList1, Lit25, "make a list")), Lit26)), Lit27);
    }

    static Procedure lambda4() {
        return lambda$Fn4;
    }

    static Object lambda5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        runtime.setAndCoerceProperty$Ex(Lit4, Lit5, runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("^[QFN\u0013\u001f\u0006\\_ANJW\u0007]FRCQV\u000eLTC\u0018POFCGBh't\u000e\u0019-813?8\"\t3z\u0016\u0015g\f\u0017ul1,+\t5\u001f8\u0006\u001f$\u0011[.+\u0019<\u001bS9\u001f>0\rW*\u001b'5\u0011\u0013\u000b\u0002@#-$C\u0010\u0003\r\u0004", "iqxjfs"), Lit28, "deobfuscate text"), Lit7);
        SimpleSymbol simpleSymbol = Lit4;
        SimpleSymbol simpleSymbol2 = Lit8;
        SimpleSymbol simpleSymbol3 = Lit9;
        ModuleMethod moduleMethod = runtime.make$Mnyail$Mnlist;
        ModuleMethod moduleMethod2 = runtime.make$Mnyail$Mnlist;
        Object objSignalRuntimeError = obj;
        if (objSignalRuntimeError instanceof Package) {
            objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit10), " is not bound in the current context"), "Unbound Variable");
        }
        Pair pairList1 = LList.list1(runtime.callYailPrimitive(moduleMethod2, LList.list2("DML", objSignalRuntimeError), Lit29, "make a list"));
        ModuleMethod moduleMethod3 = runtime.make$Mnyail$Mnlist;
        SimpleSymbol simpleSymbol4 = Lit12;
        SimpleSymbol simpleSymbol5 = Lit13;
        Object objSignalRuntimeError2 = obj2;
        if (objSignalRuntimeError2 instanceof Package) {
            objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit14), " is not bound in the current context"), "Unbound Variable");
        }
        Object objCallYailPrimitive = runtime.callYailPrimitive(moduleMethod3, LList.list2(OSOutcomeConstants.OUTCOME_ID, runtime.callComponentMethod(simpleSymbol4, simpleSymbol5, LList.list1(objSignalRuntimeError2), Lit30)), Lit31, "make a list");
        ModuleMethod moduleMethod4 = runtime.make$Mnyail$Mnlist;
        Object objSignalRuntimeError3 = obj3;
        if (objSignalRuntimeError3 instanceof Package) {
            objSignalRuntimeError3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit17), " is not bound in the current context"), "Unbound Variable");
        }
        Object objCallYailPrimitive2 = runtime.callYailPrimitive(moduleMethod4, LList.list2("sheetname", objSignalRuntimeError3), Lit32, "make a list");
        ModuleMethod moduleMethod5 = runtime.make$Mnyail$Mnlist;
        Object objSignalRuntimeError4 = obj4;
        if (objSignalRuntimeError4 instanceof Package) {
            objSignalRuntimeError4 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit19), " is not bound in the current context"), "Unbound Variable");
        }
        LList.chain1(LList.chain4(pairList1, objCallYailPrimitive, objCallYailPrimitive2, runtime.callYailPrimitive(moduleMethod5, LList.list2("columns", objSignalRuntimeError4), Lit33, "make a list"), runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list2("values", obj5 instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit21), " is not bound in the current context"), "Unbound Variable") : obj5), Lit34, "make a list")), runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list2("condition", obj6 instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit23), " is not bound in the current context"), "Unbound Variable") : obj6), Lit35, "make a list"));
        return runtime.callComponentMethod(simpleSymbol, simpleSymbol2, LList.list1(runtime.callComponentMethod(simpleSymbol, simpleSymbol3, LList.list1(runtime.callYailPrimitive(moduleMethod, pairList1, Lit36, "make a list")), Lit37)), Lit38);
    }

    static Object lambda6(Object obj, Object obj2) {
        Object objCallYailPrimitive;
        Object objSignalRuntimeError;
        boolean z = obj instanceof Package;
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit40), " is not bound in the current context"), "Unbound Variable") : obj, ""), Lit41, "=") != Boolean.FALSE) {
            ModuleMethod moduleMethod = strings.string$Mnappend;
            if (obj2 instanceof Package) {
                obj2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit42), " is not bound in the current context"), "Unbound Variable");
            }
            objCallYailPrimitive = runtime.callYailPrimitive(moduleMethod, LList.list2("<big><b>&#33;&#33; </b></big> ", obj2), Lit43, "join");
            objSignalRuntimeError = Lit44;
        } else if (!z ? obj != Boolean.FALSE : runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit40), " is not bound in the current context"), "Unbound Variable") != Boolean.FALSE) {
            ModuleMethod moduleMethod2 = strings.string$Mnappend;
            if (obj2 instanceof Package) {
                obj2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit42), " is not bound in the current context"), "Unbound Variable");
            }
            objCallYailPrimitive = runtime.callYailPrimitive(moduleMethod2, LList.list2("<big><b>&#x2613;</b></big> ", obj2), Lit47, "join");
            objSignalRuntimeError = Lit48;
        } else {
            ModuleMethod moduleMethod3 = strings.string$Mnappend;
            if (obj2 instanceof Package) {
                obj2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit42), " is not bound in the current context"), "Unbound Variable");
            }
            objCallYailPrimitive = runtime.callYailPrimitive(moduleMethod3, LList.list2("<big><b>&#x2713;&#x2713; </b></big> ", obj2), Lit45, "join");
            objSignalRuntimeError = Lit46;
        }
        SimpleSymbol simpleSymbol = Lit49;
        SimpleSymbol simpleSymbol2 = Lit50;
        if (objCallYailPrimitive instanceof Package) {
            objCallYailPrimitive = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit51), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, objCallYailPrimitive, Lit7);
        SimpleSymbol simpleSymbol3 = Lit52;
        SimpleSymbol simpleSymbol4 = Lit53;
        if (objSignalRuntimeError instanceof Package) {
            objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit54), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.setAndCoerceProperty$Ex(simpleSymbol3, simpleSymbol4, objSignalRuntimeError, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit49, Lit56, runtime.callComponentMethod(Lit57, Lit58, LList.list2("LightText", Lit59), Lit60), Lit55);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit62, Lit63, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit64, Boolean.TRUE, Lit65);
        return runtime.callComponentMethod(Lit66, Lit67, LList.list2(runtime.lookupInCurrentFormEnvironment(Lit61), runtime.get$Mnproperty.apply2(Lit66, Lit68)), Lit69);
    }

    static Procedure lambda7() {
        return lambda$Fn7;
    }

    static Object lambda8(Object obj, Object obj2) {
        Object objCallYailPrimitive;
        Object objSignalRuntimeError;
        boolean z = obj instanceof Package;
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit40), " is not bound in the current context"), "Unbound Variable") : obj, ""), Lit70, "=") != Boolean.FALSE) {
            ModuleMethod moduleMethod = strings.string$Mnappend;
            if (obj2 instanceof Package) {
                obj2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit42), " is not bound in the current context"), "Unbound Variable");
            }
            objCallYailPrimitive = runtime.callYailPrimitive(moduleMethod, LList.list2("<big><b>&#33;&#33; </b></big> ", obj2), Lit71, "join");
            objSignalRuntimeError = Lit44;
        } else if (!z ? obj != Boolean.FALSE : runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit40), " is not bound in the current context"), "Unbound Variable") != Boolean.FALSE) {
            ModuleMethod moduleMethod2 = strings.string$Mnappend;
            if (obj2 instanceof Package) {
                obj2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit42), " is not bound in the current context"), "Unbound Variable");
            }
            objCallYailPrimitive = runtime.callYailPrimitive(moduleMethod2, LList.list2("<big><b>&#x2613;</b></big> ", obj2), Lit73, "join");
            objSignalRuntimeError = Lit48;
        } else {
            ModuleMethod moduleMethod3 = strings.string$Mnappend;
            if (obj2 instanceof Package) {
                obj2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit42), " is not bound in the current context"), "Unbound Variable");
            }
            objCallYailPrimitive = runtime.callYailPrimitive(moduleMethod3, LList.list2("<big><b>&#x2713;&#x2713; </b></big> ", obj2), Lit72, "join");
            objSignalRuntimeError = Lit46;
        }
        SimpleSymbol simpleSymbol = Lit49;
        SimpleSymbol simpleSymbol2 = Lit50;
        if (objCallYailPrimitive instanceof Package) {
            objCallYailPrimitive = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit51), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, objCallYailPrimitive, Lit7);
        SimpleSymbol simpleSymbol3 = Lit52;
        SimpleSymbol simpleSymbol4 = Lit53;
        if (objSignalRuntimeError instanceof Package) {
            objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit54), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.setAndCoerceProperty$Ex(simpleSymbol3, simpleSymbol4, objSignalRuntimeError, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit49, Lit56, runtime.callComponentMethod(Lit57, Lit58, LList.list2("LightText", Lit59), Lit74), Lit55);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit62, Lit63, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit64, Boolean.TRUE, Lit65);
        return runtime.callComponentMethod(Lit66, Lit67, LList.list2(runtime.lookupInCurrentFormEnvironment(Lit61), runtime.get$Mnproperty.apply2(Lit66, Lit68)), Lit75);
    }

    public Object any$NiotronMaterialTextBox$OnTextChange(Object obj, Object obj2, Object obj3) {
        Object objSanitizeComponentData = runtime.sanitizeComponentData(obj);
        runtime.sanitizeComponentData(obj2);
        runtime.sanitizeComponentData(obj3);
        runtime.setThisForm();
        if (objSanitizeComponentData instanceof Package) {
            objSanitizeComponentData = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit76), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callComponentTypeMethod(objSanitizeComponentData, Lit77, Lit78, LList.list1(Boolean.FALSE), Lit79);
    }

    static Procedure lambda10() {
        return lambda$Fn10;
    }

    static Object lambda11() {
        runtime.setAndCoerceProperty$Ex(Lit0, Lit53, runtime.callComponentMethod(Lit57, Lit58, LList.list2("Level1BG", Lit82), Lit94), Lit55);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit53, runtime.callComponentMethod(Lit57, Lit58, LList.list2("Level2BG", Lit82), Lit95), Lit55);
        runtime.setAndCoerceProperty$Ex(Lit85, Lit86, "", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit85, Lit53, runtime.callComponentMethod(Lit57, Lit58, LList.list2("Level1BG", Lit82), Lit96), Lit55);
        runtime.setAndCoerceProperty$Ex(Lit88, Lit53, runtime.callComponentMethod(Lit57, Lit58, LList.list2("Level2BG", Lit82), Lit97), Lit55);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit90, Boolean.FALSE, Lit65);
        return runtime.setAndCoerceProperty$Ex(Lit91, Lit56, runtime.callComponentMethod(Lit57, Lit58, LList.list2("LightText", Lit92), Lit98), Lit55);
    }

    static Object lambda9() {
        runtime.setAndCoerceProperty$Ex(Lit0, Lit53, runtime.callComponentMethod(Lit57, Lit58, LList.list2("Level1BG", Lit82), Lit83), Lit55);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit53, runtime.callComponentMethod(Lit57, Lit58, LList.list2("Level2BG", Lit82), Lit84), Lit55);
        runtime.setAndCoerceProperty$Ex(Lit85, Lit86, "", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit85, Lit53, runtime.callComponentMethod(Lit57, Lit58, LList.list2("Level1BG", Lit82), Lit87), Lit55);
        runtime.setAndCoerceProperty$Ex(Lit88, Lit53, runtime.callComponentMethod(Lit57, Lit58, LList.list2("Level2BG", Lit82), Lit89), Lit55);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit90, Boolean.FALSE, Lit65);
        return runtime.setAndCoerceProperty$Ex(Lit91, Lit56, runtime.callComponentMethod(Lit57, Lit58, LList.list2("LightText", Lit92), Lit93), Lit55);
    }

    static Object lambda13() {
        runtime.setAndCoerceProperty$Ex(Lit0, Lit100, Lit101, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit102, Boolean.TRUE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit103, Lit104, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit105, "vt17_2", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit106, "VirtualTrading_icon.png", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit107, Lit108, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit109, Lit110, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit111, "portrait", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit112, Boolean.FALSE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit113, Boolean.TRUE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit114, Boolean.FALSE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit115, Boolean.FALSE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit116, Boolean.FALSE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit117, "Responsive", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit118, "vt_splash.png", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit119, Lit120, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit90, Boolean.FALSE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit121, "31", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit122, "ScrContact", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit123, Boolean.FALSE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit124, Lit125, Lit55);
        return runtime.setAndCoerceProperty$Ex(Lit0, Lit126, "1.0.2", Lit7);
    }

    public Object ScrContact$Initialize() throws Throwable {
        runtime.setThisForm();
        runtime.addGlobalVarToCurrentFormEnvironment(Lit99, runtime.callYailPrimitive(runtime.get$Mnstart$Mnvalue, LList.Empty, LList.Empty, "get start value"));
        Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit81, runtime.$Stthe$Mnnull$Mnvalue$St));
        runtime.setAndCoerceProperty$Ex(Lit0, Lit127, "https://docs.google.com/drawings/d/e/2PACX-1vThGeQiRTB_L3OA_hMtQ0WCxkWJJG-hmksTeTOJ1jeKQwUQM9YzS3hh0wN-qPqVF3scFnaycEti-XEX/pub?w=1620&h=2880", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit128, Lit50, runtime.callComponentMethod(Lit57, Lit58, LList.list2("EMAIL", ""), Lit129), Lit7);
        SimpleSymbol simpleSymbol = Lit130;
        SimpleSymbol simpleSymbol2 = Lit50;
        ModuleMethod moduleMethod = strings.string$Mnappend;
        ModuleMethod moduleMethod2 = runtime.yail$Mnlist$Mnjoin$Mnwith$Mnseparator;
        ModuleMethod moduleMethod3 = runtime.make$Mnyail$Mnlist;
        Pair pairList1 = LList.list1(runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("Android Version:", runtime.callComponentMethod(Lit131, Lit132, LList.Empty, LList.Empty)), Lit133, "join"));
        LList.chain1(LList.chain1(LList.chain4(pairList1, runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("Brand:", runtime.callComponentMethod(Lit131, Lit134, LList.Empty, LList.Empty)), Lit135, "join"), runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("Model Name:", runtime.callComponentMethod(Lit131, Lit136, LList.Empty, LList.Empty)), Lit137, "join"), runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("SDK Version:", runtime.callComponentMethod(Lit131, Lit138, LList.Empty, LList.Empty)), Lit139, "join"), runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("Model Manufacture:", runtime.callComponentMethod(Lit131, Lit140, LList.Empty, LList.Empty)), Lit141, "join")), runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("Language Code:", runtime.callComponentMethod(Lit131, Lit142, LList.Empty, LList.Empty)), Lit143, "join")), runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("App Version:", runtime.callComponentMethod(Lit57, Lit58, LList.list2("Version", runtime.callYailPrimitive(strings.string$Mnappend, LList.list3(runtime.get$Mnproperty.apply2(Lit0, Lit124), " ", runtime.get$Mnproperty.apply2(Lit0, Lit126)), Lit144, "join")), Lit145)), Lit146, "join"));
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, runtime.callYailPrimitive(moduleMethod, LList.list2("<font color=gray>", runtime.callYailPrimitive(moduleMethod2, LList.list2(runtime.callYailPrimitive(moduleMethod3, pairList1, Lit147, "make a list"), "</font><br><font color=gray>"), Lit148, "join with separator")), Lit149, "join"), Lit7);
        runtime.callComponentMethod(Lit150, Lit151, LList.list2(runtime.lookupInCurrentFormEnvironment(Lit152), Lit153), Lit154);
        runtime.setAndCoerceProperty$Ex(Lit85, Lit64, Boolean.TRUE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit155, Lit64, runtime.callYailPrimitive(runtime.yail$Mnnot, LList.list1(runtime.callComponentMethod(Lit57, Lit58, LList.list2("PRO", Boolean.FALSE), Lit156)), Lit157, "not"), Lit65);
        return runtime.callComponentMethod(Lit155, Lit158, LList.list2("501783923220874_4391009294298298", FacebookBannerSize.StandardBanner), Lit159);
    }

    static Object lambda14() {
        runtime.setAndCoerceProperty$Ex(Lit163, Lit164, Lit165, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit163, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit163, Lit167, "0,0,0,0", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit163, Lit64, Boolean.FALSE, Lit65);
    }

    static Object lambda15() {
        runtime.setAndCoerceProperty$Ex(Lit163, Lit164, Lit165, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit163, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit163, Lit167, "0,0,0,0", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit163, Lit64, Boolean.FALSE, Lit65);
    }

    static Object lambda16() {
        runtime.setAndCoerceProperty$Ex(Lit85, Lit103, Lit104, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit85, Lit164, Lit170, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit85, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit85, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit85, Lit64, Boolean.FALSE, Lit65);
        return runtime.setAndCoerceProperty$Ex(Lit85, Lit171, Lit170, Lit55);
    }

    static Object lambda17() {
        runtime.setAndCoerceProperty$Ex(Lit85, Lit103, Lit104, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit85, Lit164, Lit170, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit85, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit85, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit85, Lit64, Boolean.FALSE, Lit65);
        return runtime.setAndCoerceProperty$Ex(Lit85, Lit171, Lit170, Lit55);
    }

    static Object lambda18() {
        runtime.setAndCoerceProperty$Ex(Lit88, Lit103, Lit104, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit88, Lit174, Boolean.TRUE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit88, Lit175, Lit63, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit88, Lit176, Lit177, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit88, Lit178, Lit177, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit88, Lit179, Lit63, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit88, Lit180, Lit153, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit88, Lit166, "0,0,10,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit88, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit88, Lit62, Lit177, Lit55);
        return runtime.setAndCoerceProperty$Ex(Lit88, Lit171, Lit181, Lit55);
    }

    static Object lambda19() {
        runtime.setAndCoerceProperty$Ex(Lit88, Lit103, Lit104, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit88, Lit174, Boolean.TRUE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit88, Lit175, Lit63, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit88, Lit176, Lit177, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit88, Lit178, Lit177, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit88, Lit179, Lit63, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit88, Lit180, Lit153, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit88, Lit166, "0,0,10,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit88, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit88, Lit62, Lit177, Lit55);
        return runtime.setAndCoerceProperty$Ex(Lit88, Lit171, Lit181, Lit55);
    }

    static Object lambda20() {
        runtime.setAndCoerceProperty$Ex(Lit184, Lit185, Lit125, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit184, Lit53, Lit186, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit184, Lit164, Lit187, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit184, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit184, Lit167, "0,0,0,0", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit184, Lit171, Lit170, Lit55);
    }

    static Object lambda21() {
        runtime.setAndCoerceProperty$Ex(Lit184, Lit185, Lit125, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit184, Lit53, Lit186, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit184, Lit164, Lit187, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit184, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit184, Lit167, "0,0,0,0", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit184, Lit171, Lit170, Lit55);
    }

    static Object lambda22() {
        runtime.setAndCoerceProperty$Ex(Lit190, Lit191, Lit165, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit190, Lit192, Lit193, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit190, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit190, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit190, Lit50, "arrow_back", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit190, Lit194, Lit195, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit190, Lit56, Lit196, Lit55);
        return runtime.setAndCoerceProperty$Ex(Lit190, Lit171, Lit197, Lit55);
    }

    static Object lambda23() {
        runtime.setAndCoerceProperty$Ex(Lit190, Lit191, Lit165, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit190, Lit192, Lit193, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit190, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit190, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit190, Lit50, "arrow_back", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit190, Lit194, Lit195, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit190, Lit56, Lit196, Lit55);
        return runtime.setAndCoerceProperty$Ex(Lit190, Lit171, Lit197, Lit55);
    }

    public Object Label11$Click() {
        runtime.setThisForm();
        return runtime.callYailPrimitive(runtime.close$Mnscreen, LList.Empty, LList.Empty, "close screen");
    }

    static Object lambda24() {
        runtime.setAndCoerceProperty$Ex(Lit202, Lit166, "10,10,10,10", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit202, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit202, Lit50, "Contact Developer", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit202, Lit56, Lit203, Lit55);
        return runtime.setAndCoerceProperty$Ex(Lit202, Lit171, Lit170, Lit55);
    }

    static Object lambda25() {
        runtime.setAndCoerceProperty$Ex(Lit202, Lit166, "10,10,10,10", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit202, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit202, Lit50, "Contact Developer", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit202, Lit56, Lit203, Lit55);
        return runtime.setAndCoerceProperty$Ex(Lit202, Lit171, Lit170, Lit55);
    }

    static Object lambda26() {
        runtime.setAndCoerceProperty$Ex(Lit206, Lit164, Lit177, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit206, Lit166, "0,0,0,0", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit206, Lit167, "0,0,0,0", Lit7);
    }

    static Object lambda27() {
        runtime.setAndCoerceProperty$Ex(Lit206, Lit164, Lit177, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit206, Lit166, "0,0,0,0", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit206, Lit167, "0,0,0,0", Lit7);
    }

    static Object lambda28() {
        runtime.setAndCoerceProperty$Ex(Lit209, Lit103, Lit104, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit209, Lit164, Lit170, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit209, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit209, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit209, Lit210, Boolean.FALSE, Lit65);
        return runtime.setAndCoerceProperty$Ex(Lit209, Lit171, Lit211, Lit55);
    }

    static Object lambda29() {
        runtime.setAndCoerceProperty$Ex(Lit209, Lit103, Lit104, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit209, Lit164, Lit170, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit209, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit209, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit209, Lit210, Boolean.FALSE, Lit65);
        return runtime.setAndCoerceProperty$Ex(Lit209, Lit171, Lit211, Lit55);
    }

    static Object lambda30() {
        runtime.setAndCoerceProperty$Ex(Lit214, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit214, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit214, Lit50, "Please rate the app", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit214, Lit171, Lit170, Lit55);
    }

    static Object lambda31() {
        runtime.setAndCoerceProperty$Ex(Lit214, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit214, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit214, Lit50, "Please rate the app", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit214, Lit171, Lit170, Lit55);
    }

    static Object lambda32() {
        runtime.setAndCoerceProperty$Ex(Lit152, Lit166, "0,0,10,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit152, Lit167, "0,0,0,0", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit152, Lit171, Lit170, Lit55);
    }

    static Object lambda33() {
        runtime.setAndCoerceProperty$Ex(Lit152, Lit166, "0,0,10,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit152, Lit167, "0,0,0,0", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit152, Lit171, Lit170, Lit55);
    }

    static Object lambda34() {
        runtime.setAndCoerceProperty$Ex(Lit219, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit219, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit219, Lit50, "Please use the same email you have registered this device", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit219, Lit171, Lit170, Lit55);
    }

    static Object lambda35() {
        runtime.setAndCoerceProperty$Ex(Lit219, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit219, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit219, Lit50, "Please use the same email you have registered this device", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit219, Lit171, Lit170, Lit55);
    }

    static Object lambda36() {
        runtime.setAndCoerceProperty$Ex(Lit128, Lit222, Boolean.TRUE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit128, Lit223, Boolean.FALSE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit128, Lit224, Lit225, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit128, Lit226, "Email", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit128, Lit227, Lit104, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit128, Lit56, Lit228, Lit55);
        return runtime.setAndCoerceProperty$Ex(Lit128, Lit171, Lit170, Lit55);
    }

    static Object lambda37() {
        runtime.setAndCoerceProperty$Ex(Lit128, Lit222, Boolean.TRUE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit128, Lit223, Boolean.FALSE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit128, Lit224, Lit225, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit128, Lit226, "Email", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit128, Lit227, Lit104, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit128, Lit56, Lit228, Lit55);
        return runtime.setAndCoerceProperty$Ex(Lit128, Lit171, Lit170, Lit55);
    }

    static Object lambda38() {
        runtime.setAndCoerceProperty$Ex(Lit231, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit231, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit231, Lit50, "Please describe the issue/request/feature you need the developer to look into", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit231, Lit171, Lit170, Lit55);
    }

    static Object lambda39() {
        runtime.setAndCoerceProperty$Ex(Lit231, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit231, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit231, Lit50, "Please describe the issue/request/feature you need the developer to look into", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit231, Lit171, Lit170, Lit55);
    }

    static Object lambda40() {
        runtime.setAndCoerceProperty$Ex(Lit91, Lit222, Boolean.TRUE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit91, Lit234, "Please enter your suggestion/issue/request", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit91, Lit224, Lit235, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit91, Lit164, Lit170, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit91, Lit226, "Issue / Request / Feature", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit91, Lit236, Boolean.FALSE, Lit65);
        return runtime.setAndCoerceProperty$Ex(Lit91, Lit171, Lit170, Lit55);
    }

    static Object lambda41() {
        runtime.setAndCoerceProperty$Ex(Lit91, Lit222, Boolean.TRUE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit91, Lit234, "Please enter your suggestion/issue/request", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit91, Lit224, Lit235, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit91, Lit164, Lit170, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit91, Lit226, "Issue / Request / Feature", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit91, Lit236, Boolean.FALSE, Lit65);
        return runtime.setAndCoerceProperty$Ex(Lit91, Lit171, Lit170, Lit55);
    }

    static Object lambda42() {
        runtime.setAndCoerceProperty$Ex(Lit239, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit239, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit239, Lit50, "Device Details:", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit239, Lit171, Lit170, Lit55);
    }

    static Object lambda43() {
        runtime.setAndCoerceProperty$Ex(Lit239, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit239, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit239, Lit50, "Device Details:", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit239, Lit171, Lit170, Lit55);
    }

    static Object lambda44() {
        runtime.setAndCoerceProperty$Ex(Lit130, Lit242, Boolean.TRUE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit130, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit130, Lit167, "0,0,0,0", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit130, Lit171, Lit170, Lit55);
    }

    static Object lambda45() {
        runtime.setAndCoerceProperty$Ex(Lit130, Lit242, Boolean.TRUE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit130, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit130, Lit167, "0,0,0,0", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit130, Lit171, Lit170, Lit55);
    }

    static Object lambda46() {
        runtime.setAndCoerceProperty$Ex(Lit245, Lit53, Lit246, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit245, Lit222, Boolean.TRUE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit245, Lit50, "Submit", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit245, Lit56, Lit247, Lit55);
        return runtime.setAndCoerceProperty$Ex(Lit245, Lit171, Lit170, Lit55);
    }

    static Object lambda47() {
        runtime.setAndCoerceProperty$Ex(Lit245, Lit53, Lit246, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit245, Lit222, Boolean.TRUE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit245, Lit50, "Submit", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit245, Lit56, Lit247, Lit55);
        return runtime.setAndCoerceProperty$Ex(Lit245, Lit171, Lit170, Lit55);
    }

    public Object Material_Button1$Click() throws Throwable {
        SimpleSymbol simpleSymbol;
        SimpleSymbol simpleSymbol2;
        Pair pairList1;
        PairWithPosition pairWithPosition;
        runtime.setThisForm();
        if (runtime.callYailPrimitive(Scheme.numLEq, LList.list2(runtime.get$Mnproperty.apply2(Lit150, Lit249), Lit63), Lit250, "<=") != Boolean.FALSE) {
            return Scheme.applyToArgs.apply3(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit39, runtime.$Stthe$Mnnull$Mnvalue$St), Boolean.FALSE, "Please rate the app");
        }
        if (runtime.callYailPrimitive(runtime.yail$Mnnot, LList.list1(runtime.callComponentMethod(Lit251, Lit252, LList.list1(runtime.get$Mnproperty.apply2(Lit128, Lit50)), Lit253)), Lit254, "not") != Boolean.FALSE) {
            simpleSymbol = Lit128;
            simpleSymbol2 = Lit78;
            pairList1 = LList.list1(Boolean.TRUE);
            pairWithPosition = Lit255;
        } else {
            if (runtime.callYailPrimitive(Scheme.numLEq, LList.list2(runtime.callYailPrimitive(strings.string$Mnlength, LList.list1(runtime.get$Mnproperty.apply2(Lit91, Lit50)), Lit256, PropertyTypeConstants.PROPERTY_TYPE_LENGTH), Lit257), Lit258, "<=") == Boolean.FALSE) {
                ApplyToArgs applyToArgs = Scheme.applyToArgs;
                ModuleMethod moduleMethod = runtime.yail$Mnlist$Mnjoin$Mnwith$Mnseparator;
                ModuleMethod moduleMethod2 = runtime.make$Mnyail$Mnlist;
                SimpleSymbol simpleSymbol3 = Lit261;
                Pair pairList12 = LList.list1(runtime.callComponentMethod(simpleSymbol3, Lit262, LList.list2(runtime.callComponentMethod(simpleSymbol3, Lit263, LList.Empty, LList.Empty), "MM/dd/yyyy-hh:mm:ssa"), Lit264));
                LList.chain4(pairList12, runtime.get$Mnproperty.apply2(Lit128, Lit50), runtime.callYailPrimitive(strings.string$Mnappend, LList.list3(runtime.get$Mnproperty.apply2(Lit91, Lit50), "\npro logs: ", runtime.lookupGlobalVarInCurrentFormEnvironment(Lit99, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit265, "join"), runtime.get$Mnproperty.apply2(Lit150, Lit249), runtime.callYailPrimitive(strings.string$Mnappend, LList.list3(runtime.callComponentMethod(Lit131, Lit266, LList.Empty, LList.Empty), "\n", runtime.get$Mnproperty.apply2(Lit130, Lit50)), Lit267, "join"));
                applyToArgs.applyN(new Object[]{runtime.lookupGlobalVarInCurrentFormEnvironment(Lit3, runtime.$Stthe$Mnnull$Mnvalue$St), "I", runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("i\r0\t\u00046,<c $6=Y7\u0004\u0010\u0015\u001b\n1W)!$\u001469\t\u001b\tK31 \u000f\u0006\u001a&\u001b4#*\u0005", "tlrcmskv"), Lit260, "deobfuscate text"), "contacted", "DATE|EMAIL|DESCRIPTION|RATING|DEVICE_ID", runtime.callYailPrimitive(moduleMethod, LList.list2(runtime.callYailPrimitive(moduleMethod2, pairList12, Lit268, "make a list"), "|"), Lit269, "join with separator"), "DATE"});
                Scheme.applyToArgs.apply3(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit39, runtime.$Stthe$Mnnull$Mnvalue$St), Boolean.TRUE, "Thank you for your feedback");
                return runtime.callYailPrimitive(runtime.close$Mnscreen, LList.Empty, LList.Empty, "close screen");
            }
            simpleSymbol = Lit91;
            simpleSymbol2 = Lit78;
            pairList1 = LList.list1(Boolean.TRUE);
            pairWithPosition = Lit259;
        }
        return runtime.callComponentMethod(simpleSymbol, simpleSymbol2, pairList1, pairWithPosition);
    }

    static Object lambda48() {
        runtime.setAndCoerceProperty$Ex(Lit155, Lit166, "0,0,0,0", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit155, Lit167, "0,0,0,0", Lit7);
    }

    static Object lambda49() {
        runtime.setAndCoerceProperty$Ex(Lit155, Lit166, "0,0,0,0", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit155, Lit167, "0,0,0,0", Lit7);
    }

    static Object lambda50() {
        runtime.setAndCoerceProperty$Ex(Lit61, Lit103, Lit104, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit185, Lit125, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit174, Boolean.TRUE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit175, Lit63, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit176, Lit63, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit178, Lit63, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit179, Lit63, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit180, Lit177, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit274, Boolean.FALSE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit64, Boolean.FALSE, Lit65);
        return runtime.setAndCoerceProperty$Ex(Lit61, Lit171, Lit170, Lit55);
    }

    static Object lambda51() {
        runtime.setAndCoerceProperty$Ex(Lit61, Lit103, Lit104, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit185, Lit125, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit174, Boolean.TRUE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit175, Lit63, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit176, Lit63, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit178, Lit63, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit179, Lit63, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit180, Lit177, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit274, Boolean.FALSE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit61, Lit64, Boolean.FALSE, Lit65);
        return runtime.setAndCoerceProperty$Ex(Lit61, Lit171, Lit170, Lit55);
    }

    static Object lambda52() {
        runtime.setAndCoerceProperty$Ex(Lit277, Lit103, Lit104, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit277, Lit185, Lit125, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit277, Lit164, Lit278, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit277, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit277, Lit167, "0,0,0,0", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit277, Lit171, Lit279, Lit55);
    }

    static Object lambda53() {
        runtime.setAndCoerceProperty$Ex(Lit277, Lit103, Lit104, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit277, Lit185, Lit125, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit277, Lit164, Lit278, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit277, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit277, Lit167, "0,0,0,0", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit277, Lit171, Lit279, Lit55);
    }

    static Object lambda54() {
        runtime.setAndCoerceProperty$Ex(Lit52, Lit164, Lit170, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit52, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit52, Lit167, "0,0,0,0", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit52, Lit171, Lit282, Lit55);
    }

    static Object lambda55() {
        runtime.setAndCoerceProperty$Ex(Lit52, Lit164, Lit170, Lit55);
        runtime.setAndCoerceProperty$Ex(Lit52, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit52, Lit167, "0,0,0,0", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit52, Lit171, Lit282, Lit55);
    }

    static Object lambda56() {
        runtime.setAndCoerceProperty$Ex(Lit285, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit285, Lit167, "0,0,0,0", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit285, Lit171, Lit282, Lit55);
    }

    static Object lambda57() {
        runtime.setAndCoerceProperty$Ex(Lit285, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit285, Lit167, "0,0,0,0", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit285, Lit171, Lit282, Lit55);
    }

    static Object lambda58() {
        runtime.setAndCoerceProperty$Ex(Lit49, Lit242, Boolean.TRUE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit49, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit49, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit49, Lit50, "Text for Label19", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit49, Lit171, Lit170, Lit55);
    }

    static Object lambda59() {
        runtime.setAndCoerceProperty$Ex(Lit49, Lit242, Boolean.TRUE, Lit65);
        runtime.setAndCoerceProperty$Ex(Lit49, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit49, Lit167, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit49, Lit50, "Text for Label19", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit49, Lit171, Lit170, Lit55);
    }

    static Object lambda60() {
        runtime.setAndCoerceProperty$Ex(Lit290, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit290, Lit167, "0,0,0,0", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit290, Lit171, Lit282, Lit55);
    }

    static Object lambda61() {
        runtime.setAndCoerceProperty$Ex(Lit290, Lit166, "0,0,0,0", Lit7);
        runtime.setAndCoerceProperty$Ex(Lit290, Lit167, "0,0,0,0", Lit7);
        return runtime.setAndCoerceProperty$Ex(Lit290, Lit171, Lit282, Lit55);
    }

    static Object lambda62() {
        return runtime.setAndCoerceProperty$Ex(Lit57, Lit295, "TinyDBLogin", Lit7);
    }

    static Object lambda63() {
        return runtime.setAndCoerceProperty$Ex(Lit57, Lit295, "TinyDBLogin", Lit7);
    }

    static Object lambda64() {
        return runtime.setAndCoerceProperty$Ex(Lit261, Lit304, Boolean.FALSE, Lit65);
    }

    static Object lambda65() {
        return runtime.setAndCoerceProperty$Ex(Lit261, Lit304, Boolean.FALSE, Lit65);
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
        ScrContact = this;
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
