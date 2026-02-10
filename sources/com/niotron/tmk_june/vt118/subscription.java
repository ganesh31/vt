package com.niotron.tmk_june.vt118;

import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.fragment.app.FragmentTransaction;
import cn.kevinkun.RegEx;
import com.dreamers.AlphaDialog.AlphaDialog;
import com.google.android.gms.common.util.GmsVersion;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.ActivityStarter;
import com.google.appinventor.components.runtime.AppInventorCompatActivity;
import com.google.appinventor.components.runtime.Button;
import com.google.appinventor.components.runtime.Clock;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.DevsTool;
import com.google.appinventor.components.runtime.EventDispatcher;
import com.google.appinventor.components.runtime.Form;
import com.google.appinventor.components.runtime.HandlesEventDispatching;
import com.google.appinventor.components.runtime.HorizontalArrangement;
import com.google.appinventor.components.runtime.Image;
import com.google.appinventor.components.runtime.Label;
import com.google.appinventor.components.runtime.NiotronCardView;
import com.google.appinventor.components.runtime.NiotronCustomDialog;
import com.google.appinventor.components.runtime.NiotronDeviceInfo;
import com.google.appinventor.components.runtime.NiotronMaterialButton;
import com.google.appinventor.components.runtime.NiotronSecurity;
import com.google.appinventor.components.runtime.Notifier;
import com.google.appinventor.components.runtime.Spacer;
import com.google.appinventor.components.runtime.TinyDB;
import com.google.appinventor.components.runtime.VerticalArrangement;
import com.google.appinventor.components.runtime.VerticalScrollArrangement;
import com.google.appinventor.components.runtime.Web;
import com.google.appinventor.components.runtime.WebViewer;
import com.google.appinventor.components.runtime.errors.PermissionException;
import com.google.appinventor.components.runtime.errors.StopBlocksExecution;
import com.google.appinventor.components.runtime.errors.YailRuntimeError;
import com.google.appinventor.components.runtime.util.RetValManager;
import com.google.appinventor.components.runtime.util.RuntimeErrorAlert;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.ServiceStarter;
import com.google.youngandroid.runtime;
import com.onesignal.outcomes.OSOutcomeConstants;
import com.yusufcihan.DynamicComponents.DynamicComponents;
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
import xyz.logicaldevz.Rating.Rating;

/* compiled from: subscription.yail */
/* loaded from: classes2.dex */
public class subscription extends Form implements Runnable {
    static final SimpleSymbol Lit0;
    static final SimpleSymbol Lit1;
    static final SimpleSymbol Lit10;
    static final PairWithPosition Lit100;
    static final PairWithPosition Lit101;
    static final PairWithPosition Lit102;
    static final PairWithPosition Lit103;
    static final PairWithPosition Lit104;
    static final PairWithPosition Lit105;
    static final PairWithPosition Lit106;
    static final PairWithPosition Lit107;
    static final PairWithPosition Lit108;
    static final SimpleSymbol Lit109;
    static final PairWithPosition Lit11;
    static final SimpleSymbol Lit110;
    static final SimpleSymbol Lit111;
    static final SimpleSymbol Lit112;
    static final IntNum Lit113;
    static final PairWithPosition Lit114;
    static final SimpleSymbol Lit115;
    static final SimpleSymbol Lit116;
    static final PairWithPosition Lit117;
    static final SimpleSymbol Lit118;
    static final PairWithPosition Lit119;
    static final PairWithPosition Lit12;
    static final PairWithPosition Lit120;
    static final PairWithPosition Lit121;
    static final PairWithPosition Lit122;
    static final SimpleSymbol Lit123;
    static final SimpleSymbol Lit124;
    static final SimpleSymbol Lit125;
    static final SimpleSymbol Lit126;
    static final SimpleSymbol Lit127;
    static final SimpleSymbol Lit128;
    static final PairWithPosition Lit129;
    static final PairWithPosition Lit13;
    static final SimpleSymbol Lit130;
    static final SimpleSymbol Lit131;
    static final PairWithPosition Lit132;
    static final PairWithPosition Lit133;
    static final PairWithPosition Lit134;
    static final PairWithPosition Lit135;
    static final PairWithPosition Lit136;
    static final SimpleSymbol Lit137;
    static final SimpleSymbol Lit138;
    static final SimpleSymbol Lit139;
    static final PairWithPosition Lit14;
    static final PairWithPosition Lit140;
    static final SimpleSymbol Lit141;
    static final IntNum Lit142;
    static final PairWithPosition Lit143;
    static final SimpleSymbol Lit144;
    static final IntNum Lit145;
    static final PairWithPosition Lit146;
    static final SimpleSymbol Lit147;
    static final SimpleSymbol Lit148;
    static final SimpleSymbol Lit149;
    static final PairWithPosition Lit15;
    static final PairWithPosition Lit150;
    static final PairWithPosition Lit151;
    static final PairWithPosition Lit152;
    static final PairWithPosition Lit153;
    static final PairWithPosition Lit154;
    static final PairWithPosition Lit155;
    static final PairWithPosition Lit156;
    static final PairWithPosition Lit157;
    static final PairWithPosition Lit158;
    static final SimpleSymbol Lit159;
    static final PairWithPosition Lit16;
    static final SimpleSymbol Lit160;
    static final PairWithPosition Lit161;
    static final PairWithPosition Lit162;
    static final PairWithPosition Lit163;
    static final PairWithPosition Lit164;
    static final PairWithPosition Lit165;
    static final PairWithPosition Lit166;
    static final SimpleSymbol Lit167;
    static final SimpleSymbol Lit168;
    static final SimpleSymbol Lit169;
    static final PairWithPosition Lit17;
    static final PairWithPosition Lit170;
    static final SimpleSymbol Lit171;
    static final IntNum Lit172;
    static final SimpleSymbol Lit173;
    static final SimpleSymbol Lit174;
    static final PairWithPosition Lit175;
    static final SimpleSymbol Lit176;
    static final PairWithPosition Lit177;
    static final SimpleSymbol Lit178;
    static final PairWithPosition Lit179;
    static final PairWithPosition Lit18;
    static final IntNum Lit180;
    static final SimpleSymbol Lit181;
    static final PairWithPosition Lit182;
    static final PairWithPosition Lit183;
    static final SimpleSymbol Lit184;
    static final PairWithPosition Lit185;
    static final PairWithPosition Lit186;
    static final PairWithPosition Lit187;
    static final PairWithPosition Lit188;
    static final PairWithPosition Lit189;
    static final PairWithPosition Lit19;
    static final PairWithPosition Lit190;
    static final PairWithPosition Lit191;
    static final PairWithPosition Lit192;
    static final PairWithPosition Lit193;
    static final PairWithPosition Lit194;
    static final SimpleSymbol Lit195;
    static final PairWithPosition Lit196;
    static final PairWithPosition Lit197;
    static final PairWithPosition Lit198;
    static final PairWithPosition Lit199;
    static final SimpleSymbol Lit2;
    static final PairWithPosition Lit20;
    static final PairWithPosition Lit200;
    static final PairWithPosition Lit201;
    static final PairWithPosition Lit202;
    static final PairWithPosition Lit203;
    static final PairWithPosition Lit204;
    static final PairWithPosition Lit205;
    static final PairWithPosition Lit206;
    static final PairWithPosition Lit207;
    static final PairWithPosition Lit208;
    static final PairWithPosition Lit209;
    static final PairWithPosition Lit21;
    static final PairWithPosition Lit210;
    static final PairWithPosition Lit211;
    static final SimpleSymbol Lit212;
    static final SimpleSymbol Lit213;
    static final PairWithPosition Lit214;
    static final SimpleSymbol Lit215;
    static final SimpleSymbol Lit216;
    static final SimpleSymbol Lit217;
    static final PairWithPosition Lit218;
    static final SimpleSymbol Lit219;
    static final PairWithPosition Lit22;
    static final SimpleSymbol Lit220;
    static final PairWithPosition Lit221;
    static final PairWithPosition Lit222;
    static final SimpleSymbol Lit223;
    static final PairWithPosition Lit224;
    static final SimpleSymbol Lit225;
    static final PairWithPosition Lit226;
    static final SimpleSymbol Lit227;
    static final PairWithPosition Lit228;
    static final SimpleSymbol Lit229;
    static final PairWithPosition Lit23;
    static final PairWithPosition Lit230;
    static final PairWithPosition Lit231;
    static final PairWithPosition Lit232;
    static final PairWithPosition Lit233;
    static final PairWithPosition Lit234;
    static final PairWithPosition Lit235;
    static final PairWithPosition Lit236;
    static final PairWithPosition Lit237;
    static final PairWithPosition Lit238;
    static final PairWithPosition Lit239;
    static final PairWithPosition Lit24;
    static final PairWithPosition Lit240;
    static final PairWithPosition Lit241;
    static final PairWithPosition Lit242;
    static final PairWithPosition Lit243;
    static final PairWithPosition Lit244;
    static final SimpleSymbol Lit245;
    static final SimpleSymbol Lit246;
    static final IntNum Lit247;
    static final SimpleSymbol Lit248;
    static final SimpleSymbol Lit249;
    static final PairWithPosition Lit25;
    static final SimpleSymbol Lit250;
    static final IntNum Lit251;
    static final SimpleSymbol Lit252;
    static final SimpleSymbol Lit253;
    static final SimpleSymbol Lit254;
    static final IntNum Lit255;
    static final SimpleSymbol Lit256;
    static final IntNum Lit257;
    static final SimpleSymbol Lit258;
    static final SimpleSymbol Lit259;
    static final PairWithPosition Lit26;
    static final SimpleSymbol Lit260;
    static final SimpleSymbol Lit261;
    static final SimpleSymbol Lit262;
    static final SimpleSymbol Lit263;
    static final SimpleSymbol Lit264;
    static final SimpleSymbol Lit265;
    static final SimpleSymbol Lit266;
    static final IntNum Lit267;
    static final SimpleSymbol Lit268;
    static final SimpleSymbol Lit269;
    static final PairWithPosition Lit27;
    static final SimpleSymbol Lit270;
    static final SimpleSymbol Lit271;
    static final SimpleSymbol Lit272;
    static final IntNum Lit273;
    static final SimpleSymbol Lit274;
    static final SimpleSymbol Lit275;
    static final PairWithPosition Lit276;
    static final PairWithPosition Lit277;
    static final SimpleSymbol Lit278;
    static final SimpleSymbol Lit279;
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
    static final SimpleSymbol Lit289;
    static final PairWithPosition Lit29;
    static final FString Lit290;
    static final FString Lit291;
    static final IntNum Lit292;
    static final SimpleSymbol Lit293;
    static final FString Lit294;
    static final FString Lit295;
    static final SimpleSymbol Lit296;
    static final SimpleSymbol Lit297;
    static final IntNum Lit298;
    static final SimpleSymbol Lit299;
    static final SimpleSymbol Lit3;
    static final PairWithPosition Lit30;
    static final IntNum Lit300;
    static final SimpleSymbol Lit301;
    static final SimpleSymbol Lit302;
    static final SimpleSymbol Lit303;
    static final IntNum Lit304;
    static final SimpleSymbol Lit305;
    static final IntNum Lit306;
    static final FString Lit307;
    static final FString Lit308;
    static final SimpleSymbol Lit309;
    static final PairWithPosition Lit31;
    static final SimpleSymbol Lit310;
    static final IntNum Lit311;
    static final IntNum Lit312;
    static final IntNum Lit313;
    static final FString Lit314;
    static final FString Lit315;
    static final SimpleSymbol Lit316;
    static final IntNum Lit317;
    static final SimpleSymbol Lit318;
    static final IntNum Lit319;
    static final PairWithPosition Lit32;
    static final IntNum Lit320;
    static final FString Lit321;
    static final SimpleSymbol Lit322;
    static final SimpleSymbol Lit323;
    static final FString Lit324;
    static final SimpleSymbol Lit325;
    static final SimpleSymbol Lit326;
    static final IntNum Lit327;
    static final FString Lit328;
    static final FString Lit329;
    static final PairWithPosition Lit33;
    static final SimpleSymbol Lit330;
    static final SimpleSymbol Lit331;
    static final FString Lit332;
    static final FString Lit333;
    static final SimpleSymbol Lit334;
    static final SimpleSymbol Lit335;
    static final SimpleSymbol Lit336;
    static final IntNum Lit337;
    static final FString Lit338;
    static final FString Lit339;
    static final PairWithPosition Lit34;
    static final SimpleSymbol Lit340;
    static final FString Lit341;
    static final FString Lit342;
    static final FString Lit343;
    static final FString Lit344;
    static final IntNum Lit345;
    static final IntNum Lit346;
    static final FString Lit347;
    static final FString Lit348;
    static final IntNum Lit349;
    static final PairWithPosition Lit35;
    static final IntNum Lit350;
    static final FString Lit351;
    static final FString Lit352;
    static final SimpleSymbol Lit353;
    static final IntNum Lit354;
    static final IntNum Lit355;
    static final IntNum Lit356;
    static final FString Lit357;
    static final SimpleSymbol Lit358;
    static final SimpleSymbol Lit359;
    static final PairWithPosition Lit36;
    static final SimpleSymbol Lit360;
    static final SimpleSymbol Lit361;
    static final PairWithPosition Lit362;
    static final PairWithPosition Lit363;
    static final SimpleSymbol Lit364;
    static final PairWithPosition Lit365;
    static final PairWithPosition Lit366;
    static final SimpleSymbol Lit367;
    static final PairWithPosition Lit368;
    static final PairWithPosition Lit369;
    static final PairWithPosition Lit37;
    static final PairWithPosition Lit370;
    static final SimpleSymbol Lit371;
    static final SimpleSymbol Lit372;
    static final SimpleSymbol Lit373;
    static final SimpleSymbol Lit374;
    static final PairWithPosition Lit375;
    static final SimpleSymbol Lit376;
    static final SimpleSymbol Lit377;
    static final FString Lit378;
    static final SimpleSymbol Lit379;
    static final PairWithPosition Lit38;
    static final FString Lit380;
    static final FString Lit381;
    static final IntNum Lit382;
    static final FString Lit383;
    static final FString Lit384;
    static final SimpleSymbol Lit385;
    static final FString Lit386;
    static final FString Lit387;
    static final SimpleSymbol Lit388;
    static final FString Lit389;
    static final PairWithPosition Lit39;
    static final FString Lit390;
    static final FString Lit391;
    static final FString Lit392;
    static final FString Lit393;
    static final FString Lit394;
    static final SimpleSymbol Lit395;
    static final IntNum Lit396;
    static final IntNum Lit397;
    static final FString Lit398;
    static final SimpleSymbol Lit399;
    static final SimpleSymbol Lit4;
    static final PairWithPosition Lit40;
    static final SimpleSymbol Lit400;
    static final PairWithPosition Lit401;
    static final PairWithPosition Lit402;
    static final SimpleSymbol Lit403;
    static final PairWithPosition Lit404;
    static final PairWithPosition Lit405;
    static final PairWithPosition Lit406;
    static final PairWithPosition Lit407;
    static final PairWithPosition Lit408;
    static final PairWithPosition Lit409;
    static final PairWithPosition Lit41;
    static final SimpleSymbol Lit410;
    static final FString Lit411;
    static final SimpleSymbol Lit412;
    static final FString Lit413;
    static final SimpleSymbol Lit414;
    static final PairWithPosition Lit415;
    static final SimpleSymbol Lit416;
    static final SimpleSymbol Lit417;
    static final FString Lit418;
    static final SimpleSymbol Lit419;
    static final PairWithPosition Lit42;
    static final IntNum Lit420;
    static final SimpleSymbol Lit421;
    static final IntNum Lit422;
    static final IntNum Lit423;
    static final FString Lit424;
    static final SimpleSymbol Lit425;
    static final SimpleSymbol Lit426;
    static final FString Lit427;
    static final SimpleSymbol Lit428;
    static final SimpleSymbol Lit429;
    static final PairWithPosition Lit43;
    static final FString Lit430;
    static final FString Lit431;
    static final SimpleSymbol Lit432;
    static final IntNum Lit433;
    static final IntNum Lit434;
    static final FString Lit435;
    static final FString Lit436;
    static final SimpleSymbol Lit437;
    static final IntNum Lit438;
    static final FString Lit439;
    static final PairWithPosition Lit44;
    static final FString Lit440;
    static final SimpleSymbol Lit441;
    static final FString Lit442;
    static final FString Lit443;
    static final SimpleSymbol Lit444;
    static final SimpleSymbol Lit445;
    static final FString Lit446;
    static final FString Lit447;
    static final SimpleSymbol Lit448;
    static final FString Lit449;
    static final PairWithPosition Lit45;
    static final FString Lit450;
    static final SimpleSymbol Lit451;
    static final FString Lit452;
    static final FString Lit453;
    static final SimpleSymbol Lit454;
    static final FString Lit455;
    static final FString Lit456;
    static final SimpleSymbol Lit457;
    static final FString Lit458;
    static final FString Lit459;
    static final PairWithPosition Lit46;
    static final SimpleSymbol Lit460;
    static final FString Lit461;
    static final FString Lit462;
    static final SimpleSymbol Lit463;
    static final IntNum Lit464;
    static final FString Lit465;
    static final SimpleSymbol Lit466;
    static final SimpleSymbol Lit467;
    static final FString Lit468;
    static final FString Lit469;
    static final PairWithPosition Lit47;
    static final FString Lit470;
    static final FString Lit471;
    static final FString Lit472;
    static final FString Lit473;
    static final FString Lit474;
    static final SimpleSymbol Lit475;
    static final FString Lit476;
    static final FString Lit477;
    static final SimpleSymbol Lit478;
    static final FString Lit479;
    static final PairWithPosition Lit48;
    static final FString Lit480;
    static final FString Lit481;
    static final FString Lit482;
    static final SimpleSymbol Lit483;
    static final FString Lit484;
    static final SimpleSymbol Lit485;
    static final PairWithPosition Lit486;
    static final SimpleSymbol Lit487;
    static final PairWithPosition Lit488;
    static final PairWithPosition Lit489;
    static final PairWithPosition Lit49;
    static final PairWithPosition Lit490;
    static final PairWithPosition Lit491;
    static final PairWithPosition Lit492;
    static final PairWithPosition Lit493;
    static final SimpleSymbol Lit494;
    static final SimpleSymbol Lit495;
    static final PairWithPosition Lit496;
    static final PairWithPosition Lit497;
    static final PairWithPosition Lit498;
    static final PairWithPosition Lit499;
    static final SimpleSymbol Lit5;
    static final PairWithPosition Lit50;
    static final SimpleSymbol Lit500;
    static final SimpleSymbol Lit501;
    static final PairWithPosition Lit502;
    static final SimpleSymbol Lit503;
    static final PairWithPosition Lit504;
    static final PairWithPosition Lit51;
    static final PairWithPosition Lit52;
    static final PairWithPosition Lit53;
    static final PairWithPosition Lit54;
    static final PairWithPosition Lit55;
    static final PairWithPosition Lit56;
    static final PairWithPosition Lit57;
    static final PairWithPosition Lit58;
    static final PairWithPosition Lit59;
    static final IntNum Lit6;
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
    static final IntNum Lit7;
    static final PairWithPosition Lit70;
    static final PairWithPosition Lit71;
    static final PairWithPosition Lit72;
    static final PairWithPosition Lit73;
    static final PairWithPosition Lit74;
    static final PairWithPosition Lit75;
    static final PairWithPosition Lit76;
    static final PairWithPosition Lit77;
    static final PairWithPosition Lit78;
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
    static final PairWithPosition Lit9;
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
    static final ModuleMethod lambda$Fn18 = null;
    static final ModuleMethod lambda$Fn19 = null;
    static final ModuleMethod lambda$Fn2 = null;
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
    static final ModuleMethod lambda$Fn65 = null;
    static final ModuleMethod lambda$Fn66 = null;
    static final ModuleMethod lambda$Fn67 = null;
    static final ModuleMethod lambda$Fn68 = null;
    static final ModuleMethod lambda$Fn69 = null;
    static final ModuleMethod lambda$Fn7 = null;
    static final ModuleMethod lambda$Fn70 = null;
    static final ModuleMethod lambda$Fn71 = null;
    static final ModuleMethod lambda$Fn72 = null;
    static final ModuleMethod lambda$Fn73 = null;
    static final ModuleMethod lambda$Fn74 = null;
    static final ModuleMethod lambda$Fn75 = null;
    static final ModuleMethod lambda$Fn76 = null;
    static final ModuleMethod lambda$Fn77 = null;
    static final ModuleMethod lambda$Fn78 = null;
    static final ModuleMethod lambda$Fn79 = null;
    static final ModuleMethod lambda$Fn8 = null;
    static final ModuleMethod lambda$Fn80 = null;
    static final ModuleMethod lambda$Fn81 = null;
    static final ModuleMethod lambda$Fn82 = null;
    static final ModuleMethod lambda$Fn83 = null;
    static final ModuleMethod lambda$Fn84 = null;
    static final ModuleMethod lambda$Fn85 = null;
    static final ModuleMethod lambda$Fn86 = null;
    static final ModuleMethod lambda$Fn87 = null;
    static final ModuleMethod lambda$Fn88 = null;
    static final ModuleMethod lambda$Fn9 = null;
    static final ModuleMethod proc$Fn16 = null;
    static final ModuleMethod proc$Fn20 = null;
    public static subscription subscription;
    public Boolean $Stdebug$Mnform$St;
    public final ModuleMethod $define;
    public ActivityStarter Activity_Starter1;
    public final ModuleMethod Activity_Starter1$AfterActivity;
    public AlphaDialog AlphaDialog1;
    public Button Button2;
    public final ModuleMethod Button2$Click;
    public NiotronCardView Card_View3;
    public Clock Clock1;
    public final ModuleMethod Clock1$Timer;
    public NiotronCustomDialog Custom_Alert_Dialog1;
    public final ModuleMethod Custom_Alert_Dialog1$ConfirmButtonClick;
    public NiotronDeviceInfo Device_Info1;
    public DevsTool DevsTool1;
    public DynamicComponents DynamicComponents1;
    public HorizontalArrangement Horizontal_Arrangement23;
    public HorizontalArrangement Horizontal_Arrangement24;
    public HorizontalArrangement Horizontal_Arrangement26;
    public HorizontalArrangement Horizontal_Arrangement6;
    public Image Image1;
    public Label Label11;
    public final ModuleMethod Label11$Click;
    public Label Label12;
    public Label Label38;
    public Label Label39;
    public Label Label43;
    public Notifier Notifier1;
    public Rating Rating1;
    public RegEx RegEx1;
    public NiotronSecurity Security1;
    public Spacer Spacer1;
    public Spacer Spacer19;
    public Spacer Spacer2;
    public Spacer Spacer20;
    public TinyDB TinyDBLogin;
    public VerticalArrangement Vertical_Arrangement1;
    public VerticalArrangement Vertical_Arrangement2;
    public VerticalArrangement Vertical_Arrangement3;
    public VerticalArrangement Vertical_Arrangement5;
    public VerticalScrollArrangement Vertical_Scroll_Arrangement1;
    public Web Web1;
    public WebViewer Web_View1;
    public final ModuleMethod Web_View1$PageLoaded;
    public final ModuleMethod add$Mnto$Mncomponents;
    public final ModuleMethod add$Mnto$Mnevents;
    public final ModuleMethod add$Mnto$Mnform$Mndo$Mnafter$Mncreation;
    public final ModuleMethod add$Mnto$Mnform$Mnenvironment;
    public final ModuleMethod add$Mnto$Mnglobal$Mnvar$Mnenvironment;
    public final ModuleMethod add$Mnto$Mnglobal$Mnvars;
    public final ModuleMethod android$Mnlog$Mnform;
    public Button btnUpgrade;
    public final ModuleMethod btnUpgrade$Click;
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
    public final ModuleMethod is$Mnbound$Mnin$Mnform$Mnenvironment;
    public Label lTitle_copy;
    public final ModuleMethod lookup$Mnhandler;
    public final ModuleMethod lookup$Mnin$Mnform$Mnenvironment;
    public NiotronMaterialButton mbtnCancel;
    public final ModuleMethod mbtnCancel$Click;
    public final ModuleMethod onCreate;
    public final ModuleMethod process$Mnexception;
    public final ModuleMethod send$Mnerror;
    public final ModuleMethod subscription$ErrorOccurred;
    public final ModuleMethod subscription$Initialize;
    public VerticalArrangement vaMain;
    public VerticalArrangement vaWeb;
    static final SimpleSymbol Lit529 = (SimpleSymbol) new SimpleSymbol("pair").readResolve();
    static final SimpleSymbol Lit528 = (SimpleSymbol) new SimpleSymbol("component").readResolve();
    static final SimpleSymbol Lit527 = (SimpleSymbol) new SimpleSymbol("list").readResolve();
    static final SimpleSymbol Lit526 = (SimpleSymbol) new SimpleSymbol("key").readResolve();
    static final SimpleSymbol Lit525 = (SimpleSymbol) new SimpleSymbol("any").readResolve();
    static final SimpleSymbol Lit524 = (SimpleSymbol) new SimpleSymbol("lookup-handler").readResolve();
    static final SimpleSymbol Lit523 = (SimpleSymbol) new SimpleSymbol("dispatchGenericEvent").readResolve();
    static final SimpleSymbol Lit522 = (SimpleSymbol) new SimpleSymbol("dispatchEvent").readResolve();
    static final SimpleSymbol Lit521 = (SimpleSymbol) new SimpleSymbol("send-error").readResolve();
    static final SimpleSymbol Lit520 = (SimpleSymbol) new SimpleSymbol("add-to-form-do-after-creation").readResolve();
    static final SimpleSymbol Lit519 = (SimpleSymbol) new SimpleSymbol("add-to-global-vars").readResolve();
    static final SimpleSymbol Lit518 = (SimpleSymbol) new SimpleSymbol("add-to-components").readResolve();
    static final SimpleSymbol Lit517 = (SimpleSymbol) new SimpleSymbol("add-to-events").readResolve();
    static final SimpleSymbol Lit516 = (SimpleSymbol) new SimpleSymbol("add-to-global-var-environment").readResolve();
    static final SimpleSymbol Lit515 = (SimpleSymbol) new SimpleSymbol("is-bound-in-form-environment").readResolve();
    static final SimpleSymbol Lit514 = (SimpleSymbol) new SimpleSymbol("lookup-in-form-environment").readResolve();
    static final SimpleSymbol Lit513 = (SimpleSymbol) new SimpleSymbol("add-to-form-environment").readResolve();
    static final SimpleSymbol Lit512 = (SimpleSymbol) new SimpleSymbol("android-log-form").readResolve();
    static final SimpleSymbol Lit511 = (SimpleSymbol) new SimpleSymbol("get-simple-name").readResolve();
    static final SimpleSymbol Lit510 = (SimpleSymbol) new SimpleSymbol("ConfirmButtonClick").readResolve();
    static final SimpleSymbol Lit509 = (SimpleSymbol) new SimpleSymbol("Custom_Alert_Dialog1$ConfirmButtonClick").readResolve();
    static final FString Lit508 = new FString("com.google.appinventor.components.runtime.NiotronCustomDialog");
    static final FString Lit507 = new FString("com.google.appinventor.components.runtime.NiotronCustomDialog");
    static final SimpleSymbol Lit506 = (SimpleSymbol) new SimpleSymbol("AfterActivity").readResolve();
    static final SimpleSymbol Lit505 = (SimpleSymbol) new SimpleSymbol("Activity_Starter1$AfterActivity").readResolve();

    static {
        SimpleSymbol simpleSymbol = (SimpleSymbol) new SimpleSymbol(PropertyTypeConstants.PROPERTY_TYPE_TEXT).readResolve();
        Lit149 = simpleSymbol;
        SimpleSymbol simpleSymbol2 = (SimpleSymbol) new SimpleSymbol("boolean").readResolve();
        Lit249 = simpleSymbol2;
        Lit504 = PairWithPosition.make(simpleSymbol, PairWithPosition.make(simpleSymbol, PairWithPosition.make(simpleSymbol2, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295778), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295773), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295767);
        Lit503 = (SimpleSymbol) new SimpleSymbol("ShowErrorDialog").readResolve();
        SimpleSymbol simpleSymbol3 = Lit149;
        Lit502 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, PairWithPosition.make(Lit249, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295587), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295582), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295577), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295571);
        Lit501 = (SimpleSymbol) new SimpleSymbol("ShowSuccessDialog").readResolve();
        Lit500 = (SimpleSymbol) new SimpleSymbol("Custom_Alert_Dialog1").readResolve();
        Lit499 = PairWithPosition.make(Lit527, PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295366), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295360);
        SimpleSymbol simpleSymbol4 = Lit525;
        Lit498 = PairWithPosition.make(simpleSymbol4, PairWithPosition.make(simpleSymbol4, PairWithPosition.make(simpleSymbol4, PairWithPosition.make(simpleSymbol4, PairWithPosition.make(simpleSymbol4, PairWithPosition.make(simpleSymbol4, PairWithPosition.make(simpleSymbol4, PairWithPosition.make(simpleSymbol4, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295333), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295329), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295325), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295321), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295317), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295313), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295309), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295304);
        SimpleSymbol simpleSymbol5 = Lit526;
        SimpleSymbol simpleSymbol6 = Lit525;
        Lit497 = PairWithPosition.make(simpleSymbol5, PairWithPosition.make(simpleSymbol6, PairWithPosition.make(simpleSymbol6, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295271), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295267), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295262);
        Lit496 = PairWithPosition.make((SimpleSymbol) new SimpleSymbol("InstantInTime").readResolve(), PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295152), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2295137);
        Lit495 = (SimpleSymbol) new SimpleSymbol("Now").readResolve();
        Lit494 = (SimpleSymbol) new SimpleSymbol("FormatDateTime").readResolve();
        Lit493 = PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2294960), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2294954);
        SimpleSymbol simpleSymbol7 = Lit526;
        SimpleSymbol simpleSymbol8 = Lit525;
        Lit492 = PairWithPosition.make(simpleSymbol7, PairWithPosition.make(simpleSymbol8, PairWithPosition.make(simpleSymbol8, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2294847), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2294843), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2294838);
        Lit491 = PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2294728), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2294722);
        SimpleSymbol simpleSymbol9 = Lit149;
        Lit490 = PairWithPosition.make(simpleSymbol9, PairWithPosition.make(simpleSymbol9, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2294401), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2294395);
        SimpleSymbol simpleSymbol10 = Lit525;
        Lit489 = PairWithPosition.make(simpleSymbol10, PairWithPosition.make(simpleSymbol10, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2294136), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2294131);
        SimpleSymbol simpleSymbol11 = Lit526;
        SimpleSymbol simpleSymbol12 = Lit525;
        Lit488 = PairWithPosition.make(simpleSymbol11, PairWithPosition.make(simpleSymbol12, PairWithPosition.make(simpleSymbol12, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2294092), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2294088), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2294083);
        Lit487 = (SimpleSymbol) new SimpleSymbol("$response").readResolve();
        Lit486 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 2293908);
        Lit485 = (SimpleSymbol) new SimpleSymbol("$result").readResolve();
        Lit484 = new FString("com.google.appinventor.components.runtime.ActivityStarter");
        Lit483 = (SimpleSymbol) new SimpleSymbol("Activity_Starter1").readResolve();
        Lit482 = new FString("com.google.appinventor.components.runtime.ActivityStarter");
        Lit481 = new FString("com.dreamers.AlphaDialog.AlphaDialog");
        Lit480 = new FString("com.dreamers.AlphaDialog.AlphaDialog");
        Lit479 = new FString("com.google.appinventor.components.runtime.Notifier");
        Lit478 = (SimpleSymbol) new SimpleSymbol("Notifier1").readResolve();
        Lit477 = new FString("com.google.appinventor.components.runtime.Notifier");
        Lit476 = new FString("com.google.appinventor.components.runtime.DevsTool");
        Lit475 = (SimpleSymbol) new SimpleSymbol("ShowToast").readResolve();
        Lit474 = new FString("com.google.appinventor.components.runtime.DevsTool");
        Lit473 = new FString("com.yusufcihan.DynamicComponents.DynamicComponents");
        Lit472 = new FString("com.yusufcihan.DynamicComponents.DynamicComponents");
        Lit471 = new FString("com.google.appinventor.components.runtime.NiotronSecurity");
        Lit470 = new FString("com.google.appinventor.components.runtime.NiotronSecurity");
        Lit469 = new FString("com.google.appinventor.components.runtime.Web");
        Lit468 = new FString("com.google.appinventor.components.runtime.Web");
        Lit467 = (SimpleSymbol) new SimpleSymbol("Timer").readResolve();
        Lit466 = (SimpleSymbol) new SimpleSymbol("Clock1$Timer").readResolve();
        Lit465 = new FString("com.google.appinventor.components.runtime.Clock");
        Lit464 = IntNum.make(ServiceStarter.ERROR_UNKNOWN);
        Lit463 = (SimpleSymbol) new SimpleSymbol("TimerInterval").readResolve();
        Lit462 = new FString("com.google.appinventor.components.runtime.Clock");
        Lit461 = new FString("cn.kevinkun.RegEx");
        Lit460 = (SimpleSymbol) new SimpleSymbol("RegEx1").readResolve();
        Lit459 = new FString("cn.kevinkun.RegEx");
        Lit458 = new FString("com.google.appinventor.components.runtime.NiotronDeviceInfo");
        Lit457 = (SimpleSymbol) new SimpleSymbol("Device_Info1").readResolve();
        Lit456 = new FString("com.google.appinventor.components.runtime.NiotronDeviceInfo");
        Lit455 = new FString("com.google.appinventor.components.runtime.TinyDB");
        Lit454 = (SimpleSymbol) new SimpleSymbol("Namespace").readResolve();
        Lit453 = new FString("com.google.appinventor.components.runtime.TinyDB");
        Lit452 = new FString("xyz.logicaldevz.Rating.Rating");
        Lit451 = (SimpleSymbol) new SimpleSymbol("Rating1").readResolve();
        Lit450 = new FString("xyz.logicaldevz.Rating.Rating");
        Lit449 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit448 = (SimpleSymbol) new SimpleSymbol("Spacer20").readResolve();
        Lit447 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit446 = new FString("com.google.appinventor.components.runtime.Label");
        Lit445 = (SimpleSymbol) new SimpleSymbol("HTMLFormat").readResolve();
        Lit444 = (SimpleSymbol) new SimpleSymbol("lTitle_copy").readResolve();
        Lit443 = new FString("com.google.appinventor.components.runtime.Label");
        Lit442 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit441 = (SimpleSymbol) new SimpleSymbol("Spacer19").readResolve();
        Lit440 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit439 = new FString("com.google.appinventor.components.runtime.Label");
        Lit438 = IntNum.make(20);
        Lit437 = (SimpleSymbol) new SimpleSymbol("Label38").readResolve();
        Lit436 = new FString("com.google.appinventor.components.runtime.Label");
        Lit435 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit434 = IntNum.make(-1080);
        Lit433 = IntNum.make(60);
        Lit432 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement23").readResolve();
        Lit431 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit430 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit429 = (SimpleSymbol) new SimpleSymbol("RippleEnabled").readResolve();
        Lit428 = (SimpleSymbol) new SimpleSymbol("cvToast").readResolve();
        Lit427 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit426 = (SimpleSymbol) new SimpleSymbol("mbtnCancel$Click").readResolve();
        Lit425 = (SimpleSymbol) new SimpleSymbol("Dismiss").readResolve();
        Lit424 = new FString("com.google.appinventor.components.runtime.NiotronMaterialButton");
        Lit423 = IntNum.make(-1080);
        Lit422 = IntNum.make(new int[]{-1499549, 0});
        Lit421 = (SimpleSymbol) new SimpleSymbol("Bordered").readResolve();
        Lit420 = IntNum.make(new int[]{-1, 0});
        Lit419 = (SimpleSymbol) new SimpleSymbol("mbtnCancel").readResolve();
        Lit418 = new FString("com.google.appinventor.components.runtime.NiotronMaterialButton");
        Lit417 = (SimpleSymbol) new SimpleSymbol("PageLoaded").readResolve();
        Lit416 = (SimpleSymbol) new SimpleSymbol("Web_View1$PageLoaded").readResolve();
        SimpleSymbol simpleSymbol13 = Lit149;
        Lit415 = PairWithPosition.make(simpleSymbol13, PairWithPosition.make(simpleSymbol13, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1523834), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1523828);
        Lit414 = (SimpleSymbol) new SimpleSymbol("CurrentUrl").readResolve();
        Lit413 = new FString("com.google.appinventor.components.runtime.WebViewer");
        Lit412 = (SimpleSymbol) new SimpleSymbol("ZoomEnabled").readResolve();
        Lit411 = new FString("com.google.appinventor.components.runtime.WebViewer");
        Lit410 = (SimpleSymbol) new SimpleSymbol("Button2$Click").readResolve();
        Lit409 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1471263);
        SimpleSymbol simpleSymbol14 = Lit149;
        Lit408 = PairWithPosition.make(simpleSymbol14, PairWithPosition.make(simpleSymbol14, PairWithPosition.make(simpleSymbol14, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1471246), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1471241), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1471235);
        Lit407 = PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1471220), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1471214);
        Lit406 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1470948);
        SimpleSymbol simpleSymbol15 = Lit149;
        Lit405 = PairWithPosition.make(simpleSymbol15, PairWithPosition.make(simpleSymbol15, PairWithPosition.make(simpleSymbol15, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1470931), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1470926), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1470920);
        Lit404 = PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1470905), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1470899);
        Lit403 = (SimpleSymbol) new SimpleSymbol("RunJavaScript").readResolve();
        Lit402 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1470634);
        Lit401 = PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1470626), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1470620);
        Lit400 = (SimpleSymbol) new SimpleSymbol("CopyToClipboard").readResolve();
        Lit399 = (SimpleSymbol) new SimpleSymbol("DevsTool1").readResolve();
        Lit398 = new FString("com.google.appinventor.components.runtime.Button");
        Lit397 = IntNum.make(new int[]{-1, 0});
        Lit396 = IntNum.make(new int[]{-16602892, 0});
        Lit395 = (SimpleSymbol) new SimpleSymbol("Button2").readResolve();
        Lit394 = new FString("com.google.appinventor.components.runtime.Button");
        Lit393 = new FString("com.google.appinventor.components.runtime.Label");
        Lit392 = new FString("com.google.appinventor.components.runtime.Label");
        Lit391 = new FString("com.google.appinventor.components.runtime.Label");
        Lit390 = new FString("com.google.appinventor.components.runtime.Label");
        Lit389 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit388 = (SimpleSymbol) new SimpleSymbol("Vertical_Arrangement5").readResolve();
        Lit387 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit386 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit385 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement26").readResolve();
        Lit384 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit383 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit382 = IntNum.make(new int[]{-6381922, 0});
        Lit381 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit380 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit379 = (SimpleSymbol) new SimpleSymbol("Spacer2").readResolve();
        Lit378 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit377 = (SimpleSymbol) new SimpleSymbol("btnUpgrade$Click").readResolve();
        Lit376 = (SimpleSymbol) new SimpleSymbol("Show").readResolve();
        Lit375 = PairWithPosition.make(Lit528, PairWithPosition.make(Lit249, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1066041), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1066030);
        Lit374 = (SimpleSymbol) new SimpleSymbol("vaWeb").readResolve();
        Lit373 = (SimpleSymbol) new SimpleSymbol("CreateDialog").readResolve();
        Lit372 = (SimpleSymbol) new SimpleSymbol("WrapContent").readResolve();
        Lit371 = (SimpleSymbol) new SimpleSymbol("AlphaDialog1").readResolve();
        Lit370 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1065859);
        SimpleSymbol simpleSymbol16 = Lit149;
        Lit369 = PairWithPosition.make(simpleSymbol16, PairWithPosition.make(simpleSymbol16, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1065842), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1065836);
        Lit368 = PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1065827), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1065821);
        Lit367 = (SimpleSymbol) new SimpleSymbol("GoToUrl").readResolve();
        SimpleSymbol simpleSymbol17 = Lit149;
        Lit366 = PairWithPosition.make(simpleSymbol17, PairWithPosition.make(simpleSymbol17, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1065554), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1065548);
        Lit365 = PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1065539), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1065533);
        Lit364 = (SimpleSymbol) new SimpleSymbol("Label43").readResolve();
        SimpleSymbol simpleSymbol18 = Lit149;
        Lit363 = PairWithPosition.make(simpleSymbol18, PairWithPosition.make(simpleSymbol18, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1065322), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1065316);
        Lit362 = PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1065307), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 1065301);
        Lit361 = (SimpleSymbol) new SimpleSymbol("Label39").readResolve();
        Lit360 = (SimpleSymbol) new SimpleSymbol("ClearCookies").readResolve();
        Lit359 = (SimpleSymbol) new SimpleSymbol("ClearCaches").readResolve();
        Lit358 = (SimpleSymbol) new SimpleSymbol("Web_View1").readResolve();
        Lit357 = new FString("com.google.appinventor.components.runtime.Button");
        Lit356 = IntNum.make(-1090);
        Lit355 = IntNum.make(new int[]{-1, 0});
        Lit354 = IntNum.make(new int[]{-16734485, 0});
        Lit353 = (SimpleSymbol) new SimpleSymbol("btnUpgrade").readResolve();
        Lit352 = new FString("com.google.appinventor.components.runtime.Button");
        Lit351 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit350 = IntNum.make(-1020);
        Lit349 = IntNum.make(new int[]{-14839573, 0});
        Lit348 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit347 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit346 = IntNum.make(-1020);
        Lit345 = IntNum.make(new int[]{-6381922, 0});
        Lit344 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit343 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit342 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit341 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit340 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement24").readResolve();
        Lit339 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit338 = new FString("com.google.appinventor.components.runtime.VerticalScrollArrangement");
        Lit337 = IntNum.make(-1090);
        Lit336 = (SimpleSymbol) new SimpleSymbol("Visible").readResolve();
        Lit335 = (SimpleSymbol) new SimpleSymbol("ScrollbarVisible").readResolve();
        Lit334 = (SimpleSymbol) new SimpleSymbol("Vertical_Scroll_Arrangement1").readResolve();
        Lit333 = new FString("com.google.appinventor.components.runtime.VerticalScrollArrangement");
        Lit332 = new FString("com.google.appinventor.components.runtime.Image");
        Lit331 = (SimpleSymbol) new SimpleSymbol("Picture").readResolve();
        Lit330 = (SimpleSymbol) new SimpleSymbol("Image1").readResolve();
        Lit329 = new FString("com.google.appinventor.components.runtime.Image");
        Lit328 = new FString("com.google.appinventor.components.runtime.Label");
        Lit327 = IntNum.make(new int[]{-6381922, 0});
        Lit326 = (SimpleSymbol) new SimpleSymbol("FontBold").readResolve();
        Lit325 = (SimpleSymbol) new SimpleSymbol("Label12").readResolve();
        Lit324 = new FString("com.google.appinventor.components.runtime.Label");
        Lit323 = (SimpleSymbol) new SimpleSymbol("Click").readResolve();
        Lit322 = (SimpleSymbol) new SimpleSymbol("Label11$Click").readResolve();
        Lit321 = new FString("com.google.appinventor.components.runtime.Label");
        Lit320 = IntNum.make(40);
        Lit319 = IntNum.make(new int[]{-6381922, 0});
        Lit318 = (SimpleSymbol) new SimpleSymbol("TextAlignment").readResolve();
        Lit317 = IntNum.make(4);
        Lit316 = (SimpleSymbol) new SimpleSymbol("FontTypeface").readResolve();
        Lit315 = new FString("com.google.appinventor.components.runtime.Label");
        Lit314 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit313 = IntNum.make(50);
        Lit312 = IntNum.make(16777215);
        Lit311 = IntNum.make(2);
        Lit310 = (SimpleSymbol) new SimpleSymbol("AlignVertical").readResolve();
        Lit309 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement6").readResolve();
        Lit308 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit307 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit306 = IntNum.make(-1095);
        Lit305 = (SimpleSymbol) new SimpleSymbol("Radius").readResolve();
        Lit304 = IntNum.make(5);
        Lit303 = (SimpleSymbol) new SimpleSymbol("Elevation").readResolve();
        Lit302 = (SimpleSymbol) new SimpleSymbol("ContentPaddingTop").readResolve();
        Lit301 = (SimpleSymbol) new SimpleSymbol("ContentPaddingRight").readResolve();
        Lit300 = IntNum.make(10);
        Lit299 = (SimpleSymbol) new SimpleSymbol("ContentPaddingLeft").readResolve();
        Lit298 = IntNum.make(0);
        Lit297 = (SimpleSymbol) new SimpleSymbol("ContentPaddingBottom").readResolve();
        Lit296 = (SimpleSymbol) new SimpleSymbol("CompatPadding").readResolve();
        Lit295 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit294 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit293 = (SimpleSymbol) new SimpleSymbol("Width").readResolve();
        Lit292 = IntNum.make(-2);
        Lit291 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit290 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit289 = (SimpleSymbol) new SimpleSymbol("HeihPadding").readResolve();
        Lit288 = (SimpleSymbol) new SimpleSymbol("HeihMargin").readResolve();
        Lit287 = IntNum.make(25);
        Lit286 = (SimpleSymbol) new SimpleSymbol("Height").readResolve();
        Lit285 = (SimpleSymbol) new SimpleSymbol("Spacer1").readResolve();
        Lit284 = new FString("com.google.appinventor.components.runtime.Spacer");
        Lit283 = (SimpleSymbol) new SimpleSymbol("Initialize").readResolve();
        Lit282 = (SimpleSymbol) new SimpleSymbol("subscription$Initialize").readResolve();
        Lit281 = (SimpleSymbol) new SimpleSymbol("TimerEnabled").readResolve();
        Lit280 = (SimpleSymbol) new SimpleSymbol("Clock1").readResolve();
        Lit279 = (SimpleSymbol) new SimpleSymbol("ErrorOccurred").readResolve();
        Lit278 = (SimpleSymbol) new SimpleSymbol("subscription$ErrorOccurred").readResolve();
        Lit277 = PairWithPosition.make(Lit525, PairWithPosition.make(Lit527, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 184551), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 184546);
        Lit276 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 184516);
        Lit275 = (SimpleSymbol) new SimpleSymbol("$errorNumber").readResolve();
        Lit274 = (SimpleSymbol) new SimpleSymbol("VersionName").readResolve();
        Lit273 = IntNum.make(98);
        Lit272 = (SimpleSymbol) new SimpleSymbol("VersionCode").readResolve();
        Lit271 = (SimpleSymbol) new SimpleSymbol("TitleVisible").readResolve();
        Lit270 = (SimpleSymbol) new SimpleSymbol("Title").readResolve();
        Lit269 = (SimpleSymbol) new SimpleSymbol("TargetSdkVersion").readResolve();
        Lit268 = (SimpleSymbol) new SimpleSymbol("StatusBarLightIcons").readResolve();
        Lit267 = IntNum.make(new int[]{-1, 0});
        Lit266 = (SimpleSymbol) new SimpleSymbol("StatusBarColor").readResolve();
        Lit265 = (SimpleSymbol) new SimpleSymbol("SplashImage").readResolve();
        Lit264 = (SimpleSymbol) new SimpleSymbol("Sizing").readResolve();
        Lit263 = (SimpleSymbol) new SimpleSymbol("ShowStatusBar").readResolve();
        Lit262 = (SimpleSymbol) new SimpleSymbol("ShowOptionsMenu").readResolve();
        Lit261 = (SimpleSymbol) new SimpleSymbol("ShowNavigationBar").readResolve();
        Lit260 = (SimpleSymbol) new SimpleSymbol("ShowListsAsJson").readResolve();
        Lit259 = (SimpleSymbol) new SimpleSymbol("ShowAboutInMenu").readResolve();
        Lit258 = (SimpleSymbol) new SimpleSymbol("ScreenOrientation").readResolve();
        Lit257 = IntNum.make(new int[]{-16742201, 0});
        Lit256 = (SimpleSymbol) new SimpleSymbol("PrimaryColorDark").readResolve();
        Lit255 = IntNum.make(new int[]{-16602892, 0});
        Lit254 = (SimpleSymbol) new SimpleSymbol("PrimaryColor").readResolve();
        Lit253 = (SimpleSymbol) new SimpleSymbol("Icon").readResolve();
        Lit252 = (SimpleSymbol) new SimpleSymbol("AppName").readResolve();
        Lit251 = IntNum.make(3);
        Lit250 = (SimpleSymbol) new SimpleSymbol("AlignHorizontal").readResolve();
        Lit248 = (SimpleSymbol) new SimpleSymbol("ActionBar").readResolve();
        Lit247 = IntNum.make(new int[]{-16729388, 0});
        Lit246 = (SimpleSymbol) new SimpleSymbol("AccentColor").readResolve();
        Lit245 = (SimpleSymbol) new SimpleSymbol("g$subs").readResolve();
        Lit244 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 67028);
        Lit243 = PairWithPosition.make(Lit527, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 67018);
        SimpleSymbol simpleSymbol19 = Lit525;
        Lit242 = PairWithPosition.make(simpleSymbol19, PairWithPosition.make(simpleSymbol19, PairWithPosition.make(simpleSymbol19, PairWithPosition.make(simpleSymbol19, PairWithPosition.make(simpleSymbol19, PairWithPosition.make(simpleSymbol19, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66995), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66991), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66987), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66983), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66979), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66974);
        SimpleSymbol simpleSymbol20 = Lit525;
        Lit241 = PairWithPosition.make(simpleSymbol20, PairWithPosition.make(simpleSymbol20, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66950), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66945);
        SimpleSymbol simpleSymbol21 = Lit525;
        Lit240 = PairWithPosition.make(simpleSymbol21, PairWithPosition.make(simpleSymbol21, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66826), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66821);
        SimpleSymbol simpleSymbol22 = Lit525;
        Lit239 = PairWithPosition.make(simpleSymbol22, PairWithPosition.make(simpleSymbol22, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66708), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66703);
        SimpleSymbol simpleSymbol23 = Lit525;
        Lit238 = PairWithPosition.make(simpleSymbol23, PairWithPosition.make(simpleSymbol23, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66588), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66583);
        SimpleSymbol simpleSymbol24 = Lit525;
        Lit237 = PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66464), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66459);
        Lit236 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66448);
        SimpleSymbol simpleSymbol25 = Lit525;
        Lit235 = PairWithPosition.make(simpleSymbol25, PairWithPosition.make(simpleSymbol25, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66276), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66271);
        SimpleSymbol simpleSymbol26 = Lit149;
        Lit234 = PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 65971), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 65965);
        Lit233 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 67028);
        Lit232 = PairWithPosition.make(Lit527, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 67018);
        SimpleSymbol simpleSymbol27 = Lit525;
        Lit231 = PairWithPosition.make(simpleSymbol27, PairWithPosition.make(simpleSymbol27, PairWithPosition.make(simpleSymbol27, PairWithPosition.make(simpleSymbol27, PairWithPosition.make(simpleSymbol27, PairWithPosition.make(simpleSymbol27, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66995), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66991), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66987), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66983), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66979), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66974);
        SimpleSymbol simpleSymbol28 = Lit525;
        Lit230 = PairWithPosition.make(simpleSymbol28, PairWithPosition.make(simpleSymbol28, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66950), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66945);
        Lit229 = (SimpleSymbol) new SimpleSymbol("$condition").readResolve();
        SimpleSymbol simpleSymbol29 = Lit525;
        Lit228 = PairWithPosition.make(simpleSymbol29, PairWithPosition.make(simpleSymbol29, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66826), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66821);
        Lit227 = (SimpleSymbol) new SimpleSymbol("$values").readResolve();
        SimpleSymbol simpleSymbol30 = Lit525;
        Lit226 = PairWithPosition.make(simpleSymbol30, PairWithPosition.make(simpleSymbol30, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66708), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66703);
        Lit225 = (SimpleSymbol) new SimpleSymbol("$columns").readResolve();
        SimpleSymbol simpleSymbol31 = Lit525;
        Lit224 = PairWithPosition.make(simpleSymbol31, PairWithPosition.make(simpleSymbol31, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66588), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66583);
        Lit223 = (SimpleSymbol) new SimpleSymbol("$sheetname").readResolve();
        SimpleSymbol simpleSymbol32 = Lit525;
        Lit222 = PairWithPosition.make(simpleSymbol32, PairWithPosition.make(simpleSymbol32, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66464), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66459);
        Lit221 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66448);
        Lit220 = (SimpleSymbol) new SimpleSymbol("BASE64Encode").readResolve();
        Lit219 = (SimpleSymbol) new SimpleSymbol("Security1").readResolve();
        SimpleSymbol simpleSymbol33 = Lit525;
        Lit218 = PairWithPosition.make(simpleSymbol33, PairWithPosition.make(simpleSymbol33, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66276), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 66271);
        Lit217 = (SimpleSymbol) new SimpleSymbol("$DML").readResolve();
        Lit216 = (SimpleSymbol) new SimpleSymbol("BuildRequestData").readResolve();
        Lit215 = (SimpleSymbol) new SimpleSymbol("PostText").readResolve();
        SimpleSymbol simpleSymbol34 = Lit149;
        Lit214 = PairWithPosition.make(simpleSymbol34, PairWithPosition.make(simpleSymbol34, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 65971), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 65965);
        Lit213 = (SimpleSymbol) new SimpleSymbol("Url").readResolve();
        Lit212 = (SimpleSymbol) new SimpleSymbol("p$postExec").readResolve();
        SimpleSymbol simpleSymbol35 = (SimpleSymbol) new SimpleSymbol("number").readResolve();
        Lit115 = simpleSymbol35;
        Lit211 = PairWithPosition.make(simpleSymbol35, PairWithPosition.make(simpleSymbol35, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63571), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63563);
        SimpleSymbol simpleSymbol36 = Lit115;
        Lit210 = PairWithPosition.make(simpleSymbol36, PairWithPosition.make(simpleSymbol36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63453), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63445);
        Lit209 = PairWithPosition.make(Lit528, PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63369), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63364), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63353);
        Lit208 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63321);
        SimpleSymbol simpleSymbol37 = Lit149;
        Lit207 = PairWithPosition.make(simpleSymbol37, PairWithPosition.make(simpleSymbol37, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63304), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63298);
        Lit206 = PairWithPosition.make(Lit528, PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63058), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63053), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63042);
        Lit205 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63010);
        SimpleSymbol simpleSymbol38 = Lit149;
        Lit204 = PairWithPosition.make(simpleSymbol38, PairWithPosition.make(simpleSymbol38, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62993), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62987);
        SimpleSymbol simpleSymbol39 = Lit526;
        SimpleSymbol simpleSymbol40 = Lit525;
        Lit203 = PairWithPosition.make(simpleSymbol39, PairWithPosition.make(simpleSymbol40, PairWithPosition.make(simpleSymbol40, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62722), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62718), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62713);
        SimpleSymbol simpleSymbol41 = Lit149;
        Lit202 = PairWithPosition.make(simpleSymbol41, PairWithPosition.make(simpleSymbol41, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62599), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62593);
        SimpleSymbol simpleSymbol42 = Lit526;
        SimpleSymbol simpleSymbol43 = Lit525;
        Lit201 = PairWithPosition.make(simpleSymbol42, PairWithPosition.make(simpleSymbol43, PairWithPosition.make(simpleSymbol43, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62422), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62418), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62413);
        SimpleSymbol simpleSymbol44 = Lit149;
        Lit200 = PairWithPosition.make(simpleSymbol44, PairWithPosition.make(simpleSymbol44, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62298), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62292);
        SimpleSymbol simpleSymbol45 = Lit526;
        SimpleSymbol simpleSymbol46 = Lit525;
        Lit199 = PairWithPosition.make(simpleSymbol45, PairWithPosition.make(simpleSymbol46, PairWithPosition.make(simpleSymbol46, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62114), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62110), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62105);
        SimpleSymbol simpleSymbol47 = Lit149;
        Lit198 = PairWithPosition.make(simpleSymbol47, PairWithPosition.make(simpleSymbol47, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 61987), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 61981);
        Lit197 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 61832);
        Lit196 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 61581);
        Lit195 = (SimpleSymbol) new SimpleSymbol("proc").readResolve();
        SimpleSymbol simpleSymbol48 = Lit115;
        Lit194 = PairWithPosition.make(simpleSymbol48, PairWithPosition.make(simpleSymbol48, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63571), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63563);
        SimpleSymbol simpleSymbol49 = Lit115;
        Lit193 = PairWithPosition.make(simpleSymbol49, PairWithPosition.make(simpleSymbol49, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63453), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63445);
        Lit192 = PairWithPosition.make(Lit528, PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63369), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63364), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63353);
        Lit191 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63321);
        SimpleSymbol simpleSymbol50 = Lit149;
        Lit190 = PairWithPosition.make(simpleSymbol50, PairWithPosition.make(simpleSymbol50, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63304), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63298);
        Lit189 = PairWithPosition.make(Lit528, PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63058), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63053), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63042);
        Lit188 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 63010);
        SimpleSymbol simpleSymbol51 = Lit149;
        Lit187 = PairWithPosition.make(simpleSymbol51, PairWithPosition.make(simpleSymbol51, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62993), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62987);
        SimpleSymbol simpleSymbol52 = Lit526;
        SimpleSymbol simpleSymbol53 = Lit525;
        Lit186 = PairWithPosition.make(simpleSymbol52, PairWithPosition.make(simpleSymbol53, PairWithPosition.make(simpleSymbol53, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62722), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62718), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62713);
        SimpleSymbol simpleSymbol54 = Lit149;
        Lit185 = PairWithPosition.make(simpleSymbol54, PairWithPosition.make(simpleSymbol54, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62599), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62593);
        Lit184 = (SimpleSymbol) new SimpleSymbol("Vertical_Arrangement3").readResolve();
        SimpleSymbol simpleSymbol55 = Lit526;
        SimpleSymbol simpleSymbol56 = Lit525;
        Lit183 = PairWithPosition.make(simpleSymbol55, PairWithPosition.make(simpleSymbol56, PairWithPosition.make(simpleSymbol56, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62422), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62418), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62413);
        SimpleSymbol simpleSymbol57 = Lit149;
        Lit182 = PairWithPosition.make(simpleSymbol57, PairWithPosition.make(simpleSymbol57, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62298), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62292);
        Lit181 = (SimpleSymbol) new SimpleSymbol("Vertical_Arrangement2").readResolve();
        Lit180 = IntNum.make(-10066330);
        SimpleSymbol simpleSymbol58 = Lit526;
        SimpleSymbol simpleSymbol59 = Lit525;
        Lit179 = PairWithPosition.make(simpleSymbol58, PairWithPosition.make(simpleSymbol59, PairWithPosition.make(simpleSymbol59, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62114), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62110), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 62105);
        Lit178 = (SimpleSymbol) new SimpleSymbol("$json").readResolve();
        SimpleSymbol simpleSymbol60 = Lit149;
        Lit177 = PairWithPosition.make(simpleSymbol60, PairWithPosition.make(simpleSymbol60, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 61987), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 61981);
        Lit176 = (SimpleSymbol) new SimpleSymbol("Vertical_Arrangement1").readResolve();
        Lit175 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 61832);
        Lit174 = (SimpleSymbol) new SimpleSymbol("JsonTextDecode").readResolve();
        Lit173 = (SimpleSymbol) new SimpleSymbol("Web1").readResolve();
        Lit172 = IntNum.make(1);
        Lit171 = (SimpleSymbol) new SimpleSymbol("UsedIDs").readResolve();
        Lit170 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 61581);
        Lit169 = (SimpleSymbol) new SimpleSymbol("$item").readResolve();
        Lit168 = (SimpleSymbol) new SimpleSymbol("Remove").readResolve();
        Lit167 = (SimpleSymbol) new SimpleSymbol("p$subscribe").readResolve();
        SimpleSymbol simpleSymbol61 = Lit149;
        Lit166 = PairWithPosition.make(simpleSymbol61, PairWithPosition.make(simpleSymbol61, PairWithPosition.make(simpleSymbol61, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 57674), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 57669), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 57663);
        SimpleSymbol simpleSymbol62 = Lit149;
        Lit165 = PairWithPosition.make(simpleSymbol62, PairWithPosition.make(simpleSymbol62, PairWithPosition.make(simpleSymbol62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 57633), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 57628), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 57622);
        SimpleSymbol simpleSymbol63 = Lit149;
        Lit164 = PairWithPosition.make(simpleSymbol63, PairWithPosition.make(simpleSymbol63, PairWithPosition.make(simpleSymbol63, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 57587), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 57582), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 57576);
        SimpleSymbol simpleSymbol64 = Lit149;
        Lit163 = PairWithPosition.make(simpleSymbol64, PairWithPosition.make(simpleSymbol64, PairWithPosition.make(simpleSymbol64, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 57674), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 57669), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 57663);
        SimpleSymbol simpleSymbol65 = Lit149;
        Lit162 = PairWithPosition.make(simpleSymbol65, PairWithPosition.make(simpleSymbol65, PairWithPosition.make(simpleSymbol65, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 57633), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 57628), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 57622);
        SimpleSymbol simpleSymbol66 = Lit149;
        Lit161 = PairWithPosition.make(simpleSymbol66, PairWithPosition.make(simpleSymbol66, PairWithPosition.make(simpleSymbol66, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 57587), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 57582), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 57576);
        Lit160 = (SimpleSymbol) new SimpleSymbol("$x").readResolve();
        Lit159 = (SimpleSymbol) new SimpleSymbol("p$json").readResolve();
        Lit158 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 54706);
        Lit157 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 54493);
        Lit156 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 54276);
        Lit155 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 54038);
        Lit154 = PairWithPosition.make(Lit528, PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53898), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53893), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53882);
        Lit153 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53854);
        Lit152 = PairWithPosition.make(Lit528, PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53674), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53669), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53658);
        Lit151 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53627);
        Lit150 = PairWithPosition.make(Lit528, PairWithPosition.make(Lit525, PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53446), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53442), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53431);
        Lit148 = (SimpleSymbol) new SimpleSymbol("$text").readResolve();
        Lit147 = (SimpleSymbol) new SimpleSymbol("Text").readResolve();
        Lit146 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 54706);
        Lit145 = IntNum.make(12);
        Lit144 = (SimpleSymbol) new SimpleSymbol("FontSize").readResolve();
        Lit143 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 54493);
        Lit142 = IntNum.make(6);
        Lit141 = (SimpleSymbol) new SimpleSymbol("HeightPercent").readResolve();
        Lit140 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 54276);
        Lit139 = (SimpleSymbol) new SimpleSymbol("$textColor").readResolve();
        Lit138 = (SimpleSymbol) new SimpleSymbol("TextColor").readResolve();
        Lit137 = (SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.Label").readResolve();
        Lit136 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 54038);
        Lit135 = PairWithPosition.make(Lit528, PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53898), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53893), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53882);
        Lit134 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53854);
        Lit133 = PairWithPosition.make(Lit528, PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53674), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53669), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53658);
        Lit132 = PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53627);
        Lit131 = (SimpleSymbol) new SimpleSymbol("GetComponent").readResolve();
        Lit130 = (SimpleSymbol) new SimpleSymbol("SetProperty").readResolve();
        Lit129 = PairWithPosition.make(Lit528, PairWithPosition.make(Lit525, PairWithPosition.make(Lit149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53446), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53442), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 53431);
        Lit128 = (SimpleSymbol) new SimpleSymbol("$id").readResolve();
        Lit127 = (SimpleSymbol) new SimpleSymbol("Label11").readResolve();
        Lit126 = (SimpleSymbol) new SimpleSymbol("$in").readResolve();
        Lit125 = (SimpleSymbol) new SimpleSymbol("Create").readResolve();
        Lit124 = (SimpleSymbol) new SimpleSymbol("DynamicComponents1").readResolve();
        Lit123 = (SimpleSymbol) new SimpleSymbol("p$setText").readResolve();
        Lit122 = PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49631), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49625);
        Lit121 = PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49473), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49467);
        Lit120 = PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49319), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49313);
        Lit119 = PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49631), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49625);
        Lit118 = (SimpleSymbol) new SimpleSymbol("Card_View3").readResolve();
        Lit117 = PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49473), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49467);
        Lit116 = (SimpleSymbol) new SimpleSymbol("vaMain").readResolve();
        Lit114 = PairWithPosition.make(Lit149, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49319), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49313);
        Lit113 = IntNum.make(-1);
        Lit112 = (SimpleSymbol) new SimpleSymbol("GetValue").readResolve();
        Lit111 = (SimpleSymbol) new SimpleSymbol("TinyDBLogin").readResolve();
        Lit110 = (SimpleSymbol) new SimpleSymbol("BackgroundColor").readResolve();
        Lit109 = (SimpleSymbol) new SimpleSymbol("p$darkmode").readResolve();
        SimpleSymbol simpleSymbol67 = Lit525;
        Lit108 = PairWithPosition.make(simpleSymbol67, PairWithPosition.make(simpleSymbol67, PairWithPosition.make(simpleSymbol67, PairWithPosition.make(simpleSymbol67, PairWithPosition.make(simpleSymbol67, PairWithPosition.make(simpleSymbol67, PairWithPosition.make(simpleSymbol67, PairWithPosition.make(simpleSymbol67, PairWithPosition.make(simpleSymbol67, PairWithPosition.make(simpleSymbol67, PairWithPosition.make(simpleSymbol67, PairWithPosition.make(simpleSymbol67, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50589), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50585), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50581), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50577), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50573), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50569), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50565), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50561), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50557), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50553), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50549), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50544);
        SimpleSymbol simpleSymbol68 = Lit529;
        Lit107 = PairWithPosition.make(simpleSymbol68, PairWithPosition.make(simpleSymbol68, PairWithPosition.make(simpleSymbol68, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50513), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50508), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50502);
        Lit106 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50478), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50473);
        Lit105 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50370), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50365);
        Lit104 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50261), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50256);
        SimpleSymbol simpleSymbol69 = Lit529;
        Lit103 = PairWithPosition.make(simpleSymbol69, PairWithPosition.make(simpleSymbol69, PairWithPosition.make(simpleSymbol69, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50065), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50060), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50054);
        Lit102 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50030), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50025);
        Lit101 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49922), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49917);
        Lit100 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49813), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49808);
        SimpleSymbol simpleSymbol70 = Lit529;
        Lit99 = PairWithPosition.make(simpleSymbol70, PairWithPosition.make(simpleSymbol70, PairWithPosition.make(simpleSymbol70, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49624), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49619), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49613);
        Lit98 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49589), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49584);
        Lit97 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49480), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49475);
        Lit96 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49362), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49357);
        SimpleSymbol simpleSymbol71 = Lit529;
        Lit95 = PairWithPosition.make(simpleSymbol71, PairWithPosition.make(simpleSymbol71, PairWithPosition.make(simpleSymbol71, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49166), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49161), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49155);
        Lit94 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49131), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49126);
        Lit93 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49023), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49018);
        Lit92 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48914), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48909);
        SimpleSymbol simpleSymbol72 = Lit529;
        Lit91 = PairWithPosition.make(simpleSymbol72, PairWithPosition.make(simpleSymbol72, PairWithPosition.make(simpleSymbol72, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48720), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48715), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48709);
        Lit90 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48685), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48680);
        Lit89 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48577), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48572);
        Lit88 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48468), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48463);
        SimpleSymbol simpleSymbol73 = Lit529;
        Lit87 = PairWithPosition.make(simpleSymbol73, PairWithPosition.make(simpleSymbol73, PairWithPosition.make(simpleSymbol73, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48279), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48274), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48268);
        Lit86 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48244), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48239);
        Lit85 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48135), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48130);
        Lit84 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48027), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48022);
        SimpleSymbol simpleSymbol74 = Lit529;
        Lit83 = PairWithPosition.make(simpleSymbol74, PairWithPosition.make(simpleSymbol74, PairWithPosition.make(simpleSymbol74, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47826), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47821), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47815);
        Lit82 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47791), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47786);
        Lit81 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47683), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47678);
        Lit80 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47574), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47569);
        SimpleSymbol simpleSymbol75 = Lit529;
        Lit79 = PairWithPosition.make(simpleSymbol75, PairWithPosition.make(simpleSymbol75, PairWithPosition.make(simpleSymbol75, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47370), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47365), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47359);
        Lit78 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47335), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47330);
        Lit77 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47227), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47222);
        Lit76 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47118), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47113);
        SimpleSymbol simpleSymbol76 = Lit529;
        Lit75 = PairWithPosition.make(simpleSymbol76, PairWithPosition.make(simpleSymbol76, PairWithPosition.make(simpleSymbol76, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46918), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46913), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46907);
        Lit74 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46883), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46878);
        Lit73 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46775), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46770);
        Lit72 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46666), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46661);
        SimpleSymbol simpleSymbol77 = Lit529;
        Lit71 = PairWithPosition.make(simpleSymbol77, PairWithPosition.make(simpleSymbol77, PairWithPosition.make(simpleSymbol77, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46464), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46459), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46453);
        Lit70 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46429), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46424);
        Lit69 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46321), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46316);
        Lit68 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46212), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46207);
        SimpleSymbol simpleSymbol78 = Lit529;
        Lit67 = PairWithPosition.make(simpleSymbol78, PairWithPosition.make(simpleSymbol78, PairWithPosition.make(simpleSymbol78, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46024), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46019), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46013);
        Lit66 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45989), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45984);
        Lit65 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45881), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45876);
        Lit64 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45772), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45767);
        SimpleSymbol simpleSymbol79 = Lit529;
        Lit63 = PairWithPosition.make(simpleSymbol79, PairWithPosition.make(simpleSymbol79, PairWithPosition.make(simpleSymbol79, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45552), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45547), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45541);
        Lit62 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45517), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45512);
        Lit61 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45405), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45400);
        Lit60 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45291), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45286);
        SimpleSymbol simpleSymbol80 = Lit525;
        Lit59 = PairWithPosition.make(simpleSymbol80, PairWithPosition.make(simpleSymbol80, PairWithPosition.make(simpleSymbol80, PairWithPosition.make(simpleSymbol80, PairWithPosition.make(simpleSymbol80, PairWithPosition.make(simpleSymbol80, PairWithPosition.make(simpleSymbol80, PairWithPosition.make(simpleSymbol80, PairWithPosition.make(simpleSymbol80, PairWithPosition.make(simpleSymbol80, PairWithPosition.make(simpleSymbol80, PairWithPosition.make(simpleSymbol80, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50589), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50585), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50581), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50577), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50573), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50569), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50565), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50561), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50557), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50553), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50549), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50544);
        SimpleSymbol simpleSymbol81 = Lit529;
        Lit58 = PairWithPosition.make(simpleSymbol81, PairWithPosition.make(simpleSymbol81, PairWithPosition.make(simpleSymbol81, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50513), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50508), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50502);
        Lit57 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50478), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50473);
        Lit56 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50370), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50365);
        Lit55 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50261), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50256);
        SimpleSymbol simpleSymbol82 = Lit529;
        Lit54 = PairWithPosition.make(simpleSymbol82, PairWithPosition.make(simpleSymbol82, PairWithPosition.make(simpleSymbol82, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50065), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50060), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50054);
        Lit53 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50030), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 50025);
        Lit52 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49922), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49917);
        Lit51 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49813), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49808);
        SimpleSymbol simpleSymbol83 = Lit529;
        Lit50 = PairWithPosition.make(simpleSymbol83, PairWithPosition.make(simpleSymbol83, PairWithPosition.make(simpleSymbol83, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49624), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49619), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49613);
        Lit49 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49589), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49584);
        Lit48 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49480), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49475);
        Lit47 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49362), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49357);
        SimpleSymbol simpleSymbol84 = Lit529;
        Lit46 = PairWithPosition.make(simpleSymbol84, PairWithPosition.make(simpleSymbol84, PairWithPosition.make(simpleSymbol84, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49166), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49161), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49155);
        Lit45 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49131), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49126);
        Lit44 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49023), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 49018);
        Lit43 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48914), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48909);
        SimpleSymbol simpleSymbol85 = Lit529;
        Lit42 = PairWithPosition.make(simpleSymbol85, PairWithPosition.make(simpleSymbol85, PairWithPosition.make(simpleSymbol85, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48720), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48715), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48709);
        Lit41 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48685), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48680);
        Lit40 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48577), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48572);
        Lit39 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48468), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48463);
        SimpleSymbol simpleSymbol86 = Lit529;
        Lit38 = PairWithPosition.make(simpleSymbol86, PairWithPosition.make(simpleSymbol86, PairWithPosition.make(simpleSymbol86, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48279), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48274), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48268);
        Lit37 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48244), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48239);
        Lit36 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48135), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48130);
        Lit35 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48027), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 48022);
        SimpleSymbol simpleSymbol87 = Lit529;
        Lit34 = PairWithPosition.make(simpleSymbol87, PairWithPosition.make(simpleSymbol87, PairWithPosition.make(simpleSymbol87, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47826), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47821), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47815);
        Lit33 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47791), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47786);
        Lit32 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47683), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47678);
        Lit31 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47574), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47569);
        SimpleSymbol simpleSymbol88 = Lit529;
        Lit30 = PairWithPosition.make(simpleSymbol88, PairWithPosition.make(simpleSymbol88, PairWithPosition.make(simpleSymbol88, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47370), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47365), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47359);
        Lit29 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47335), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47330);
        Lit28 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47227), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47222);
        Lit27 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47118), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 47113);
        SimpleSymbol simpleSymbol89 = Lit529;
        Lit26 = PairWithPosition.make(simpleSymbol89, PairWithPosition.make(simpleSymbol89, PairWithPosition.make(simpleSymbol89, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46918), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46913), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46907);
        Lit25 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46883), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46878);
        Lit24 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46775), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46770);
        Lit23 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46666), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46661);
        SimpleSymbol simpleSymbol90 = Lit529;
        Lit22 = PairWithPosition.make(simpleSymbol90, PairWithPosition.make(simpleSymbol90, PairWithPosition.make(simpleSymbol90, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46464), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46459), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46453);
        Lit21 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46429), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46424);
        Lit20 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46321), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46316);
        Lit19 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46212), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46207);
        SimpleSymbol simpleSymbol91 = Lit529;
        Lit18 = PairWithPosition.make(simpleSymbol91, PairWithPosition.make(simpleSymbol91, PairWithPosition.make(simpleSymbol91, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46024), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46019), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 46013);
        Lit17 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45989), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45984);
        Lit16 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45881), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45876);
        Lit15 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45772), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45767);
        SimpleSymbol simpleSymbol92 = Lit529;
        Lit14 = PairWithPosition.make(simpleSymbol92, PairWithPosition.make(simpleSymbol92, PairWithPosition.make(simpleSymbol92, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45552), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45547), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45541);
        Lit13 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45517), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45512);
        Lit12 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45405), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45400);
        Lit11 = PairWithPosition.make(Lit526, PairWithPosition.make(Lit525, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45291), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 45286);
        Lit10 = (SimpleSymbol) new SimpleSymbol("g$features").readResolve();
        SimpleSymbol simpleSymbol93 = Lit115;
        Lit9 = PairWithPosition.make(simpleSymbol93, PairWithPosition.make(simpleSymbol93, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 41053), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 41045);
        SimpleSymbol simpleSymbol94 = Lit115;
        Lit8 = PairWithPosition.make(simpleSymbol94, PairWithPosition.make(simpleSymbol94, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 41053), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/subscription.yail", 41045);
        Lit7 = IntNum.make(GmsVersion.VERSION_LONGHORN);
        Lit6 = IntNum.make(3000000);
        Lit5 = (SimpleSymbol) new SimpleSymbol("g$tr").readResolve();
        Lit4 = (SimpleSymbol) new SimpleSymbol("g$temp").readResolve();
        Lit3 = (SimpleSymbol) new SimpleSymbol("g$pay").readResolve();
        Lit2 = (SimpleSymbol) new SimpleSymbol("*the-null-value*").readResolve();
        Lit1 = (SimpleSymbol) new SimpleSymbol("getMessage").readResolve();
        Lit0 = (SimpleSymbol) new SimpleSymbol("subscription").readResolve();
    }

    public subscription() {
        ModuleInfo.register(this);
        frame frameVar = new frame();
        frameVar.$main = this;
        this.get$Mnsimple$Mnname = new ModuleMethod(frameVar, 3, Lit511, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.onCreate = new ModuleMethod(frameVar, 4, "onCreate", FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.android$Mnlog$Mnform = new ModuleMethod(frameVar, 5, Lit512, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.add$Mnto$Mnform$Mnenvironment = new ModuleMethod(frameVar, 6, Lit513, 8194);
        this.lookup$Mnin$Mnform$Mnenvironment = new ModuleMethod(frameVar, 7, Lit514, 8193);
        this.is$Mnbound$Mnin$Mnform$Mnenvironment = new ModuleMethod(frameVar, 9, Lit515, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.add$Mnto$Mnglobal$Mnvar$Mnenvironment = new ModuleMethod(frameVar, 10, Lit516, 8194);
        this.add$Mnto$Mnevents = new ModuleMethod(frameVar, 11, Lit517, 8194);
        this.add$Mnto$Mncomponents = new ModuleMethod(frameVar, 12, Lit518, 16388);
        this.add$Mnto$Mnglobal$Mnvars = new ModuleMethod(frameVar, 13, Lit519, 8194);
        this.add$Mnto$Mnform$Mndo$Mnafter$Mncreation = new ModuleMethod(frameVar, 14, Lit520, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.send$Mnerror = new ModuleMethod(frameVar, 15, Lit521, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.process$Mnexception = new ModuleMethod(frameVar, 16, "process-exception", FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.dispatchEvent = new ModuleMethod(frameVar, 17, Lit522, 16388);
        this.dispatchGenericEvent = new ModuleMethod(frameVar, 18, Lit523, 16388);
        this.lookup$Mnhandler = new ModuleMethod(frameVar, 19, Lit524, 8194);
        ModuleMethod moduleMethod = new ModuleMethod(frameVar, 20, null, 0);
        moduleMethod.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:627");
        lambda$Fn1 = moduleMethod;
        this.$define = new ModuleMethod(frameVar, 21, "$define", 0);
        lambda$Fn2 = new ModuleMethod(frameVar, 22, null, 0);
        lambda$Fn3 = new ModuleMethod(frameVar, 23, null, 0);
        lambda$Fn4 = new ModuleMethod(frameVar, 24, null, 0);
        lambda$Fn5 = new ModuleMethod(frameVar, 25, null, 0);
        lambda$Fn6 = new ModuleMethod(frameVar, 26, null, 0);
        lambda$Fn8 = new ModuleMethod(frameVar, 27, null, 0);
        lambda$Fn7 = new ModuleMethod(frameVar, 28, null, 0);
        lambda$Fn9 = new ModuleMethod(frameVar, 29, null, 16388);
        lambda$Fn11 = new ModuleMethod(frameVar, 30, null, 16388);
        lambda$Fn10 = new ModuleMethod(frameVar, 31, null, 0);
        lambda$Fn12 = new ModuleMethod(frameVar, 32, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn14 = new ModuleMethod(frameVar, 33, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn13 = new ModuleMethod(frameVar, 34, null, 0);
        proc$Fn16 = new ModuleMethod(frameVar, 35, Lit195, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn15 = new ModuleMethod(frameVar, 36, null, 0);
        proc$Fn20 = new ModuleMethod(frameVar, 37, Lit195, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn19 = new ModuleMethod(frameVar, 38, null, 0);
        lambda$Fn18 = new ModuleMethod(frameVar, 39, null, 0);
        lambda$Fn22 = new ModuleMethod(frameVar, 40, null, 24582);
        lambda$Fn24 = new ModuleMethod(frameVar, 41, null, 24582);
        lambda$Fn23 = new ModuleMethod(frameVar, 42, null, 0);
        lambda$Fn25 = new ModuleMethod(frameVar, 43, null, 0);
        lambda$Fn26 = new ModuleMethod(frameVar, 44, null, 0);
        this.subscription$ErrorOccurred = new ModuleMethod(frameVar, 45, Lit278, 16388);
        this.subscription$Initialize = new ModuleMethod(frameVar, 46, Lit282, 0);
        lambda$Fn27 = new ModuleMethod(frameVar, 47, null, 0);
        lambda$Fn28 = new ModuleMethod(frameVar, 48, null, 0);
        lambda$Fn29 = new ModuleMethod(frameVar, 49, null, 0);
        lambda$Fn30 = new ModuleMethod(frameVar, 50, null, 0);
        lambda$Fn31 = new ModuleMethod(frameVar, 51, null, 0);
        lambda$Fn32 = new ModuleMethod(frameVar, 52, null, 0);
        lambda$Fn33 = new ModuleMethod(frameVar, 53, null, 0);
        lambda$Fn34 = new ModuleMethod(frameVar, 54, null, 0);
        lambda$Fn35 = new ModuleMethod(frameVar, 55, null, 0);
        lambda$Fn36 = new ModuleMethod(frameVar, 56, null, 0);
        this.Label11$Click = new ModuleMethod(frameVar, 57, Lit322, 0);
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
        lambda$Fn47 = new ModuleMethod(frameVar, 68, null, 0);
        lambda$Fn48 = new ModuleMethod(frameVar, 69, null, 0);
        lambda$Fn49 = new ModuleMethod(frameVar, 70, null, 0);
        lambda$Fn50 = new ModuleMethod(frameVar, 71, null, 0);
        lambda$Fn51 = new ModuleMethod(frameVar, 72, null, 0);
        lambda$Fn52 = new ModuleMethod(frameVar, 73, null, 0);
        this.btnUpgrade$Click = new ModuleMethod(frameVar, 74, Lit377, 0);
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
        lambda$Fn65 = new ModuleMethod(frameVar, 87, null, 0);
        lambda$Fn66 = new ModuleMethod(frameVar, 88, null, 0);
        this.Button2$Click = new ModuleMethod(frameVar, 89, Lit410, 0);
        lambda$Fn67 = new ModuleMethod(frameVar, 90, null, 0);
        lambda$Fn68 = new ModuleMethod(frameVar, 91, null, 0);
        this.Web_View1$PageLoaded = new ModuleMethod(frameVar, 92, Lit416, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn69 = new ModuleMethod(frameVar, 93, null, 0);
        lambda$Fn70 = new ModuleMethod(frameVar, 94, null, 0);
        this.mbtnCancel$Click = new ModuleMethod(frameVar, 95, Lit426, 0);
        lambda$Fn71 = new ModuleMethod(frameVar, 96, null, 0);
        lambda$Fn72 = new ModuleMethod(frameVar, 97, null, 0);
        lambda$Fn73 = new ModuleMethod(frameVar, 98, null, 0);
        lambda$Fn74 = new ModuleMethod(frameVar, 99, null, 0);
        lambda$Fn75 = new ModuleMethod(frameVar, 100, null, 0);
        lambda$Fn76 = new ModuleMethod(frameVar, 101, null, 0);
        lambda$Fn77 = new ModuleMethod(frameVar, 102, null, 0);
        lambda$Fn78 = new ModuleMethod(frameVar, 103, null, 0);
        lambda$Fn79 = new ModuleMethod(frameVar, 104, null, 0);
        lambda$Fn80 = new ModuleMethod(frameVar, 105, null, 0);
        lambda$Fn81 = new ModuleMethod(frameVar, 106, null, 0);
        lambda$Fn82 = new ModuleMethod(frameVar, 107, null, 0);
        lambda$Fn83 = new ModuleMethod(frameVar, 108, null, 0);
        lambda$Fn84 = new ModuleMethod(frameVar, 109, null, 0);
        lambda$Fn85 = new ModuleMethod(frameVar, 110, null, 0);
        lambda$Fn86 = new ModuleMethod(frameVar, 111, null, 0);
        this.Clock1$Timer = new ModuleMethod(frameVar, 112, Lit466, 0);
        lambda$Fn87 = new ModuleMethod(frameVar, 113, null, 0);
        lambda$Fn88 = new ModuleMethod(frameVar, 114, null, 0);
        this.Activity_Starter1$AfterActivity = new ModuleMethod(frameVar, 115, Lit505, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.Custom_Alert_Dialog1$ConfirmButtonClick = new ModuleMethod(frameVar, 116, Lit509, 8194);
    }

    static Object lambda2() {
        return null;
    }

    static Boolean lambda26() {
        return Boolean.TRUE;
    }

    static String lambda3() {
        return "";
    }

    static String lambda4() {
        return "";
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
        subscription subscriptionVar;
        Consumer consumer = callContext.consumer;
        runtime.$instance.run();
        this.$Stdebug$Mnform$St = Boolean.FALSE;
        this.form$Mnenvironment = Environment.make(Lit0.toString());
        FString fStringStringAppend = strings.stringAppend(Lit0.toString(), "-global-vars");
        this.global$Mnvar$Mnenvironment = Environment.make(fStringStringAppend == null ? null : fStringStringAppend.toString());
        subscription = null;
        this.form$Mnname$Mnsymbol = Lit0;
        this.events$Mnto$Mnregister = LList.Empty;
        this.components$Mnto$Mncreate = LList.Empty;
        this.global$Mnvars$Mnto$Mncreate = LList.Empty;
        this.form$Mndo$Mnafter$Mncreation = LList.Empty;
        runtime.$instance.run();
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit3, ""), consumer);
        } else {
            addToGlobalVars(Lit3, lambda$Fn2);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit4, ""), consumer);
        } else {
            addToGlobalVars(Lit4, lambda$Fn3);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit5, runtime.callYailPrimitive(runtime.random$Mninteger, LList.list2(Lit6, Lit7), Lit8, "random integer")), consumer);
        } else {
            addToGlobalVars(Lit5, lambda$Fn4);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            SimpleSymbol simpleSymbol = Lit10;
            ModuleMethod moduleMethod = runtime.make$Mnyail$Mnlist;
            Pair pairList1 = LList.list1(runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "<H2>FEATURES</H2>"), Lit11, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "<H2>FREE</H2>"), Lit12, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "<H2>PRO</H2>"), Lit13, "make a pair")), Lit14, "make a dictionary"));
            LList.chain1(LList.chain1(LList.chain1(LList.chain4(LList.chain4(pairList1, runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "<font color=green>&#xf362; RealTime Data</font>"), Lit15, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "&#x2713;"), Lit16, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "&#x2713;"), Lit17, "make a pair")), Lit18, "make a dictionary"), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "&#xf201; Charts"), Lit19, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "&#x2713;"), Lit20, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "&#x2713;"), Lit21, "make a pair")), Lit22, "make a dictionary"), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "&#xf0f3; Alerts (coming soon)"), Lit23, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "&#x2717;"), Lit24, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "&#x2713;"), Lit25, "make a pair")), Lit26, "make a dictionary"), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "&#xf505; Stop Loss / Target"), Lit27, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "&#x2717;"), Lit28, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "&#x2713;"), Lit29, "make a pair")), Lit30, "make a dictionary")), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "&#xf021; Scanners (coming soon)"), Lit31, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "&#x2717;"), Lit32, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "&#x2713;"), Lit33, "make a pair")), Lit34, "make a dictionary"), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "&#xf187; Trading limit / day"), Lit35, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "Limited"), Lit36, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "Unlimited"), Lit37, "make a pair")), Lit38, "make a dictionary"), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "&#xf021; Back up"), Lit39, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "&#x2717;"), Lit40, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "&#x2713;"), Lit41, "make a pair")), Lit42, "make a dictionary"), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "&#xf075; Chat Support"), Lit43, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "&#x2717;"), Lit44, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "&#x2713;"), Lit45, "make a pair")), Lit46, "make a dictionary")), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "&#xf53a; Virtual Money "), Lit47, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "&#x20B9; 5,00,000"), Lit48, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "Unlimited"), Lit49, "make a pair")), Lit50, "make a dictionary")), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "&#xf200; Reports"), Lit51, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "&#x2717;"), Lit52, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "&#x2713;"), Lit53, "make a pair")), Lit54, "make a dictionary")), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "&#xf0a1; Advertisements"), Lit55, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "&#x2713;"), Lit56, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "&#x2717;"), Lit57, "make a pair")), Lit58, "make a dictionary"));
            consumer = consumer;
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(moduleMethod, pairList1, Lit59, "make a list")), consumer);
            subscriptionVar = this;
        } else {
            subscriptionVar = this;
            subscriptionVar.addToGlobalVars(Lit10, lambda$Fn5);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit109, lambda$Fn6), consumer);
        } else {
            subscriptionVar.addToGlobalVars(Lit109, lambda$Fn7);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit123, lambda$Fn9), consumer);
        } else {
            subscriptionVar.addToGlobalVars(Lit123, lambda$Fn10);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit159, lambda$Fn12), consumer);
        } else {
            subscriptionVar.addToGlobalVars(Lit159, lambda$Fn13);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit167, lambda$Fn15), consumer);
        } else {
            subscriptionVar.addToGlobalVars(Lit167, lambda$Fn18);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit212, lambda$Fn22), consumer);
        } else {
            subscriptionVar.addToGlobalVars(Lit212, lambda$Fn23);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit245, Boolean.TRUE), consumer);
        } else {
            subscriptionVar.addToGlobalVars(Lit245, lambda$Fn25);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.setAndCoerceProperty$Ex(Lit0, Lit246, Lit247, Lit115);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit248, Boolean.TRUE, Lit249);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit250, Lit251, Lit115);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit252, "vt17_2", Lit149);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit253, "VirtualTrading_icon.png", Lit149);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit254, Lit255, Lit115);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit256, Lit257, Lit115);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit258, "portrait", Lit149);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit259, Boolean.FALSE, Lit249);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit260, Boolean.TRUE, Lit249);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit261, Boolean.FALSE, Lit249);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit262, Boolean.FALSE, Lit249);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit263, Boolean.FALSE, Lit249);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit264, "Responsive", Lit149);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit265, "vt_splash.png", Lit149);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit266, Lit267, Lit115);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit268, Boolean.FALSE, Lit249);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit269, "31", Lit149);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit270, "ScrContact", Lit149);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit271, Boolean.FALSE, Lit249);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit272, Lit273, Lit115);
            Values.writeValues(runtime.setAndCoerceProperty$Ex(Lit0, Lit274, "2.0.48", Lit149), consumer);
        } else {
            subscriptionVar.addToFormDoAfterCreation(new Promise(lambda$Fn26));
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit278, subscriptionVar.subscription$ErrorOccurred);
        } else {
            subscriptionVar.addToFormEnvironment(Lit278, subscriptionVar.subscription$ErrorOccurred);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "subscription", "ErrorOccurred");
        } else {
            subscriptionVar.addToEvents(Lit0, Lit279);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit282, subscriptionVar.subscription$Initialize);
        } else {
            subscriptionVar.addToFormEnvironment(Lit282, subscriptionVar.subscription$Initialize);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "subscription", "Initialize");
        } else {
            subscriptionVar.addToEvents(Lit0, Lit283);
        }
        subscriptionVar.Spacer1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit284, Lit285, lambda$Fn27), consumer);
        } else {
            subscriptionVar.addToComponents(Lit0, Lit290, Lit285, lambda$Fn28);
        }
        subscriptionVar.vaMain = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit291, Lit116, lambda$Fn29), consumer);
        } else {
            subscriptionVar.addToComponents(Lit0, Lit294, Lit116, lambda$Fn30);
        }
        subscriptionVar.Card_View3 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit116, Lit295, Lit118, lambda$Fn31), consumer);
        } else {
            subscriptionVar.addToComponents(Lit116, Lit307, Lit118, lambda$Fn32);
        }
        subscriptionVar.Horizontal_Arrangement6 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit118, Lit308, Lit309, lambda$Fn33), consumer);
        } else {
            subscriptionVar.addToComponents(Lit118, Lit314, Lit309, lambda$Fn34);
        }
        subscriptionVar.Label11 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit309, Lit315, Lit127, lambda$Fn35), consumer);
        } else {
            subscriptionVar.addToComponents(Lit309, Lit321, Lit127, lambda$Fn36);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit322, subscriptionVar.Label11$Click);
        } else {
            subscriptionVar.addToFormEnvironment(Lit322, subscriptionVar.Label11$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Label11", "Click");
        } else {
            subscriptionVar.addToEvents(Lit127, Lit323);
        }
        subscriptionVar.Label12 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit309, Lit324, Lit325, lambda$Fn37), consumer);
        } else {
            subscriptionVar.addToComponents(Lit309, Lit328, Lit325, lambda$Fn38);
        }
        subscriptionVar.Image1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit116, Lit329, Lit330, lambda$Fn39), consumer);
        } else {
            subscriptionVar.addToComponents(Lit116, Lit332, Lit330, lambda$Fn40);
        }
        subscriptionVar.Vertical_Scroll_Arrangement1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit116, Lit333, Lit334, lambda$Fn41), consumer);
        } else {
            subscriptionVar.addToComponents(Lit116, Lit338, Lit334, lambda$Fn42);
        }
        subscriptionVar.Horizontal_Arrangement24 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit334, Lit339, Lit340, lambda$Fn43), consumer);
        } else {
            subscriptionVar.addToComponents(Lit334, Lit341, Lit340, lambda$Fn44);
        }
        subscriptionVar.Vertical_Arrangement1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit340, Lit342, Lit176, lambda$Fn45), consumer);
        } else {
            subscriptionVar.addToComponents(Lit340, Lit343, Lit176, lambda$Fn46);
        }
        subscriptionVar.Vertical_Arrangement2 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit340, Lit344, Lit181, lambda$Fn47), consumer);
        } else {
            subscriptionVar.addToComponents(Lit340, Lit347, Lit181, lambda$Fn48);
        }
        subscriptionVar.Vertical_Arrangement3 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit340, Lit348, Lit184, lambda$Fn49), consumer);
        } else {
            subscriptionVar.addToComponents(Lit340, Lit351, Lit184, lambda$Fn50);
        }
        subscriptionVar.btnUpgrade = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit116, Lit352, Lit353, lambda$Fn51), consumer);
        } else {
            subscriptionVar.addToComponents(Lit116, Lit357, Lit353, lambda$Fn52);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit377, subscriptionVar.btnUpgrade$Click);
        } else {
            subscriptionVar.addToFormEnvironment(Lit377, subscriptionVar.btnUpgrade$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "btnUpgrade", "Click");
        } else {
            subscriptionVar.addToEvents(Lit353, Lit323);
        }
        subscriptionVar.Spacer2 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit378, Lit379, lambda$Fn53), consumer);
        } else {
            subscriptionVar.addToComponents(Lit0, Lit380, Lit379, lambda$Fn54);
        }
        subscriptionVar.vaWeb = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit381, Lit374, lambda$Fn55), consumer);
        } else {
            subscriptionVar.addToComponents(Lit0, Lit383, Lit374, lambda$Fn56);
        }
        subscriptionVar.Horizontal_Arrangement26 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit374, Lit384, Lit385, lambda$Fn57), consumer);
        } else {
            subscriptionVar.addToComponents(Lit374, Lit386, Lit385, lambda$Fn58);
        }
        subscriptionVar.Vertical_Arrangement5 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit385, Lit387, Lit388, lambda$Fn59), consumer);
        } else {
            subscriptionVar.addToComponents(Lit385, Lit389, Lit388, lambda$Fn60);
        }
        subscriptionVar.Label39 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit388, Lit390, Lit361, lambda$Fn61), consumer);
        } else {
            subscriptionVar.addToComponents(Lit388, Lit391, Lit361, lambda$Fn62);
        }
        subscriptionVar.Label43 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit388, Lit392, Lit364, lambda$Fn63), consumer);
        } else {
            subscriptionVar.addToComponents(Lit388, Lit393, Lit364, lambda$Fn64);
        }
        subscriptionVar.Button2 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit385, Lit394, Lit395, lambda$Fn65), consumer);
        } else {
            subscriptionVar.addToComponents(Lit385, Lit398, Lit395, lambda$Fn66);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit410, subscriptionVar.Button2$Click);
        } else {
            subscriptionVar.addToFormEnvironment(Lit410, subscriptionVar.Button2$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button2", "Click");
        } else {
            subscriptionVar.addToEvents(Lit395, Lit323);
        }
        subscriptionVar.Web_View1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit374, Lit411, Lit358, lambda$Fn67), consumer);
        } else {
            subscriptionVar.addToComponents(Lit374, Lit413, Lit358, lambda$Fn68);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit416, subscriptionVar.Web_View1$PageLoaded);
        } else {
            subscriptionVar.addToFormEnvironment(Lit416, subscriptionVar.Web_View1$PageLoaded);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Web_View1", "PageLoaded");
        } else {
            subscriptionVar.addToEvents(Lit358, Lit417);
        }
        subscriptionVar.mbtnCancel = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit374, Lit418, Lit419, lambda$Fn69), consumer);
        } else {
            subscriptionVar.addToComponents(Lit374, Lit424, Lit419, lambda$Fn70);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit426, subscriptionVar.mbtnCancel$Click);
        } else {
            subscriptionVar.addToFormEnvironment(Lit426, subscriptionVar.mbtnCancel$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "mbtnCancel", "Click");
        } else {
            subscriptionVar.addToEvents(Lit419, Lit323);
        }
        subscriptionVar.cvToast = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit427, Lit428, lambda$Fn71), consumer);
        } else {
            subscriptionVar.addToComponents(Lit0, Lit430, Lit428, lambda$Fn72);
        }
        subscriptionVar.Horizontal_Arrangement23 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit428, Lit431, Lit432, lambda$Fn73), consumer);
        } else {
            subscriptionVar.addToComponents(Lit428, Lit435, Lit432, lambda$Fn74);
        }
        subscriptionVar.Label38 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit432, Lit436, Lit437, lambda$Fn75), consumer);
        } else {
            subscriptionVar.addToComponents(Lit432, Lit439, Lit437, lambda$Fn76);
        }
        subscriptionVar.Spacer19 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit432, Lit440, Lit441, lambda$Fn77), consumer);
        } else {
            subscriptionVar.addToComponents(Lit432, Lit442, Lit441, lambda$Fn78);
        }
        subscriptionVar.lTitle_copy = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit432, Lit443, Lit444, lambda$Fn79), consumer);
        } else {
            subscriptionVar.addToComponents(Lit432, Lit446, Lit444, lambda$Fn80);
        }
        subscriptionVar.Spacer20 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit432, Lit447, Lit448, lambda$Fn81), consumer);
        } else {
            subscriptionVar.addToComponents(Lit432, Lit449, Lit448, lambda$Fn82);
        }
        subscriptionVar.Rating1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit450, Lit451, Boolean.FALSE), consumer);
        } else {
            subscriptionVar.addToComponents(Lit0, Lit452, Lit451, Boolean.FALSE);
        }
        subscriptionVar.TinyDBLogin = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit453, Lit111, lambda$Fn83), consumer);
        } else {
            subscriptionVar.addToComponents(Lit0, Lit455, Lit111, lambda$Fn84);
        }
        subscriptionVar.Device_Info1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit456, Lit457, Boolean.FALSE), consumer);
        } else {
            subscriptionVar.addToComponents(Lit0, Lit458, Lit457, Boolean.FALSE);
        }
        subscriptionVar.RegEx1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit459, Lit460, Boolean.FALSE), consumer);
        } else {
            subscriptionVar.addToComponents(Lit0, Lit461, Lit460, Boolean.FALSE);
        }
        subscriptionVar.Clock1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit462, Lit280, lambda$Fn85), consumer);
        } else {
            subscriptionVar.addToComponents(Lit0, Lit465, Lit280, lambda$Fn86);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit466, subscriptionVar.Clock1$Timer);
        } else {
            subscriptionVar.addToFormEnvironment(Lit466, subscriptionVar.Clock1$Timer);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Clock1", "Timer");
        } else {
            subscriptionVar.addToEvents(Lit280, Lit467);
        }
        subscriptionVar.Web1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit468, Lit173, Boolean.FALSE), consumer);
        } else {
            subscriptionVar.addToComponents(Lit0, Lit469, Lit173, Boolean.FALSE);
        }
        subscriptionVar.Security1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit470, Lit219, Boolean.FALSE), consumer);
        } else {
            subscriptionVar.addToComponents(Lit0, Lit471, Lit219, Boolean.FALSE);
        }
        subscriptionVar.DynamicComponents1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit472, Lit124, Boolean.FALSE), consumer);
        } else {
            subscriptionVar.addToComponents(Lit0, Lit473, Lit124, Boolean.FALSE);
        }
        subscriptionVar.DevsTool1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit474, Lit399, lambda$Fn87), consumer);
        } else {
            subscriptionVar.addToComponents(Lit0, Lit476, Lit399, lambda$Fn88);
        }
        subscriptionVar.Notifier1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit477, Lit478, Boolean.FALSE), consumer);
        } else {
            subscriptionVar.addToComponents(Lit0, Lit479, Lit478, Boolean.FALSE);
        }
        subscriptionVar.AlphaDialog1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit480, Lit371, Boolean.FALSE), consumer);
        } else {
            subscriptionVar.addToComponents(Lit0, Lit481, Lit371, Boolean.FALSE);
        }
        subscriptionVar.Activity_Starter1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit482, Lit483, Boolean.FALSE), consumer);
        } else {
            subscriptionVar.addToComponents(Lit0, Lit484, Lit483, Boolean.FALSE);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit505, subscriptionVar.Activity_Starter1$AfterActivity);
        } else {
            subscriptionVar.addToFormEnvironment(Lit505, subscriptionVar.Activity_Starter1$AfterActivity);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Activity_Starter1", "AfterActivity");
        } else {
            subscriptionVar.addToEvents(Lit483, Lit506);
        }
        subscriptionVar.Custom_Alert_Dialog1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit507, Lit500, Boolean.FALSE), consumer);
        } else {
            subscriptionVar.addToComponents(Lit0, Lit508, Lit500, Boolean.FALSE);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit509, subscriptionVar.Custom_Alert_Dialog1$ConfirmButtonClick);
        } else {
            subscriptionVar.addToFormEnvironment(Lit509, subscriptionVar.Custom_Alert_Dialog1$ConfirmButtonClick);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Custom_Alert_Dialog1", "ConfirmButtonClick");
        } else {
            subscriptionVar.addToEvents(Lit500, Lit510);
        }
        runtime.initRuntime();
    }

    static Object lambda5() {
        return runtime.callYailPrimitive(runtime.random$Mninteger, LList.list2(Lit6, Lit7), Lit9, "random integer");
    }

    static Object lambda6() {
        ModuleMethod moduleMethod = runtime.make$Mnyail$Mnlist;
        Pair pairList1 = LList.list1(runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "<H2>FEATURES</H2>"), Lit60, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "<H2>FREE</H2>"), Lit61, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "<H2>PRO</H2>"), Lit62, "make a pair")), Lit63, "make a dictionary"));
        LList.chain1(LList.chain1(LList.chain1(LList.chain4(LList.chain4(pairList1, runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "<font color=green>&#xf362; RealTime Data</font>"), Lit64, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "&#x2713;"), Lit65, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "&#x2713;"), Lit66, "make a pair")), Lit67, "make a dictionary"), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "&#xf201; Charts"), Lit68, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "&#x2713;"), Lit69, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "&#x2713;"), Lit70, "make a pair")), Lit71, "make a dictionary"), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "&#xf0f3; Alerts (coming soon)"), Lit72, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "&#x2717;"), Lit73, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "&#x2713;"), Lit74, "make a pair")), Lit75, "make a dictionary"), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "&#xf505; Stop Loss / Target"), Lit76, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "&#x2717;"), Lit77, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "&#x2713;"), Lit78, "make a pair")), Lit79, "make a dictionary")), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "&#xf021; Scanners (coming soon)"), Lit80, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "&#x2717;"), Lit81, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "&#x2713;"), Lit82, "make a pair")), Lit83, "make a dictionary"), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "&#xf187; Trading limit / day"), Lit84, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "Limited"), Lit85, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "Unlimited"), Lit86, "make a pair")), Lit87, "make a dictionary"), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "&#xf021; Back up"), Lit88, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "&#x2717;"), Lit89, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "&#x2713;"), Lit90, "make a pair")), Lit91, "make a dictionary"), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "&#xf075; Chat Support"), Lit92, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "&#x2717;"), Lit93, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "&#x2713;"), Lit94, "make a pair")), Lit95, "make a dictionary")), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "&#xf53a; Virtual Money "), Lit96, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "&#x20B9; 5,00,000"), Lit97, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "Unlimited"), Lit98, "make a pair")), Lit99, "make a dictionary")), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "&#xf200; Reports"), Lit100, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "&#x2717;"), Lit101, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "&#x2713;"), Lit102, "make a pair")), Lit103, "make a dictionary")), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.list3(runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Feature", "&#xf0a1; Advertisements"), Lit104, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Free", "&#x2713;"), Lit105, "make a pair"), runtime.callYailPrimitive(runtime.make$Mndictionary$Mnpair, LList.list2("Pro", "&#x2717;"), Lit106, "make a pair")), Lit107, "make a dictionary"));
        return runtime.callYailPrimitive(moduleMethod, pairList1, Lit108, "make a list");
    }

    /* compiled from: subscription.yail */
    public class frame extends ModuleBody {
        subscription $main;

        @Override // gnu.expr.ModuleBody
        public Object apply4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
            int i = moduleMethod.selector;
            if (i == 12) {
                this.$main.addToComponents(obj, obj2, obj3, obj4);
                return Values.empty;
            }
            if (i == 45) {
                return this.$main.subscription$ErrorOccurred(obj, obj2, obj3, obj4);
            }
            if (i == 17) {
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
            if (i != 18) {
                if (i != 29) {
                    return i != 30 ? super.apply4(moduleMethod, obj, obj2, obj3, obj4) : subscription.lambda12(obj, obj2, obj3, obj4);
                }
                return subscription.lambda10(obj, obj2, obj3, obj4);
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
        public Object apply1(ModuleMethod moduleMethod, Object obj) throws Throwable {
            int i = moduleMethod.selector;
            if (i == 3) {
                return this.$main.getSimpleName(obj);
            }
            if (i == 4) {
                try {
                    this.$main.onCreate((Bundle) obj);
                    return Values.empty;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "onCreate", 1, obj);
                }
            }
            if (i == 5) {
                this.$main.androidLogForm(obj);
                return Values.empty;
            }
            if (i == 7) {
                try {
                    return this.$main.lookupInFormEnvironment((Symbol) obj);
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "lookup-in-form-environment", 1, obj);
                }
            }
            if (i == 9) {
                try {
                    return this.$main.isBoundInFormEnvironment((Symbol) obj) ? Boolean.TRUE : Boolean.FALSE;
                } catch (ClassCastException e3) {
                    throw new WrongType(e3, "is-bound-in-form-environment", 1, obj);
                }
            }
            if (i == 35) {
                return frame0.lambda17proc(obj);
            }
            if (i == 37) {
                return frame1.lambda21proc(obj);
            }
            if (i == 92) {
                return this.$main.Web_View1$PageLoaded(obj);
            }
            if (i == 115) {
                return this.$main.Activity_Starter1$AfterActivity(obj);
            }
            if (i == 32) {
                return subscription.lambda13(obj);
            }
            if (i == 33) {
                return subscription.lambda15(obj);
            }
            switch (i) {
                case 14:
                    this.$main.addToFormDoAfterCreation(obj);
                    return Values.empty;
                case 15:
                    this.$main.sendError(obj);
                    return Values.empty;
                case 16:
                    this.$main.processException(obj);
                    return Values.empty;
                default:
                    return super.apply1(moduleMethod, obj);
            }
        }

        @Override // gnu.expr.ModuleBody
        public Object apply0(ModuleMethod moduleMethod) throws Throwable {
            switch (moduleMethod.selector) {
                case 20:
                    return subscription.lambda2();
                case 21:
                    this.$main.$define();
                    return Values.empty;
                case 22:
                    return subscription.lambda3();
                case 23:
                    return subscription.lambda4();
                case 24:
                    return subscription.lambda5();
                case 25:
                    return subscription.lambda6();
                case 26:
                    return subscription.lambda7();
                case 27:
                    return subscription.lambda9();
                case 28:
                    return subscription.lambda8();
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 37:
                case 40:
                case 41:
                case 45:
                case 92:
                default:
                    return super.apply0(moduleMethod);
                case 31:
                    return subscription.lambda11();
                case 34:
                    return subscription.lambda14();
                case 36:
                    return subscription.lambda16();
                case 38:
                    return subscription.lambda20();
                case 39:
                    return subscription.lambda19();
                case 42:
                    return subscription.lambda24();
                case 43:
                    return subscription.lambda26();
                case 44:
                    return subscription.lambda27();
                case 46:
                    return this.$main.subscription$Initialize();
                case 47:
                    return subscription.lambda28();
                case 48:
                    return subscription.lambda29();
                case 49:
                    return subscription.lambda30();
                case 50:
                    return subscription.lambda31();
                case 51:
                    return subscription.lambda32();
                case 52:
                    return subscription.lambda33();
                case 53:
                    return subscription.lambda34();
                case 54:
                    return subscription.lambda35();
                case 55:
                    return subscription.lambda36();
                case 56:
                    return subscription.lambda37();
                case 57:
                    return this.$main.Label11$Click();
                case 58:
                    return subscription.lambda38();
                case 59:
                    return subscription.lambda39();
                case 60:
                    return subscription.lambda40();
                case 61:
                    return subscription.lambda41();
                case 62:
                    return subscription.lambda42();
                case 63:
                    return subscription.lambda43();
                case 64:
                    return subscription.lambda44();
                case 65:
                    return subscription.lambda45();
                case 66:
                    return subscription.lambda46();
                case 67:
                    return subscription.lambda47();
                case 68:
                    return subscription.lambda48();
                case 69:
                    return subscription.lambda49();
                case 70:
                    return subscription.lambda50();
                case 71:
                    return subscription.lambda51();
                case 72:
                    return subscription.lambda52();
                case 73:
                    return subscription.lambda53();
                case 74:
                    return this.$main.btnUpgrade$Click();
                case 75:
                    return subscription.lambda54();
                case 76:
                    return subscription.lambda55();
                case 77:
                    return subscription.lambda56();
                case 78:
                    return subscription.lambda57();
                case 79:
                    return subscription.lambda58();
                case 80:
                    return subscription.lambda59();
                case 81:
                    return subscription.lambda60();
                case 82:
                    return subscription.lambda61();
                case 83:
                    return subscription.lambda62();
                case 84:
                    return subscription.lambda63();
                case 85:
                    return subscription.lambda64();
                case 86:
                    return subscription.lambda65();
                case 87:
                    return subscription.lambda66();
                case 88:
                    return subscription.lambda67();
                case 89:
                    return this.$main.Button2$Click();
                case 90:
                    return subscription.lambda68();
                case 91:
                    return subscription.lambda69();
                case 93:
                    return subscription.lambda70();
                case 94:
                    return subscription.lambda71();
                case 95:
                    return this.$main.mbtnCancel$Click();
                case 96:
                    return subscription.lambda72();
                case 97:
                    return subscription.lambda73();
                case 98:
                    return subscription.lambda74();
                case 99:
                    return subscription.lambda75();
                case 100:
                    return subscription.lambda76();
                case 101:
                    return subscription.lambda77();
                case 102:
                    return subscription.lambda78();
                case 103:
                    return subscription.lambda79();
                case 104:
                    return subscription.lambda80();
                case 105:
                    return subscription.lambda81();
                case 106:
                    return subscription.lambda82();
                case 107:
                    return subscription.lambda83();
                case 108:
                    return subscription.lambda84();
                case 109:
                    return subscription.lambda85();
                case 110:
                    return subscription.lambda86();
                case 111:
                    return subscription.lambda87();
                case 112:
                    return this.$main.Clock1$Timer();
                case 113:
                    return subscription.lambda88();
                case 114:
                    return subscription.lambda89();
            }
        }

        @Override // gnu.expr.ModuleBody
        public Object applyN(ModuleMethod moduleMethod, Object[] objArr) {
            int i = moduleMethod.selector;
            return i != 40 ? i != 41 ? super.applyN(moduleMethod, objArr) : subscription.lambda25(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]) : subscription.lambda23(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]);
        }

        @Override // gnu.expr.ModuleBody
        public int matchN(ModuleMethod moduleMethod, Object[] objArr, CallContext callContext) {
            int i = moduleMethod.selector;
            if (i != 40 && i != 41) {
                return super.matchN(moduleMethod, objArr, callContext);
            }
            callContext.values = objArr;
            callContext.proc = moduleMethod;
            callContext.pc = 5;
            return 0;
        }

        @Override // gnu.expr.ModuleBody
        public int match0(ModuleMethod moduleMethod, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 20:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 21:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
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
                case 30:
                case 32:
                case 33:
                case 35:
                case 37:
                case 40:
                case 41:
                case 45:
                case 92:
                default:
                    return super.match0(moduleMethod, callContext);
                case 31:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 34:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 36:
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
                case 87:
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
                case 90:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 91:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 93:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 94:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 95:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 96:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 97:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 98:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 99:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 100:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 101:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 102:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 103:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 104:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 105:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 106:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 107:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 108:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 109:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 110:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 111:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 112:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 113:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 114:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
            }
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            int i = moduleMethod.selector;
            if (i == 3) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 4) {
                if (!(obj instanceof subscription)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 5) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 7) {
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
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
            if (i == 35) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 37) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 92) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 115) {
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
            switch (i) {
                case 14:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 15:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 16:
                    if (!(obj instanceof subscription)) {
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
            if (i == 6) {
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i == 7) {
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i == 10) {
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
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
            if (i == 13) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i == 19) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i != 116) {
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
            if (i == 12) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
            }
            if (i == 45) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
            }
            if (i == 17) {
                if (!(obj instanceof subscription)) {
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
            if (i == 18) {
                if (!(obj instanceof subscription)) {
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
            if (i == 29) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
            }
            if (i != 30) {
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
            if (i == 6) {
                try {
                    this.$main.addToFormEnvironment((Symbol) obj, obj2);
                    return Values.empty;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "add-to-form-environment", 1, obj);
                }
            }
            if (i == 7) {
                try {
                    return this.$main.lookupInFormEnvironment((Symbol) obj, obj2);
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "lookup-in-form-environment", 1, obj);
                }
            }
            if (i == 10) {
                try {
                    this.$main.addToGlobalVarEnvironment((Symbol) obj, obj2);
                    return Values.empty;
                } catch (ClassCastException e3) {
                    throw new WrongType(e3, "add-to-global-var-environment", 1, obj);
                }
            }
            if (i == 11) {
                this.$main.addToEvents(obj, obj2);
                return Values.empty;
            }
            if (i != 13) {
                return i != 19 ? i != 116 ? super.apply2(moduleMethod, obj, obj2) : this.$main.Custom_Alert_Dialog1$ConfirmButtonClick(obj, obj2) : this.$main.lookupHandler(obj, obj2);
            }
            this.$main.addToGlobalVars(obj, obj2);
            return Values.empty;
        }
    }

    static Object lambda7() {
        runtime.setAndCoerceProperty$Ex(Lit0, Lit110, runtime.callComponentMethod(Lit111, Lit112, LList.list2("Level1BG", Lit113), Lit114), Lit115);
        runtime.setAndCoerceProperty$Ex(Lit116, Lit110, runtime.callComponentMethod(Lit111, Lit112, LList.list2("Level1BG", Lit113), Lit117), Lit115);
        return runtime.setAndCoerceProperty$Ex(Lit118, Lit110, runtime.callComponentMethod(Lit111, Lit112, LList.list2("Level2BG", Lit113), Lit119), Lit115);
    }

    static Procedure lambda8() {
        return lambda$Fn8;
    }

    static Object lambda9() {
        runtime.setAndCoerceProperty$Ex(Lit0, Lit110, runtime.callComponentMethod(Lit111, Lit112, LList.list2("Level1BG", Lit113), Lit120), Lit115);
        runtime.setAndCoerceProperty$Ex(Lit116, Lit110, runtime.callComponentMethod(Lit111, Lit112, LList.list2("Level1BG", Lit113), Lit121), Lit115);
        return runtime.setAndCoerceProperty$Ex(Lit118, Lit110, runtime.callComponentMethod(Lit111, Lit112, LList.list2("Level2BG", Lit113), Lit122), Lit115);
    }

    static Object lambda10(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        SimpleSymbol simpleSymbol = Lit124;
        SimpleSymbol simpleSymbol2 = Lit125;
        Object objSignalRuntimeError = obj;
        if (objSignalRuntimeError instanceof Package) {
            objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit126), " is not bound in the current context"), "Unbound Variable");
        }
        boolean z = obj2 instanceof Package;
        runtime.callComponentMethod(simpleSymbol, simpleSymbol2, LList.list3(objSignalRuntimeError, runtime.lookupInCurrentFormEnvironment(Lit127), z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit128), " is not bound in the current context"), "Unbound Variable") : obj2), Lit129);
        SimpleSymbol simpleSymbol3 = Lit124;
        runtime.callComponentMethod(simpleSymbol3, Lit130, LList.list3(runtime.callComponentMethod(simpleSymbol3, Lit131, LList.list1(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit128), " is not bound in the current context"), "Unbound Variable") : obj2), Lit132), "FontTypeface", "9"), Lit133);
        SimpleSymbol simpleSymbol4 = Lit124;
        runtime.callComponentMethod(simpleSymbol4, Lit130, LList.list3(runtime.callComponentMethod(simpleSymbol4, Lit131, LList.list1(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit128), " is not bound in the current context"), "Unbound Variable") : obj2), Lit134), "HTMLFormat", Boolean.TRUE), Lit135);
        Object objCallComponentMethod = runtime.callComponentMethod(Lit124, Lit131, LList.list1(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit128), " is not bound in the current context"), "Unbound Variable") : obj2), Lit136);
        SimpleSymbol simpleSymbol5 = Lit137;
        SimpleSymbol simpleSymbol6 = Lit138;
        Object objSignalRuntimeError2 = obj4;
        if (objSignalRuntimeError2 instanceof Package) {
            objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit139), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.setAndCoercePropertyAndCheck$Ex(objCallComponentMethod, simpleSymbol5, simpleSymbol6, objSignalRuntimeError2, Lit115);
        runtime.setAndCoercePropertyAndCheck$Ex(runtime.callComponentMethod(Lit124, Lit131, LList.list1(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit128), " is not bound in the current context"), "Unbound Variable") : obj2), Lit140), Lit137, Lit141, Lit142, Lit115);
        runtime.setAndCoercePropertyAndCheck$Ex(runtime.callComponentMethod(Lit124, Lit131, LList.list1(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit128), " is not bound in the current context"), "Unbound Variable") : obj2), Lit143), Lit137, Lit144, Lit145, Lit115);
        Object objCallComponentMethod2 = runtime.callComponentMethod(Lit124, Lit131, LList.list1(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit128), " is not bound in the current context"), "Unbound Variable") : obj2), Lit146);
        SimpleSymbol simpleSymbol7 = Lit137;
        SimpleSymbol simpleSymbol8 = Lit147;
        Object objSignalRuntimeError3 = obj3;
        if (objSignalRuntimeError3 instanceof Package) {
            objSignalRuntimeError3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit148), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.setAndCoercePropertyAndCheck$Ex(objCallComponentMethod2, simpleSymbol7, simpleSymbol8, objSignalRuntimeError3, Lit149);
    }

    static Procedure lambda11() {
        return lambda$Fn11;
    }

    static Object lambda12(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        SimpleSymbol simpleSymbol = Lit124;
        SimpleSymbol simpleSymbol2 = Lit125;
        Object objSignalRuntimeError = obj;
        if (objSignalRuntimeError instanceof Package) {
            objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit126), " is not bound in the current context"), "Unbound Variable");
        }
        boolean z = obj2 instanceof Package;
        runtime.callComponentMethod(simpleSymbol, simpleSymbol2, LList.list3(objSignalRuntimeError, runtime.lookupInCurrentFormEnvironment(Lit127), z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit128), " is not bound in the current context"), "Unbound Variable") : obj2), Lit150);
        SimpleSymbol simpleSymbol3 = Lit124;
        runtime.callComponentMethod(simpleSymbol3, Lit130, LList.list3(runtime.callComponentMethod(simpleSymbol3, Lit131, LList.list1(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit128), " is not bound in the current context"), "Unbound Variable") : obj2), Lit151), "FontTypeface", "9"), Lit152);
        SimpleSymbol simpleSymbol4 = Lit124;
        runtime.callComponentMethod(simpleSymbol4, Lit130, LList.list3(runtime.callComponentMethod(simpleSymbol4, Lit131, LList.list1(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit128), " is not bound in the current context"), "Unbound Variable") : obj2), Lit153), "HTMLFormat", Boolean.TRUE), Lit154);
        Object objCallComponentMethod = runtime.callComponentMethod(Lit124, Lit131, LList.list1(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit128), " is not bound in the current context"), "Unbound Variable") : obj2), Lit155);
        SimpleSymbol simpleSymbol5 = Lit137;
        SimpleSymbol simpleSymbol6 = Lit138;
        Object objSignalRuntimeError2 = obj4;
        if (objSignalRuntimeError2 instanceof Package) {
            objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit139), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.setAndCoercePropertyAndCheck$Ex(objCallComponentMethod, simpleSymbol5, simpleSymbol6, objSignalRuntimeError2, Lit115);
        runtime.setAndCoercePropertyAndCheck$Ex(runtime.callComponentMethod(Lit124, Lit131, LList.list1(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit128), " is not bound in the current context"), "Unbound Variable") : obj2), Lit156), Lit137, Lit141, Lit142, Lit115);
        runtime.setAndCoercePropertyAndCheck$Ex(runtime.callComponentMethod(Lit124, Lit131, LList.list1(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit128), " is not bound in the current context"), "Unbound Variable") : obj2), Lit157), Lit137, Lit144, Lit145, Lit115);
        Object objCallComponentMethod2 = runtime.callComponentMethod(Lit124, Lit131, LList.list1(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit128), " is not bound in the current context"), "Unbound Variable") : obj2), Lit158);
        SimpleSymbol simpleSymbol7 = Lit137;
        SimpleSymbol simpleSymbol8 = Lit147;
        Object objSignalRuntimeError3 = obj3;
        if (objSignalRuntimeError3 instanceof Package) {
            objSignalRuntimeError3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit148), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.setAndCoercePropertyAndCheck$Ex(objCallComponentMethod2, simpleSymbol7, simpleSymbol8, objSignalRuntimeError3, Lit149);
    }

    /* compiled from: subscription.yail */
    public class frame0 extends ModuleBody {
        Object $id;
        Object $json;
        final ModuleMethod proc$Fn17 = new ModuleMethod(this, 1, subscription.Lit195, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) throws Throwable {
            if (moduleMethod.selector != 1) {
                return super.apply1(moduleMethod, obj);
            }
            lambda18proc(obj);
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

        public static Object lambda17proc(Object obj) {
            SimpleSymbol simpleSymbol = subscription.Lit124;
            SimpleSymbol simpleSymbol2 = subscription.Lit168;
            if (obj instanceof Package) {
                obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(subscription.Lit169), " is not bound in the current context"), "Unbound Variable");
            }
            return runtime.callComponentMethod(simpleSymbol, simpleSymbol2, LList.list1(obj), subscription.Lit170);
        }

        public void lambda18proc(Object obj) throws Throwable {
            char c;
            char c2;
            SimpleSymbol simpleSymbol = subscription.Lit173;
            SimpleSymbol simpleSymbol2 = subscription.Lit174;
            Object objSignalRuntimeError = obj;
            if (objSignalRuntimeError instanceof Package) {
                objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(subscription.Lit169), " is not bound in the current context"), "Unbound Variable");
            }
            this.$json = runtime.callComponentMethod(simpleSymbol, simpleSymbol2, LList.list1(objSignalRuntimeError), subscription.Lit175);
            ApplyToArgs applyToArgs = Scheme.applyToArgs;
            Object[] objArr = new Object[5];
            objArr[0] = runtime.lookupGlobalVarInCurrentFormEnvironment(subscription.Lit123, runtime.$Stthe$Mnnull$Mnvalue$St);
            objArr[1] = runtime.lookupInCurrentFormEnvironment(subscription.Lit176);
            ModuleMethod moduleMethod = strings.string$Mnappend;
            Object objSignalRuntimeError2 = this.$id;
            if (objSignalRuntimeError2 instanceof Package) {
                objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(subscription.Lit128), " is not bound in the current context"), "Unbound Variable");
            }
            objArr[2] = runtime.callYailPrimitive(moduleMethod, LList.list2("D", objSignalRuntimeError2), subscription.Lit177, "join");
            ModuleMethod moduleMethod2 = runtime.yail$Mndictionary$Mnlookup;
            Object objSignalRuntimeError3 = this.$json;
            if (objSignalRuntimeError3 instanceof Package) {
                objSignalRuntimeError3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(subscription.Lit178), " is not bound in the current context"), "Unbound Variable");
            }
            objArr[3] = runtime.callYailPrimitive(moduleMethod2, LList.list3("Feature", objSignalRuntimeError3, "NF"), subscription.Lit179, "dictionary lookup");
            objArr[4] = subscription.Lit180;
            applyToArgs.applyN(objArr);
            ApplyToArgs applyToArgs2 = Scheme.applyToArgs;
            Object[] objArr2 = new Object[5];
            objArr2[0] = runtime.lookupGlobalVarInCurrentFormEnvironment(subscription.Lit123, runtime.$Stthe$Mnnull$Mnvalue$St);
            objArr2[1] = runtime.lookupInCurrentFormEnvironment(subscription.Lit181);
            ModuleMethod moduleMethod3 = strings.string$Mnappend;
            Object objSignalRuntimeError4 = this.$id;
            if (objSignalRuntimeError4 instanceof Package) {
                c = 2;
                objSignalRuntimeError4 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(subscription.Lit128), " is not bound in the current context"), "Unbound Variable");
            } else {
                c = 2;
            }
            objArr2[c] = runtime.callYailPrimitive(moduleMethod3, LList.list2("F", objSignalRuntimeError4), subscription.Lit182, "join");
            ModuleMethod moduleMethod4 = runtime.yail$Mndictionary$Mnlookup;
            Object objSignalRuntimeError5 = this.$json;
            if (objSignalRuntimeError5 instanceof Package) {
                Object[] objArr3 = new Object[3];
                objArr3[0] = "The variable ";
                objArr3[1] = runtime.getDisplayRepresentation(subscription.Lit178);
                objArr3[c] = " is not bound in the current context";
                objSignalRuntimeError5 = runtime.signalRuntimeError(strings.stringAppend(objArr3), "Unbound Variable");
            }
            objArr2[3] = runtime.callYailPrimitive(moduleMethod4, LList.list3("Free", objSignalRuntimeError5, "NF"), subscription.Lit183, "dictionary lookup");
            objArr2[4] = subscription.Lit113;
            applyToArgs2.applyN(objArr2);
            ApplyToArgs applyToArgs3 = Scheme.applyToArgs;
            Object[] objArr4 = new Object[5];
            objArr4[0] = runtime.lookupGlobalVarInCurrentFormEnvironment(subscription.Lit123, runtime.$Stthe$Mnnull$Mnvalue$St);
            objArr4[1] = runtime.lookupInCurrentFormEnvironment(subscription.Lit184);
            ModuleMethod moduleMethod5 = strings.string$Mnappend;
            Object objSignalRuntimeError6 = this.$id;
            if (objSignalRuntimeError6 instanceof Package) {
                c2 = 2;
                objSignalRuntimeError6 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(subscription.Lit128), " is not bound in the current context"), "Unbound Variable");
            } else {
                c2 = 2;
            }
            objArr4[c2] = runtime.callYailPrimitive(moduleMethod5, LList.list2("P", objSignalRuntimeError6), subscription.Lit185, "join");
            ModuleMethod moduleMethod6 = runtime.yail$Mndictionary$Mnlookup;
            Object objSignalRuntimeError7 = this.$json;
            if (objSignalRuntimeError7 instanceof Package) {
                Object[] objArr5 = new Object[3];
                objArr5[0] = "The variable ";
                objArr5[1] = runtime.getDisplayRepresentation(subscription.Lit178);
                objArr5[c2] = " is not bound in the current context";
                objSignalRuntimeError7 = runtime.signalRuntimeError(strings.stringAppend(objArr5), "Unbound Variable");
            }
            objArr4[3] = runtime.callYailPrimitive(moduleMethod6, LList.list3("Pro", objSignalRuntimeError7, "NF"), subscription.Lit186, "dictionary lookup");
            objArr4[4] = subscription.Lit113;
            applyToArgs3.applyN(objArr4);
            SimpleSymbol simpleSymbol3 = subscription.Lit124;
            SimpleSymbol simpleSymbol4 = subscription.Lit130;
            SimpleSymbol simpleSymbol5 = subscription.Lit124;
            SimpleSymbol simpleSymbol6 = subscription.Lit131;
            ModuleMethod moduleMethod7 = strings.string$Mnappend;
            Object objSignalRuntimeError8 = this.$id;
            if (objSignalRuntimeError8 instanceof Package) {
                objSignalRuntimeError8 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(subscription.Lit128), " is not bound in the current context"), "Unbound Variable");
            }
            runtime.callComponentMethod(simpleSymbol3, simpleSymbol4, LList.list3(runtime.callComponentMethod(simpleSymbol5, simpleSymbol6, LList.list1(runtime.callYailPrimitive(moduleMethod7, LList.list2("F", objSignalRuntimeError8), subscription.Lit187, "join")), subscription.Lit188), "TextAlignment", Component.CHIP_TYPE_ACTION), subscription.Lit189);
            SimpleSymbol simpleSymbol7 = subscription.Lit124;
            SimpleSymbol simpleSymbol8 = subscription.Lit130;
            SimpleSymbol simpleSymbol9 = subscription.Lit124;
            SimpleSymbol simpleSymbol10 = subscription.Lit131;
            ModuleMethod moduleMethod8 = strings.string$Mnappend;
            Object objSignalRuntimeError9 = this.$id;
            if (objSignalRuntimeError9 instanceof Package) {
                objSignalRuntimeError9 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(subscription.Lit128), " is not bound in the current context"), "Unbound Variable");
            }
            runtime.callComponentMethod(simpleSymbol7, simpleSymbol8, LList.list3(runtime.callComponentMethod(simpleSymbol9, simpleSymbol10, LList.list1(runtime.callYailPrimitive(moduleMethod8, LList.list2("P", objSignalRuntimeError9), subscription.Lit190, "join")), subscription.Lit191), "TextAlignment", Component.CHIP_TYPE_ACTION), subscription.Lit192);
            NumberCompare numberCompare = Scheme.numGrt;
            Object objSignalRuntimeError10 = this.$id;
            if (objSignalRuntimeError10 instanceof Package) {
                objSignalRuntimeError10 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(subscription.Lit128), " is not bound in the current context"), "Unbound Variable");
            }
            runtime.callYailPrimitive(numberCompare, LList.list2(objSignalRuntimeError10, subscription.Lit172), subscription.Lit193, ">");
            Boolean bool = Boolean.FALSE;
            AddOp addOp = AddOp.$Pl;
            Object objSignalRuntimeError11 = this.$id;
            if (objSignalRuntimeError11 instanceof Package) {
                objSignalRuntimeError11 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(subscription.Lit128), " is not bound in the current context"), "Unbound Variable");
            }
            this.$id = runtime.callYailPrimitive(addOp, LList.list2(objSignalRuntimeError11, subscription.Lit172), subscription.Lit194, "+");
        }
    }

    /* compiled from: subscription.yail */
    public class frame1 extends ModuleBody {
        Object $id;
        Object $json;
        final ModuleMethod proc$Fn21 = new ModuleMethod(this, 2, subscription.Lit195, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) throws Throwable {
            if (moduleMethod.selector != 2) {
                return super.apply1(moduleMethod, obj);
            }
            lambda22proc(obj);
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

        public static Object lambda21proc(Object obj) {
            SimpleSymbol simpleSymbol = subscription.Lit124;
            SimpleSymbol simpleSymbol2 = subscription.Lit168;
            if (obj instanceof Package) {
                obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(subscription.Lit169), " is not bound in the current context"), "Unbound Variable");
            }
            return runtime.callComponentMethod(simpleSymbol, simpleSymbol2, LList.list1(obj), subscription.Lit196);
        }

        public void lambda22proc(Object obj) throws Throwable {
            char c;
            char c2;
            SimpleSymbol simpleSymbol = subscription.Lit173;
            SimpleSymbol simpleSymbol2 = subscription.Lit174;
            Object objSignalRuntimeError = obj;
            if (objSignalRuntimeError instanceof Package) {
                objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(subscription.Lit169), " is not bound in the current context"), "Unbound Variable");
            }
            this.$json = runtime.callComponentMethod(simpleSymbol, simpleSymbol2, LList.list1(objSignalRuntimeError), subscription.Lit197);
            ApplyToArgs applyToArgs = Scheme.applyToArgs;
            Object[] objArr = new Object[5];
            objArr[0] = runtime.lookupGlobalVarInCurrentFormEnvironment(subscription.Lit123, runtime.$Stthe$Mnnull$Mnvalue$St);
            objArr[1] = runtime.lookupInCurrentFormEnvironment(subscription.Lit176);
            ModuleMethod moduleMethod = strings.string$Mnappend;
            Object objSignalRuntimeError2 = this.$id;
            if (objSignalRuntimeError2 instanceof Package) {
                objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(subscription.Lit128), " is not bound in the current context"), "Unbound Variable");
            }
            objArr[2] = runtime.callYailPrimitive(moduleMethod, LList.list2("D", objSignalRuntimeError2), subscription.Lit198, "join");
            ModuleMethod moduleMethod2 = runtime.yail$Mndictionary$Mnlookup;
            Object objSignalRuntimeError3 = this.$json;
            if (objSignalRuntimeError3 instanceof Package) {
                objSignalRuntimeError3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(subscription.Lit178), " is not bound in the current context"), "Unbound Variable");
            }
            objArr[3] = runtime.callYailPrimitive(moduleMethod2, LList.list3("Feature", objSignalRuntimeError3, "NF"), subscription.Lit199, "dictionary lookup");
            objArr[4] = subscription.Lit180;
            applyToArgs.applyN(objArr);
            ApplyToArgs applyToArgs2 = Scheme.applyToArgs;
            Object[] objArr2 = new Object[5];
            objArr2[0] = runtime.lookupGlobalVarInCurrentFormEnvironment(subscription.Lit123, runtime.$Stthe$Mnnull$Mnvalue$St);
            objArr2[1] = runtime.lookupInCurrentFormEnvironment(subscription.Lit181);
            ModuleMethod moduleMethod3 = strings.string$Mnappend;
            Object objSignalRuntimeError4 = this.$id;
            if (objSignalRuntimeError4 instanceof Package) {
                c = 2;
                objSignalRuntimeError4 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(subscription.Lit128), " is not bound in the current context"), "Unbound Variable");
            } else {
                c = 2;
            }
            objArr2[c] = runtime.callYailPrimitive(moduleMethod3, LList.list2("F", objSignalRuntimeError4), subscription.Lit200, "join");
            ModuleMethod moduleMethod4 = runtime.yail$Mndictionary$Mnlookup;
            Object objSignalRuntimeError5 = this.$json;
            if (objSignalRuntimeError5 instanceof Package) {
                Object[] objArr3 = new Object[3];
                objArr3[0] = "The variable ";
                objArr3[1] = runtime.getDisplayRepresentation(subscription.Lit178);
                objArr3[c] = " is not bound in the current context";
                objSignalRuntimeError5 = runtime.signalRuntimeError(strings.stringAppend(objArr3), "Unbound Variable");
            }
            objArr2[3] = runtime.callYailPrimitive(moduleMethod4, LList.list3("Free", objSignalRuntimeError5, "NF"), subscription.Lit201, "dictionary lookup");
            objArr2[4] = subscription.Lit113;
            applyToArgs2.applyN(objArr2);
            ApplyToArgs applyToArgs3 = Scheme.applyToArgs;
            Object[] objArr4 = new Object[5];
            objArr4[0] = runtime.lookupGlobalVarInCurrentFormEnvironment(subscription.Lit123, runtime.$Stthe$Mnnull$Mnvalue$St);
            objArr4[1] = runtime.lookupInCurrentFormEnvironment(subscription.Lit184);
            ModuleMethod moduleMethod5 = strings.string$Mnappend;
            Object objSignalRuntimeError6 = this.$id;
            if (objSignalRuntimeError6 instanceof Package) {
                c2 = 2;
                objSignalRuntimeError6 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(subscription.Lit128), " is not bound in the current context"), "Unbound Variable");
            } else {
                c2 = 2;
            }
            objArr4[c2] = runtime.callYailPrimitive(moduleMethod5, LList.list2("P", objSignalRuntimeError6), subscription.Lit202, "join");
            ModuleMethod moduleMethod6 = runtime.yail$Mndictionary$Mnlookup;
            Object objSignalRuntimeError7 = this.$json;
            if (objSignalRuntimeError7 instanceof Package) {
                Object[] objArr5 = new Object[3];
                objArr5[0] = "The variable ";
                objArr5[1] = runtime.getDisplayRepresentation(subscription.Lit178);
                objArr5[c2] = " is not bound in the current context";
                objSignalRuntimeError7 = runtime.signalRuntimeError(strings.stringAppend(objArr5), "Unbound Variable");
            }
            objArr4[3] = runtime.callYailPrimitive(moduleMethod6, LList.list3("Pro", objSignalRuntimeError7, "NF"), subscription.Lit203, "dictionary lookup");
            objArr4[4] = subscription.Lit113;
            applyToArgs3.applyN(objArr4);
            SimpleSymbol simpleSymbol3 = subscription.Lit124;
            SimpleSymbol simpleSymbol4 = subscription.Lit130;
            SimpleSymbol simpleSymbol5 = subscription.Lit124;
            SimpleSymbol simpleSymbol6 = subscription.Lit131;
            ModuleMethod moduleMethod7 = strings.string$Mnappend;
            Object objSignalRuntimeError8 = this.$id;
            if (objSignalRuntimeError8 instanceof Package) {
                objSignalRuntimeError8 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(subscription.Lit128), " is not bound in the current context"), "Unbound Variable");
            }
            runtime.callComponentMethod(simpleSymbol3, simpleSymbol4, LList.list3(runtime.callComponentMethod(simpleSymbol5, simpleSymbol6, LList.list1(runtime.callYailPrimitive(moduleMethod7, LList.list2("F", objSignalRuntimeError8), subscription.Lit204, "join")), subscription.Lit205), "TextAlignment", Component.CHIP_TYPE_ACTION), subscription.Lit206);
            SimpleSymbol simpleSymbol7 = subscription.Lit124;
            SimpleSymbol simpleSymbol8 = subscription.Lit130;
            SimpleSymbol simpleSymbol9 = subscription.Lit124;
            SimpleSymbol simpleSymbol10 = subscription.Lit131;
            ModuleMethod moduleMethod8 = strings.string$Mnappend;
            Object objSignalRuntimeError9 = this.$id;
            if (objSignalRuntimeError9 instanceof Package) {
                objSignalRuntimeError9 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(subscription.Lit128), " is not bound in the current context"), "Unbound Variable");
            }
            runtime.callComponentMethod(simpleSymbol7, simpleSymbol8, LList.list3(runtime.callComponentMethod(simpleSymbol9, simpleSymbol10, LList.list1(runtime.callYailPrimitive(moduleMethod8, LList.list2("P", objSignalRuntimeError9), subscription.Lit207, "join")), subscription.Lit208), "TextAlignment", Component.CHIP_TYPE_ACTION), subscription.Lit209);
            NumberCompare numberCompare = Scheme.numGrt;
            Object objSignalRuntimeError10 = this.$id;
            if (objSignalRuntimeError10 instanceof Package) {
                objSignalRuntimeError10 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(subscription.Lit128), " is not bound in the current context"), "Unbound Variable");
            }
            runtime.callYailPrimitive(numberCompare, LList.list2(objSignalRuntimeError10, subscription.Lit172), subscription.Lit210, ">");
            Boolean bool = Boolean.FALSE;
            AddOp addOp = AddOp.$Pl;
            Object objSignalRuntimeError11 = this.$id;
            if (objSignalRuntimeError11 instanceof Package) {
                objSignalRuntimeError11 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(subscription.Lit128), " is not bound in the current context"), "Unbound Variable");
            }
            this.$id = runtime.callYailPrimitive(addOp, LList.list2(objSignalRuntimeError11, subscription.Lit172), subscription.Lit211, "+");
        }
    }

    static Object lambda13(Object obj) {
        ModuleMethod moduleMethod = strings.string$Mnappend;
        ModuleMethod moduleMethod2 = runtime.string$Mnreplace$Mnall;
        ModuleMethod moduleMethod3 = runtime.string$Mnreplace$Mnall;
        if (obj instanceof Package) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit160), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callYailPrimitive(moduleMethod, LList.list3("{\"", runtime.callYailPrimitive(moduleMethod2, LList.list3(runtime.callYailPrimitive(moduleMethod3, LList.list3(obj, "&", "\",\""), Lit161, "replace all"), "=", "\":\""), Lit162, "replace all"), "\"}"), Lit163, "join");
    }

    static Procedure lambda14() {
        return lambda$Fn14;
    }

    static Object lambda15(Object obj) {
        ModuleMethod moduleMethod = strings.string$Mnappend;
        ModuleMethod moduleMethod2 = runtime.string$Mnreplace$Mnall;
        ModuleMethod moduleMethod3 = runtime.string$Mnreplace$Mnall;
        if (obj instanceof Package) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit160), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callYailPrimitive(moduleMethod, LList.list3("{\"", runtime.callYailPrimitive(moduleMethod2, LList.list3(runtime.callYailPrimitive(moduleMethod3, LList.list3(obj, "&", "\",\""), Lit164, "replace all"), "=", "\":\""), Lit165, "replace all"), "\"}"), Lit166, "join");
    }

    static Object lambda16() throws Throwable {
        frame0 frame0Var = new frame0();
        runtime.yailForEach(proc$Fn16, runtime.callComponentMethod(Lit124, Lit171, LList.Empty, LList.Empty));
        frame0Var.$id = Lit172;
        frame0Var.$json = "";
        ModuleMethod moduleMethod = frame0Var.proc$Fn17;
        return runtime.yailForEach(frame0Var.proc$Fn17, runtime.lookupGlobalVarInCurrentFormEnvironment(Lit10, runtime.$Stthe$Mnnull$Mnvalue$St));
    }

    static Procedure lambda19() {
        return lambda$Fn19;
    }

    static Object lambda20() throws Throwable {
        frame1 frame1Var = new frame1();
        runtime.yailForEach(proc$Fn20, runtime.callComponentMethod(Lit124, Lit171, LList.Empty, LList.Empty));
        frame1Var.$id = Lit172;
        frame1Var.$json = "";
        ModuleMethod moduleMethod = frame1Var.proc$Fn21;
        return runtime.yailForEach(frame1Var.proc$Fn21, runtime.lookupGlobalVarInCurrentFormEnvironment(Lit10, runtime.$Stthe$Mnnull$Mnvalue$St));
    }

    static Object lambda23(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        runtime.setAndCoerceProperty$Ex(Lit173, Lit213, runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("^[QFN\u0013\u001f\u0006\\_ANJW\u0007]FRCQV\u000eLTC\u0018POFCGBh't\u000e\u0019-813?8\"\t3z\u0016\u0015g\f\u0017ul1,+\t5\u001f8\u0006\u001f$\u0011[.+\u0019<\u001bS9\u001f>0\rW*\u001b'5\u0011\u0013\u000b\u0002@#-$C\u0010\u0003\r\u0004", "iqxjfs"), Lit214, "deobfuscate text"), Lit149);
        SimpleSymbol simpleSymbol = Lit173;
        SimpleSymbol simpleSymbol2 = Lit215;
        SimpleSymbol simpleSymbol3 = Lit216;
        ModuleMethod moduleMethod = runtime.make$Mnyail$Mnlist;
        ModuleMethod moduleMethod2 = runtime.make$Mnyail$Mnlist;
        Object objSignalRuntimeError = obj;
        if (objSignalRuntimeError instanceof Package) {
            objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit217), " is not bound in the current context"), "Unbound Variable");
        }
        Pair pairList1 = LList.list1(runtime.callYailPrimitive(moduleMethod2, LList.list2("DML", objSignalRuntimeError), Lit218, "make a list"));
        ModuleMethod moduleMethod3 = runtime.make$Mnyail$Mnlist;
        SimpleSymbol simpleSymbol4 = Lit219;
        SimpleSymbol simpleSymbol5 = Lit220;
        Object objSignalRuntimeError2 = obj2;
        if (objSignalRuntimeError2 instanceof Package) {
            objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit128), " is not bound in the current context"), "Unbound Variable");
        }
        Object objCallYailPrimitive = runtime.callYailPrimitive(moduleMethod3, LList.list2(OSOutcomeConstants.OUTCOME_ID, runtime.callComponentMethod(simpleSymbol4, simpleSymbol5, LList.list1(objSignalRuntimeError2), Lit221)), Lit222, "make a list");
        ModuleMethod moduleMethod4 = runtime.make$Mnyail$Mnlist;
        Object objSignalRuntimeError3 = obj3;
        if (objSignalRuntimeError3 instanceof Package) {
            objSignalRuntimeError3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit223), " is not bound in the current context"), "Unbound Variable");
        }
        Object objCallYailPrimitive2 = runtime.callYailPrimitive(moduleMethod4, LList.list2("sheetname", objSignalRuntimeError3), Lit224, "make a list");
        ModuleMethod moduleMethod5 = runtime.make$Mnyail$Mnlist;
        Object objSignalRuntimeError4 = obj4;
        if (objSignalRuntimeError4 instanceof Package) {
            objSignalRuntimeError4 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit225), " is not bound in the current context"), "Unbound Variable");
        }
        LList.chain1(LList.chain4(pairList1, objCallYailPrimitive, objCallYailPrimitive2, runtime.callYailPrimitive(moduleMethod5, LList.list2("columns", objSignalRuntimeError4), Lit226, "make a list"), runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list2("values", obj5 instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit227), " is not bound in the current context"), "Unbound Variable") : obj5), Lit228, "make a list")), runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list2("condition", obj6 instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit229), " is not bound in the current context"), "Unbound Variable") : obj6), Lit230, "make a list"));
        return runtime.callComponentMethod(simpleSymbol, simpleSymbol2, LList.list1(runtime.callComponentMethod(simpleSymbol, simpleSymbol3, LList.list1(runtime.callYailPrimitive(moduleMethod, pairList1, Lit231, "make a list")), Lit232)), Lit233);
    }

    static Procedure lambda24() {
        return lambda$Fn24;
    }

    static Object lambda25(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        runtime.setAndCoerceProperty$Ex(Lit173, Lit213, runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("^[QFN\u0013\u001f\u0006\\_ANJW\u0007]FRCQV\u000eLTC\u0018POFCGBh't\u000e\u0019-813?8\"\t3z\u0016\u0015g\f\u0017ul1,+\t5\u001f8\u0006\u001f$\u0011[.+\u0019<\u001bS9\u001f>0\rW*\u001b'5\u0011\u0013\u000b\u0002@#-$C\u0010\u0003\r\u0004", "iqxjfs"), Lit234, "deobfuscate text"), Lit149);
        SimpleSymbol simpleSymbol = Lit173;
        SimpleSymbol simpleSymbol2 = Lit215;
        SimpleSymbol simpleSymbol3 = Lit216;
        ModuleMethod moduleMethod = runtime.make$Mnyail$Mnlist;
        ModuleMethod moduleMethod2 = runtime.make$Mnyail$Mnlist;
        Object objSignalRuntimeError = obj;
        if (objSignalRuntimeError instanceof Package) {
            objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit217), " is not bound in the current context"), "Unbound Variable");
        }
        Pair pairList1 = LList.list1(runtime.callYailPrimitive(moduleMethod2, LList.list2("DML", objSignalRuntimeError), Lit235, "make a list"));
        ModuleMethod moduleMethod3 = runtime.make$Mnyail$Mnlist;
        SimpleSymbol simpleSymbol4 = Lit219;
        SimpleSymbol simpleSymbol5 = Lit220;
        Object objSignalRuntimeError2 = obj2;
        if (objSignalRuntimeError2 instanceof Package) {
            objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit128), " is not bound in the current context"), "Unbound Variable");
        }
        Object objCallYailPrimitive = runtime.callYailPrimitive(moduleMethod3, LList.list2(OSOutcomeConstants.OUTCOME_ID, runtime.callComponentMethod(simpleSymbol4, simpleSymbol5, LList.list1(objSignalRuntimeError2), Lit236)), Lit237, "make a list");
        ModuleMethod moduleMethod4 = runtime.make$Mnyail$Mnlist;
        Object objSignalRuntimeError3 = obj3;
        if (objSignalRuntimeError3 instanceof Package) {
            objSignalRuntimeError3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit223), " is not bound in the current context"), "Unbound Variable");
        }
        Object objCallYailPrimitive2 = runtime.callYailPrimitive(moduleMethod4, LList.list2("sheetname", objSignalRuntimeError3), Lit238, "make a list");
        ModuleMethod moduleMethod5 = runtime.make$Mnyail$Mnlist;
        Object objSignalRuntimeError4 = obj4;
        if (objSignalRuntimeError4 instanceof Package) {
            objSignalRuntimeError4 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit225), " is not bound in the current context"), "Unbound Variable");
        }
        LList.chain1(LList.chain4(pairList1, objCallYailPrimitive, objCallYailPrimitive2, runtime.callYailPrimitive(moduleMethod5, LList.list2("columns", objSignalRuntimeError4), Lit239, "make a list"), runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list2("values", obj5 instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit227), " is not bound in the current context"), "Unbound Variable") : obj5), Lit240, "make a list")), runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list2("condition", obj6 instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit229), " is not bound in the current context"), "Unbound Variable") : obj6), Lit241, "make a list"));
        return runtime.callComponentMethod(simpleSymbol, simpleSymbol2, LList.list1(runtime.callComponentMethod(simpleSymbol, simpleSymbol3, LList.list1(runtime.callYailPrimitive(moduleMethod, pairList1, Lit242, "make a list")), Lit243)), Lit244);
    }

    static Object lambda27() {
        runtime.setAndCoerceProperty$Ex(Lit0, Lit246, Lit247, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit248, Boolean.TRUE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit250, Lit251, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit252, "vt17_2", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit253, "VirtualTrading_icon.png", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit254, Lit255, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit256, Lit257, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit258, "portrait", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit259, Boolean.FALSE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit260, Boolean.TRUE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit261, Boolean.FALSE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit262, Boolean.FALSE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit263, Boolean.FALSE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit264, "Responsive", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit265, "vt_splash.png", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit266, Lit267, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit268, Boolean.FALSE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit269, "31", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit270, "ScrContact", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit271, Boolean.FALSE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit272, Lit273, Lit115);
        return runtime.setAndCoerceProperty$Ex(Lit0, Lit274, "2.0.48", Lit149);
    }

    public Object subscription$ErrorOccurred(Object obj, Object obj2, Object obj3, Object obj4) {
        runtime.sanitizeComponentData(obj);
        runtime.sanitizeComponentData(obj2);
        Object objSanitizeComponentData = runtime.sanitizeComponentData(obj3);
        runtime.sanitizeComponentData(obj4);
        runtime.setThisForm();
        ModuleMethod moduleMethod = runtime.yail$Mnlist$Mnmember$Qu;
        if (objSanitizeComponentData instanceof Package) {
            objSanitizeComponentData = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit275), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callYailPrimitive(moduleMethod, LList.list2(objSanitizeComponentData, runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("1101,1102,1103,1104,1105,1106"), Lit276, "list from csv row")), Lit277, "is in list?") != Boolean.FALSE ? Boolean.FALSE : Values.empty;
    }

    public Object subscription$Initialize() {
        runtime.setThisForm();
        return runtime.setAndCoerceProperty$Ex(Lit280, Lit281, Boolean.TRUE, Lit249);
    }

    static Object lambda28() {
        runtime.setAndCoerceProperty$Ex(Lit285, Lit286, Lit287, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit285, Lit288, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit285, Lit289, "0,0,0,0", Lit149);
    }

    static Object lambda29() {
        runtime.setAndCoerceProperty$Ex(Lit285, Lit286, Lit287, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit285, Lit288, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit285, Lit289, "0,0,0,0", Lit149);
    }

    static Object lambda30() {
        runtime.setAndCoerceProperty$Ex(Lit116, Lit250, Lit251, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit116, Lit286, Lit292, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit116, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit116, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit116, Lit293, Lit292, Lit115);
    }

    static Object lambda31() {
        runtime.setAndCoerceProperty$Ex(Lit116, Lit250, Lit251, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit116, Lit286, Lit292, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit116, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit116, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit116, Lit293, Lit292, Lit115);
    }

    static Object lambda32() {
        runtime.setAndCoerceProperty$Ex(Lit118, Lit250, Lit251, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit118, Lit296, Boolean.TRUE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit118, Lit297, Lit298, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit118, Lit299, Lit300, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit118, Lit301, Lit300, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit118, Lit302, Lit298, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit118, Lit303, Lit304, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit118, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit118, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit118, Lit305, Lit300, Lit115);
        return runtime.setAndCoerceProperty$Ex(Lit118, Lit293, Lit306, Lit115);
    }

    static Object lambda33() {
        runtime.setAndCoerceProperty$Ex(Lit118, Lit250, Lit251, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit118, Lit296, Boolean.TRUE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit118, Lit297, Lit298, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit118, Lit299, Lit300, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit118, Lit301, Lit300, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit118, Lit302, Lit298, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit118, Lit303, Lit304, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit118, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit118, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit118, Lit305, Lit300, Lit115);
        return runtime.setAndCoerceProperty$Ex(Lit118, Lit293, Lit306, Lit115);
    }

    static Object lambda34() {
        runtime.setAndCoerceProperty$Ex(Lit309, Lit310, Lit311, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit309, Lit110, Lit312, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit309, Lit286, Lit313, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit309, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit309, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit309, Lit293, Lit292, Lit115);
    }

    static Object lambda35() {
        runtime.setAndCoerceProperty$Ex(Lit309, Lit310, Lit311, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit309, Lit110, Lit312, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit309, Lit286, Lit313, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit309, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit309, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit309, Lit293, Lit292, Lit115);
    }

    static Object lambda36() {
        runtime.setAndCoerceProperty$Ex(Lit127, Lit144, Lit287, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit127, Lit316, Lit317, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit127, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit127, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit127, Lit147, "arrow_back", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit127, Lit318, Lit172, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit127, Lit138, Lit319, Lit115);
        return runtime.setAndCoerceProperty$Ex(Lit127, Lit293, Lit320, Lit115);
    }

    static Object lambda37() {
        runtime.setAndCoerceProperty$Ex(Lit127, Lit144, Lit287, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit127, Lit316, Lit317, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit127, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit127, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit127, Lit147, "arrow_back", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit127, Lit318, Lit172, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit127, Lit138, Lit319, Lit115);
        return runtime.setAndCoerceProperty$Ex(Lit127, Lit293, Lit320, Lit115);
    }

    public Object Label11$Click() {
        runtime.setThisForm();
        return runtime.callYailPrimitive(runtime.close$Mnscreen, LList.Empty, LList.Empty, "close screen");
    }

    static Object lambda38() {
        runtime.setAndCoerceProperty$Ex(Lit325, Lit326, Boolean.TRUE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit325, Lit288, "10,10,10,10", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit325, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit325, Lit147, "\tBecome our PRO member", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit325, Lit138, Lit327, Lit115);
        return runtime.setAndCoerceProperty$Ex(Lit325, Lit293, Lit292, Lit115);
    }

    static Object lambda39() {
        runtime.setAndCoerceProperty$Ex(Lit325, Lit326, Boolean.TRUE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit325, Lit288, "10,10,10,10", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit325, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit325, Lit147, "\tBecome our PRO member", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit325, Lit138, Lit327, Lit115);
        return runtime.setAndCoerceProperty$Ex(Lit325, Lit293, Lit292, Lit115);
    }

    static Object lambda40() {
        runtime.setAndCoerceProperty$Ex(Lit330, Lit286, Lit292, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit330, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit330, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit330, Lit331, "appfeatures.png", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit330, Lit293, Lit292, Lit115);
    }

    static Object lambda41() {
        runtime.setAndCoerceProperty$Ex(Lit330, Lit286, Lit292, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit330, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit330, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit330, Lit331, "appfeatures.png", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit330, Lit293, Lit292, Lit115);
    }

    static Object lambda42() {
        runtime.setAndCoerceProperty$Ex(Lit334, Lit286, Lit292, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit334, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit334, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit334, Lit335, Boolean.FALSE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit334, Lit336, Boolean.FALSE, Lit249);
        return runtime.setAndCoerceProperty$Ex(Lit334, Lit293, Lit337, Lit115);
    }

    static Object lambda43() {
        runtime.setAndCoerceProperty$Ex(Lit334, Lit286, Lit292, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit334, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit334, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit334, Lit335, Boolean.FALSE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit334, Lit336, Boolean.FALSE, Lit249);
        return runtime.setAndCoerceProperty$Ex(Lit334, Lit293, Lit337, Lit115);
    }

    static Object lambda44() {
        runtime.setAndCoerceProperty$Ex(Lit340, Lit250, Lit251, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit340, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit340, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit340, Lit336, Boolean.FALSE, Lit249);
        return runtime.setAndCoerceProperty$Ex(Lit340, Lit293, Lit292, Lit115);
    }

    static Object lambda45() {
        runtime.setAndCoerceProperty$Ex(Lit340, Lit250, Lit251, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit340, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit340, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit340, Lit336, Boolean.FALSE, Lit249);
        return runtime.setAndCoerceProperty$Ex(Lit340, Lit293, Lit292, Lit115);
    }

    static Object lambda46() {
        runtime.setAndCoerceProperty$Ex(Lit176, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit176, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit176, Lit293, Lit292, Lit115);
    }

    static Object lambda47() {
        runtime.setAndCoerceProperty$Ex(Lit176, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit176, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit176, Lit293, Lit292, Lit115);
    }

    static Object lambda48() {
        runtime.setAndCoerceProperty$Ex(Lit181, Lit110, Lit345, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit181, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit181, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit181, Lit293, Lit346, Lit115);
    }

    static Object lambda49() {
        runtime.setAndCoerceProperty$Ex(Lit181, Lit110, Lit345, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit181, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit181, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit181, Lit293, Lit346, Lit115);
    }

    static Object lambda50() {
        runtime.setAndCoerceProperty$Ex(Lit184, Lit110, Lit349, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit184, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit184, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit184, Lit293, Lit350, Lit115);
    }

    static Object lambda51() {
        runtime.setAndCoerceProperty$Ex(Lit184, Lit110, Lit349, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit184, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit184, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit184, Lit293, Lit350, Lit115);
    }

    static Object lambda52() {
        runtime.setAndCoerceProperty$Ex(Lit353, Lit110, Lit354, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit353, Lit288, "0,0,10,20", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit353, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit353, Lit147, "SUBSCRIBE PRO PLAN", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit353, Lit138, Lit355, Lit115);
        return runtime.setAndCoerceProperty$Ex(Lit353, Lit293, Lit356, Lit115);
    }

    static Object lambda53() {
        runtime.setAndCoerceProperty$Ex(Lit353, Lit110, Lit354, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit353, Lit288, "0,0,10,20", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit353, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit353, Lit147, "SUBSCRIBE PRO PLAN", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit353, Lit138, Lit355, Lit115);
        return runtime.setAndCoerceProperty$Ex(Lit353, Lit293, Lit356, Lit115);
    }

    public Object btnUpgrade$Click() throws Throwable {
        runtime.setThisForm();
        runtime.callComponentMethod(Lit358, Lit359, LList.Empty, LList.Empty);
        runtime.callComponentMethod(Lit358, Lit360, LList.Empty, LList.Empty);
        runtime.setAndCoerceProperty$Ex(Lit361, Lit147, runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("\tEmail id: ", runtime.callComponentMethod(Lit111, Lit112, LList.list2("EMAIL", ""), Lit362)), Lit363, "join"), Lit149);
        runtime.setAndCoerceProperty$Ex(Lit364, Lit147, runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("\tMobile: ", runtime.callComponentMethod(Lit111, Lit112, LList.list2("MOBILE", ""), Lit365)), Lit366, "join"), Lit149);
        runtime.callComponentMethod(Lit358, Lit367, LList.list1(runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("https://payments-kavkrishapps.web.app/?email=", runtime.callComponentMethod(Lit111, Lit112, LList.list2("EMAIL", ""), Lit368)), Lit369, "join")), Lit370);
        runtime.setAndCoerceProperty$Ex(Lit371, Lit372, Boolean.FALSE, Lit249);
        runtime.callComponentMethod(Lit371, Lit373, LList.list2(runtime.lookupInCurrentFormEnvironment(Lit374), Boolean.TRUE), Lit375);
        return runtime.callComponentMethod(Lit371, Lit376, LList.Empty, LList.Empty);
    }

    static Object lambda54() {
        runtime.setAndCoerceProperty$Ex(Lit379, Lit286, Lit287, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit379, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit379, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit379, Lit336, Boolean.FALSE, Lit249);
    }

    static Object lambda55() {
        runtime.setAndCoerceProperty$Ex(Lit379, Lit286, Lit287, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit379, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit379, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit379, Lit336, Boolean.FALSE, Lit249);
    }

    static Object lambda56() {
        runtime.setAndCoerceProperty$Ex(Lit374, Lit250, Lit251, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit374, Lit110, Lit382, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit374, Lit286, Lit292, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit374, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit374, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit374, Lit336, Boolean.FALSE, Lit249);
        return runtime.setAndCoerceProperty$Ex(Lit374, Lit293, Lit292, Lit115);
    }

    static Object lambda57() {
        runtime.setAndCoerceProperty$Ex(Lit374, Lit250, Lit251, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit374, Lit110, Lit382, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit374, Lit286, Lit292, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit374, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit374, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit374, Lit336, Boolean.FALSE, Lit249);
        return runtime.setAndCoerceProperty$Ex(Lit374, Lit293, Lit292, Lit115);
    }

    static Object lambda58() {
        runtime.setAndCoerceProperty$Ex(Lit385, Lit310, Lit311, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit385, Lit288, "0,0,5,5", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit385, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit385, Lit336, Boolean.FALSE, Lit249);
        return runtime.setAndCoerceProperty$Ex(Lit385, Lit293, Lit292, Lit115);
    }

    static Object lambda59() {
        runtime.setAndCoerceProperty$Ex(Lit385, Lit310, Lit311, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit385, Lit288, "0,0,5,5", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit385, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit385, Lit336, Boolean.FALSE, Lit249);
        return runtime.setAndCoerceProperty$Ex(Lit385, Lit293, Lit292, Lit115);
    }

    static Object lambda60() {
        runtime.setAndCoerceProperty$Ex(Lit388, Lit250, Lit251, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit388, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit388, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit388, Lit293, Lit292, Lit115);
    }

    static Object lambda61() {
        runtime.setAndCoerceProperty$Ex(Lit388, Lit250, Lit251, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit388, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit388, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit388, Lit293, Lit292, Lit115);
    }

    static Object lambda62() {
        runtime.setAndCoerceProperty$Ex(Lit361, Lit288, "10,0,5,5", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit361, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit361, Lit293, Lit292, Lit115);
    }

    static Object lambda63() {
        runtime.setAndCoerceProperty$Ex(Lit361, Lit288, "10,0,5,5", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit361, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit361, Lit293, Lit292, Lit115);
    }

    static Object lambda64() {
        runtime.setAndCoerceProperty$Ex(Lit364, Lit288, "10,0,5,5", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit364, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit364, Lit293, Lit292, Lit115);
    }

    static Object lambda65() {
        runtime.setAndCoerceProperty$Ex(Lit364, Lit288, "10,0,5,5", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit364, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit364, Lit293, Lit292, Lit115);
    }

    static Object lambda66() {
        runtime.setAndCoerceProperty$Ex(Lit395, Lit110, Lit396, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit395, Lit286, Lit320, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit395, Lit288, "0,0,5,5", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit395, Lit147, "Copy", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit395, Lit138, Lit397, Lit115);
    }

    static Object lambda67() {
        runtime.setAndCoerceProperty$Ex(Lit395, Lit110, Lit396, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit395, Lit286, Lit320, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit395, Lit288, "0,0,5,5", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit395, Lit147, "Copy", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit395, Lit138, Lit397, Lit115);
    }

    public Object Button2$Click() throws Throwable {
        runtime.setThisForm();
        runtime.callComponentMethod(Lit399, Lit400, LList.list1(runtime.callComponentMethod(Lit111, Lit112, LList.list2("EMAIL", ""), Lit401)), Lit402);
        runtime.callComponentMethod(Lit358, Lit403, LList.list1(runtime.callYailPrimitive(strings.string$Mnappend, LList.list3("document.getElementsByName(\"email\")[0].value = \"", runtime.callComponentMethod(Lit111, Lit112, LList.list2("EMAIL", ""), Lit404), "\";"), Lit405, "join")), Lit406);
        return runtime.callComponentMethod(Lit358, Lit403, LList.list1(runtime.callYailPrimitive(strings.string$Mnappend, LList.list3("document.getElementsByName(\"phone\")[0].value = \"", runtime.callComponentMethod(Lit111, Lit112, LList.list2("MOBILE", ""), Lit407), "\";"), Lit408, "join")), Lit409);
    }

    static Object lambda68() {
        runtime.setAndCoerceProperty$Ex(Lit358, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit358, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit358, Lit412, Boolean.FALSE, Lit249);
    }

    static Object lambda69() {
        runtime.setAndCoerceProperty$Ex(Lit358, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit358, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit358, Lit412, Boolean.FALSE, Lit249);
    }

    public Object Web_View1$PageLoaded(Object obj) {
        runtime.sanitizeComponentData(obj);
        runtime.setThisForm();
        return runtime.callYailPrimitive(runtime.string$Mncontains, LList.list2(runtime.get$Mnproperty.apply2(Lit358, Lit414), "payu.in"), Lit415, "string contains") != Boolean.FALSE ? runtime.setAndCoerceProperty$Ex(Lit385, Lit336, Boolean.TRUE, Lit249) : Values.empty;
    }

    static Object lambda70() {
        runtime.setAndCoerceProperty$Ex(Lit419, Lit110, Lit420, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit419, Lit421, Boolean.TRUE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit419, Lit147, "Cancel", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit419, Lit138, Lit422, Lit115);
        return runtime.setAndCoerceProperty$Ex(Lit419, Lit293, Lit423, Lit115);
    }

    static Object lambda71() {
        runtime.setAndCoerceProperty$Ex(Lit419, Lit110, Lit420, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit419, Lit421, Boolean.TRUE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit419, Lit147, "Cancel", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit419, Lit138, Lit422, Lit115);
        return runtime.setAndCoerceProperty$Ex(Lit419, Lit293, Lit423, Lit115);
    }

    public Object mbtnCancel$Click() {
        runtime.setThisForm();
        return runtime.callComponentMethod(Lit371, Lit425, LList.Empty, LList.Empty);
    }

    static Object lambda72() {
        runtime.setAndCoerceProperty$Ex(Lit428, Lit250, Lit251, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit310, Lit311, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit296, Boolean.TRUE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit297, Lit298, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit299, Lit298, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit301, Lit298, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit302, Lit298, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit303, Lit300, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit429, Boolean.FALSE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit336, Boolean.FALSE, Lit249);
        return runtime.setAndCoerceProperty$Ex(Lit428, Lit293, Lit292, Lit115);
    }

    static Object lambda73() {
        runtime.setAndCoerceProperty$Ex(Lit428, Lit250, Lit251, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit310, Lit311, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit296, Boolean.TRUE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit297, Lit298, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit299, Lit298, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit301, Lit298, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit302, Lit298, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit303, Lit300, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit429, Boolean.FALSE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit428, Lit336, Boolean.FALSE, Lit249);
        return runtime.setAndCoerceProperty$Ex(Lit428, Lit293, Lit292, Lit115);
    }

    static Object lambda74() {
        runtime.setAndCoerceProperty$Ex(Lit432, Lit250, Lit251, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit432, Lit310, Lit311, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit432, Lit286, Lit433, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit432, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit432, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit432, Lit293, Lit434, Lit115);
    }

    static Object lambda75() {
        runtime.setAndCoerceProperty$Ex(Lit432, Lit250, Lit251, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit432, Lit310, Lit311, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit432, Lit286, Lit433, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit432, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit432, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit432, Lit293, Lit434, Lit115);
    }

    static Object lambda76() {
        runtime.setAndCoerceProperty$Ex(Lit437, Lit286, Lit292, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit437, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit437, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit437, Lit293, Lit438, Lit115);
    }

    static Object lambda77() {
        runtime.setAndCoerceProperty$Ex(Lit437, Lit286, Lit292, Lit115);
        runtime.setAndCoerceProperty$Ex(Lit437, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit437, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit437, Lit293, Lit438, Lit115);
    }

    static Object lambda78() {
        runtime.setAndCoerceProperty$Ex(Lit441, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit441, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit441, Lit293, Lit438, Lit115);
    }

    static Object lambda79() {
        runtime.setAndCoerceProperty$Ex(Lit441, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit441, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit441, Lit293, Lit438, Lit115);
    }

    static Object lambda80() {
        runtime.setAndCoerceProperty$Ex(Lit444, Lit445, Boolean.TRUE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit444, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit444, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit444, Lit147, "Text for Label19", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit444, Lit293, Lit292, Lit115);
    }

    static Object lambda81() {
        runtime.setAndCoerceProperty$Ex(Lit444, Lit445, Boolean.TRUE, Lit249);
        runtime.setAndCoerceProperty$Ex(Lit444, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit444, Lit289, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit444, Lit147, "Text for Label19", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit444, Lit293, Lit292, Lit115);
    }

    static Object lambda82() {
        runtime.setAndCoerceProperty$Ex(Lit448, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit448, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit448, Lit293, Lit438, Lit115);
    }

    static Object lambda83() {
        runtime.setAndCoerceProperty$Ex(Lit448, Lit288, "0,0,0,0", Lit149);
        runtime.setAndCoerceProperty$Ex(Lit448, Lit289, "0,0,0,0", Lit149);
        return runtime.setAndCoerceProperty$Ex(Lit448, Lit293, Lit438, Lit115);
    }

    static Object lambda84() {
        return runtime.setAndCoerceProperty$Ex(Lit111, Lit454, "TinyDBLogin", Lit149);
    }

    static Object lambda85() {
        return runtime.setAndCoerceProperty$Ex(Lit111, Lit454, "TinyDBLogin", Lit149);
    }

    static Object lambda86() {
        runtime.setAndCoerceProperty$Ex(Lit280, Lit281, Boolean.FALSE, Lit249);
        return runtime.setAndCoerceProperty$Ex(Lit280, Lit463, Lit464, Lit115);
    }

    static Object lambda87() {
        runtime.setAndCoerceProperty$Ex(Lit280, Lit281, Boolean.FALSE, Lit249);
        return runtime.setAndCoerceProperty$Ex(Lit280, Lit463, Lit464, Lit115);
    }

    public Object Clock1$Timer() {
        runtime.setThisForm();
        runtime.setAndCoerceProperty$Ex(Lit116, Lit336, Boolean.TRUE, Lit249);
        return runtime.setAndCoerceProperty$Ex(Lit280, Lit281, Boolean.FALSE, Lit249);
    }

    static Object lambda88() {
        return runtime.setAndCoerceProperty$Ex(Lit399, Lit475, Boolean.TRUE, Lit249);
    }

    static Object lambda89() {
        return runtime.setAndCoerceProperty$Ex(Lit399, Lit475, Boolean.TRUE, Lit249);
    }

    public Object Activity_Starter1$AfterActivity(Object obj) throws Throwable {
        SimpleSymbol simpleSymbol;
        SimpleSymbol simpleSymbol2;
        Pair pairList3;
        PairWithPosition pairWithPosition;
        Object objSanitizeComponentData = runtime.sanitizeComponentData(obj);
        runtime.setThisForm();
        SimpleSymbol simpleSymbol3 = Lit4;
        if (objSanitizeComponentData instanceof Package) {
            objSanitizeComponentData = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit485), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol3, objSanitizeComponentData);
        Object objCallComponentMethod = runtime.callComponentMethod(Lit173, Lit174, LList.list1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit486);
        boolean z = objCallComponentMethod instanceof Package;
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnlookup, LList.list3("Status", z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit487), " is not bound in the current context"), "Unbound Variable") : objCallComponentMethod, ""), Lit488, "dictionary lookup"), "SUCCESS"), Lit489, "=") != Boolean.FALSE) {
            ApplyToArgs applyToArgs = Scheme.applyToArgs;
            Object[] objArr = new Object[7];
            objArr[0] = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit212, runtime.$Stthe$Mnnull$Mnvalue$St);
            objArr[1] = "I";
            objArr[2] = runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("i46($\u001b,\n\u0019\u000b)\u0015\f4>%\u001e$%\u000b-\u0001\u0015&V\r\u001a#8\u001dS9\f\u0012\u000f?&<\"4\u001c\rH\t", "tlrcmskv"), Lit490, "deobfuscate text");
            objArr[3] = "PAID";
            objArr[4] = "Customer_Name|Mobile|transaction_id|Email|Paid_amount|Paid_on|txnid|Status";
            ModuleMethod moduleMethod = runtime.yail$Mnlist$Mnjoin$Mnwith$Mnseparator;
            ModuleMethod moduleMethod2 = runtime.make$Mnyail$Mnlist;
            Pair pairList1 = LList.list1("");
            Pair pairChain4 = LList.chain4(pairList1, runtime.callComponentMethod(Lit111, Lit112, LList.list2("MOBILE", ""), Lit491), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnlookup, LList.list3("txnRef", z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit487), " is not bound in the current context"), "Unbound Variable") : objCallComponentMethod, ""), Lit492, "dictionary lookup"), runtime.callComponentMethod(Lit111, Lit112, LList.list2("EMAIL", ""), Lit493), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit3, runtime.$Stthe$Mnnull$Mnvalue$St));
            SimpleSymbol simpleSymbol4 = Lit280;
            LList.chain1(LList.chain1(LList.chain1(pairChain4, runtime.callComponentMethod(simpleSymbol4, Lit494, LList.list2(runtime.callComponentMethod(simpleSymbol4, Lit495, LList.Empty, LList.Empty), "MM/dd/yyyy-hh:mm:ssa"), Lit496)), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnlookup, LList.list3("txnId", z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit487), " is not bound in the current context"), "Unbound Variable") : objCallComponentMethod, ""), Lit497, "dictionary lookup")), "");
            objArr[5] = runtime.callYailPrimitive(moduleMethod, LList.list2(runtime.callYailPrimitive(moduleMethod2, pairList1, Lit498, "make a list"), "|"), Lit499, "join with separator");
            objArr[6] = FirebaseAnalytics.Param.TRANSACTION_ID;
            applyToArgs.applyN(objArr);
            simpleSymbol = Lit500;
            simpleSymbol2 = Lit501;
            pairList3 = LList.list4("Payment success", "Payment successful, PRO account activated", "Ok", Boolean.TRUE);
            pairWithPosition = Lit502;
        } else {
            simpleSymbol = Lit500;
            simpleSymbol2 = Lit503;
            pairList3 = LList.list3("Payment failed", "Payment failed, any debited amount will be refunded", Boolean.TRUE);
            pairWithPosition = Lit504;
        }
        return runtime.callComponentMethod(simpleSymbol, simpleSymbol2, pairList3, pairWithPosition);
    }

    public Object Custom_Alert_Dialog1$ConfirmButtonClick(Object obj, Object obj2) {
        runtime.sanitizeComponentData(obj);
        runtime.sanitizeComponentData(obj2);
        runtime.setThisForm();
        return runtime.callComponentMethod(Lit500, Lit425, LList.Empty, LList.Empty);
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
        subscription = this;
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
