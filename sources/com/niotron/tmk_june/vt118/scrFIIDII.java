package com.niotron.tmk_june.vt118;

import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.dreamers.AlphaDialog.AlphaDialog;
import com.google.appinventor.components.common.ComponentConstants;
import com.google.appinventor.components.common.FacebookBannerSize;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.common.YaVersion;
import com.google.appinventor.components.runtime.AppInventorCompatActivity;
import com.google.appinventor.components.runtime.Button;
import com.google.appinventor.components.runtime.CheckBox;
import com.google.appinventor.components.runtime.Clock;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.DatePicker;
import com.google.appinventor.components.runtime.EventDispatcher;
import com.google.appinventor.components.runtime.FacebookBannerAd;
import com.google.appinventor.components.runtime.Form;
import com.google.appinventor.components.runtime.HandlesEventDispatching;
import com.google.appinventor.components.runtime.HorizontalArrangement;
import com.google.appinventor.components.runtime.Label;
import com.google.appinventor.components.runtime.NiotronCardView;
import com.google.appinventor.components.runtime.Notifier;
import com.google.appinventor.components.runtime.Spinner;
import com.google.appinventor.components.runtime.TinyDB;
import com.google.appinventor.components.runtime.VerticalArrangement;
import com.google.appinventor.components.runtime.VerticalScrollArrangement;
import com.google.appinventor.components.runtime.Web;
import com.google.appinventor.components.runtime.errors.PermissionException;
import com.google.appinventor.components.runtime.errors.StopBlocksExecution;
import com.google.appinventor.components.runtime.errors.YailRuntimeError;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import com.google.appinventor.components.runtime.util.RetValManager;
import com.google.appinventor.components.runtime.util.RuntimeErrorAlert;
import com.google.youngandroid.runtime;
import com.sunny.CustomWebView.CustomWebView;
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
import gnu.kawa.functions.LispEscapeFormat;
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
import kawa.Telnet;
import kawa.lang.Continuation;
import kawa.lang.Promise;
import kawa.lib.lists;
import kawa.lib.misc;
import kawa.lib.strings;
import kawa.standard.Scheme;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* compiled from: scrFIIDII.yail */
/* loaded from: classes2.dex */
public class scrFIIDII extends Form implements Runnable {
    static final SimpleSymbol Lit0;
    static final SimpleSymbol Lit1;
    static final SimpleSymbol Lit10;
    static final PairWithPosition Lit100;
    static final SimpleSymbol Lit1000;
    static final FString Lit1001;
    static final SimpleSymbol Lit1002;
    static final FString Lit1003;
    static final FString Lit1004;
    static final IntNum Lit1005;
    static final FString Lit1006;
    static final FString Lit1007;
    static final SimpleSymbol Lit1008;
    static final IntNum Lit1009;
    static final PairWithPosition Lit101;
    static final FString Lit1010;
    static final FString Lit1011;
    static final FString Lit1012;
    static final SimpleSymbol Lit1013;
    static final PairWithPosition Lit1014;
    static final SimpleSymbol Lit1015;
    static final PairWithPosition Lit1016;
    static final PairWithPosition Lit1017;
    static final SimpleSymbol Lit1018;
    static final PairWithPosition Lit1019;
    static final PairWithPosition Lit102;
    static final PairWithPosition Lit1020;
    static final PairWithPosition Lit1021;
    static final PairWithPosition Lit1022;
    static final PairWithPosition Lit1023;
    static final PairWithPosition Lit1024;
    static final PairWithPosition Lit1025;
    static final PairWithPosition Lit1026;
    static final PairWithPosition Lit1027;
    static final PairWithPosition Lit1028;
    static final PairWithPosition Lit1029;
    static final PairWithPosition Lit103;
    static final PairWithPosition Lit1030;
    static final PairWithPosition Lit1031;
    static final SimpleSymbol Lit1032;
    static final PairWithPosition Lit1033;
    static final PairWithPosition Lit1034;
    static final PairWithPosition Lit1035;
    static final PairWithPosition Lit1036;
    static final PairWithPosition Lit1037;
    static final PairWithPosition Lit1038;
    static final PairWithPosition Lit1039;
    static final SimpleSymbol Lit104;
    static final PairWithPosition Lit1040;
    static final PairWithPosition Lit1041;
    static final PairWithPosition Lit1042;
    static final PairWithPosition Lit1043;
    static final PairWithPosition Lit1044;
    static final PairWithPosition Lit1045;
    static final PairWithPosition Lit1046;
    static final SimpleSymbol Lit105;
    static final PairWithPosition Lit106;
    static final PairWithPosition Lit107;
    static final PairWithPosition Lit108;
    static final SimpleSymbol Lit109;
    static final PairWithPosition Lit11;
    static final PairWithPosition Lit110;
    static final PairWithPosition Lit111;
    static final PairWithPosition Lit112;
    static final SimpleSymbol Lit113;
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
    static final SimpleSymbol Lit126;
    static final SimpleSymbol Lit127;
    static final PairWithPosition Lit128;
    static final PairWithPosition Lit129;
    static final SimpleSymbol Lit13;
    static final PairWithPosition Lit130;
    static final PairWithPosition Lit131;
    static final PairWithPosition Lit132;
    static final SimpleSymbol Lit133;
    static final PairWithPosition Lit134;
    static final PairWithPosition Lit135;
    static final PairWithPosition Lit136;
    static final PairWithPosition Lit137;
    static final PairWithPosition Lit138;
    static final SimpleSymbol Lit139;
    static final SimpleSymbol Lit14;
    static final PairWithPosition Lit140;
    static final PairWithPosition Lit141;
    static final PairWithPosition Lit142;
    static final PairWithPosition Lit143;
    static final PairWithPosition Lit144;
    static final PairWithPosition Lit145;
    static final PairWithPosition Lit146;
    static final PairWithPosition Lit147;
    static final PairWithPosition Lit148;
    static final PairWithPosition Lit149;
    static final SimpleSymbol Lit15;
    static final PairWithPosition Lit150;
    static final SimpleSymbol Lit151;
    static final SimpleSymbol Lit152;
    static final PairWithPosition Lit153;
    static final PairWithPosition Lit154;
    static final PairWithPosition Lit155;
    static final PairWithPosition Lit156;
    static final PairWithPosition Lit157;
    static final SimpleSymbol Lit158;
    static final PairWithPosition Lit159;
    static final SimpleSymbol Lit16;
    static final PairWithPosition Lit160;
    static final PairWithPosition Lit161;
    static final PairWithPosition Lit162;
    static final PairWithPosition Lit163;
    static final SimpleSymbol Lit164;
    static final PairWithPosition Lit165;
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
    static final SimpleSymbol Lit176;
    static final SimpleSymbol Lit177;
    static final PairWithPosition Lit178;
    static final PairWithPosition Lit179;
    static final PairWithPosition Lit18;
    static final SimpleSymbol Lit180;
    static final PairWithPosition Lit181;
    static final SimpleSymbol Lit182;
    static final PairWithPosition Lit183;
    static final PairWithPosition Lit184;
    static final PairWithPosition Lit185;
    static final SimpleSymbol Lit186;
    static final PairWithPosition Lit187;
    static final PairWithPosition Lit188;
    static final PairWithPosition Lit189;
    static final SimpleSymbol Lit19;
    static final PairWithPosition Lit190;
    static final PairWithPosition Lit191;
    static final PairWithPosition Lit192;
    static final PairWithPosition Lit193;
    static final PairWithPosition Lit194;
    static final PairWithPosition Lit195;
    static final PairWithPosition Lit196;
    static final PairWithPosition Lit197;
    static final PairWithPosition Lit198;
    static final PairWithPosition Lit199;
    static final SimpleSymbol Lit2;
    static final SimpleSymbol Lit20;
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
    static final SimpleSymbol Lit21;
    static final PairWithPosition Lit210;
    static final PairWithPosition Lit211;
    static final PairWithPosition Lit212;
    static final PairWithPosition Lit213;
    static final PairWithPosition Lit214;
    static final PairWithPosition Lit215;
    static final PairWithPosition Lit216;
    static final PairWithPosition Lit217;
    static final PairWithPosition Lit218;
    static final PairWithPosition Lit219;
    static final SimpleSymbol Lit22;
    static final PairWithPosition Lit220;
    static final PairWithPosition Lit221;
    static final PairWithPosition Lit222;
    static final PairWithPosition Lit223;
    static final PairWithPosition Lit224;
    static final PairWithPosition Lit225;
    static final PairWithPosition Lit226;
    static final PairWithPosition Lit227;
    static final PairWithPosition Lit228;
    static final PairWithPosition Lit229;
    static final IntNum Lit23;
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
    static final SimpleSymbol Lit24;
    static final PairWithPosition Lit240;
    static final PairWithPosition Lit241;
    static final PairWithPosition Lit242;
    static final PairWithPosition Lit243;
    static final PairWithPosition Lit244;
    static final PairWithPosition Lit245;
    static final PairWithPosition Lit246;
    static final PairWithPosition Lit247;
    static final PairWithPosition Lit248;
    static final PairWithPosition Lit249;
    static final PairWithPosition Lit25;
    static final PairWithPosition Lit250;
    static final PairWithPosition Lit251;
    static final PairWithPosition Lit252;
    static final PairWithPosition Lit253;
    static final PairWithPosition Lit254;
    static final PairWithPosition Lit255;
    static final PairWithPosition Lit256;
    static final PairWithPosition Lit257;
    static final PairWithPosition Lit258;
    static final PairWithPosition Lit259;
    static final PairWithPosition Lit26;
    static final PairWithPosition Lit260;
    static final PairWithPosition Lit261;
    static final PairWithPosition Lit262;
    static final PairWithPosition Lit263;
    static final PairWithPosition Lit264;
    static final PairWithPosition Lit265;
    static final PairWithPosition Lit266;
    static final PairWithPosition Lit267;
    static final PairWithPosition Lit268;
    static final PairWithPosition Lit269;
    static final PairWithPosition Lit27;
    static final PairWithPosition Lit270;
    static final PairWithPosition Lit271;
    static final PairWithPosition Lit272;
    static final PairWithPosition Lit273;
    static final PairWithPosition Lit274;
    static final PairWithPosition Lit275;
    static final PairWithPosition Lit276;
    static final PairWithPosition Lit277;
    static final PairWithPosition Lit278;
    static final PairWithPosition Lit279;
    static final PairWithPosition Lit28;
    static final PairWithPosition Lit280;
    static final SimpleSymbol Lit281;
    static final SimpleSymbol Lit282;
    static final PairWithPosition Lit283;
    static final SimpleSymbol Lit284;
    static final PairWithPosition Lit285;
    static final PairWithPosition Lit286;
    static final PairWithPosition Lit287;
    static final IntNum Lit288;
    static final PairWithPosition Lit289;
    static final IntNum Lit29;
    static final PairWithPosition Lit290;
    static final PairWithPosition Lit291;
    static final PairWithPosition Lit292;
    static final PairWithPosition Lit293;
    static final PairWithPosition Lit294;
    static final SimpleSymbol Lit295;
    static final SimpleSymbol Lit296;
    static final SimpleSymbol Lit297;
    static final SimpleSymbol Lit298;
    static final PairWithPosition Lit299;
    static final SimpleSymbol Lit3;
    static final IntNum Lit30;
    static final SimpleSymbol Lit300;
    static final SimpleSymbol Lit301;
    static final PairWithPosition Lit302;
    static final PairWithPosition Lit303;
    static final SimpleSymbol Lit304;
    static final PairWithPosition Lit305;
    static final PairWithPosition Lit306;
    static final PairWithPosition Lit307;
    static final SimpleSymbol Lit308;
    static final PairWithPosition Lit309;
    static final IntNum Lit31;
    static final PairWithPosition Lit310;
    static final PairWithPosition Lit311;
    static final PairWithPosition Lit312;
    static final PairWithPosition Lit313;
    static final PairWithPosition Lit314;
    static final SimpleSymbol Lit315;
    static final SimpleSymbol Lit316;
    static final SimpleSymbol Lit317;
    static final PairWithPosition Lit318;
    static final SimpleSymbol Lit319;
    static final SimpleSymbol Lit32;
    static final PairWithPosition Lit320;
    static final PairWithPosition Lit321;
    static final SimpleSymbol Lit322;
    static final SimpleSymbol Lit323;
    static final PairWithPosition Lit324;
    static final PairWithPosition Lit325;
    static final PairWithPosition Lit326;
    static final PairWithPosition Lit327;
    static final PairWithPosition Lit328;
    static final PairWithPosition Lit329;
    static final SimpleSymbol Lit33;
    static final PairWithPosition Lit330;
    static final PairWithPosition Lit331;
    static final PairWithPosition Lit332;
    static final PairWithPosition Lit333;
    static final PairWithPosition Lit334;
    static final PairWithPosition Lit335;
    static final PairWithPosition Lit336;
    static final PairWithPosition Lit337;
    static final PairWithPosition Lit338;
    static final PairWithPosition Lit339;
    static final SimpleSymbol Lit34;
    static final PairWithPosition Lit340;
    static final SimpleSymbol Lit341;
    static final PairWithPosition Lit342;
    static final SimpleSymbol Lit343;
    static final SimpleSymbol Lit344;
    static final PairWithPosition Lit345;
    static final SimpleSymbol Lit346;
    static final PairWithPosition Lit347;
    static final SimpleSymbol Lit348;
    static final PairWithPosition Lit349;
    static final SimpleSymbol Lit35;
    static final PairWithPosition Lit350;
    static final PairWithPosition Lit351;
    static final PairWithPosition Lit352;
    static final SimpleSymbol Lit353;
    static final PairWithPosition Lit354;
    static final PairWithPosition Lit355;
    static final PairWithPosition Lit356;
    static final PairWithPosition Lit357;
    static final PairWithPosition Lit358;
    static final SimpleSymbol Lit359;
    static final SimpleSymbol Lit36;
    static final PairWithPosition Lit360;
    static final PairWithPosition Lit361;
    static final PairWithPosition Lit362;
    static final PairWithPosition Lit363;
    static final PairWithPosition Lit364;
    static final PairWithPosition Lit365;
    static final PairWithPosition Lit366;
    static final PairWithPosition Lit367;
    static final PairWithPosition Lit368;
    static final PairWithPosition Lit369;
    static final PairWithPosition Lit37;
    static final PairWithPosition Lit370;
    static final PairWithPosition Lit371;
    static final PairWithPosition Lit372;
    static final PairWithPosition Lit373;
    static final PairWithPosition Lit374;
    static final PairWithPosition Lit375;
    static final PairWithPosition Lit376;
    static final SimpleSymbol Lit377;
    static final PairWithPosition Lit378;
    static final PairWithPosition Lit379;
    static final PairWithPosition Lit38;
    static final PairWithPosition Lit380;
    static final PairWithPosition Lit381;
    static final PairWithPosition Lit382;
    static final PairWithPosition Lit383;
    static final SimpleSymbol Lit384;
    static final PairWithPosition Lit385;
    static final PairWithPosition Lit386;
    static final PairWithPosition Lit387;
    static final PairWithPosition Lit388;
    static final PairWithPosition Lit389;
    static final PairWithPosition Lit39;
    static final PairWithPosition Lit390;
    static final SimpleSymbol Lit391;
    static final PairWithPosition Lit392;
    static final PairWithPosition Lit393;
    static final PairWithPosition Lit394;
    static final PairWithPosition Lit395;
    static final PairWithPosition Lit396;
    static final PairWithPosition Lit397;
    static final SimpleSymbol Lit398;
    static final PairWithPosition Lit399;
    static final SimpleSymbol Lit4;
    static final PairWithPosition Lit40;
    static final PairWithPosition Lit400;
    static final PairWithPosition Lit401;
    static final PairWithPosition Lit402;
    static final PairWithPosition Lit403;
    static final PairWithPosition Lit404;
    static final SimpleSymbol Lit405;
    static final PairWithPosition Lit406;
    static final PairWithPosition Lit407;
    static final SimpleSymbol Lit408;
    static final SimpleSymbol Lit409;
    static final PairWithPosition Lit41;
    static final PairWithPosition Lit410;
    static final SimpleSymbol Lit411;
    static final PairWithPosition Lit412;
    static final PairWithPosition Lit413;
    static final PairWithPosition Lit414;
    static final PairWithPosition Lit415;
    static final PairWithPosition Lit416;
    static final SimpleSymbol Lit417;
    static final PairWithPosition Lit418;
    static final PairWithPosition Lit419;
    static final PairWithPosition Lit42;
    static final PairWithPosition Lit420;
    static final PairWithPosition Lit421;
    static final PairWithPosition Lit422;
    static final SimpleSymbol Lit423;
    static final PairWithPosition Lit424;
    static final PairWithPosition Lit425;
    static final PairWithPosition Lit426;
    static final PairWithPosition Lit427;
    static final PairWithPosition Lit428;
    static final PairWithPosition Lit429;
    static final SimpleSymbol Lit43;
    static final SimpleSymbol Lit430;
    static final PairWithPosition Lit431;
    static final PairWithPosition Lit432;
    static final PairWithPosition Lit433;
    static final PairWithPosition Lit434;
    static final PairWithPosition Lit435;
    static final PairWithPosition Lit436;
    static final PairWithPosition Lit437;
    static final PairWithPosition Lit438;
    static final PairWithPosition Lit439;
    static final SimpleSymbol Lit44;
    static final PairWithPosition Lit440;
    static final PairWithPosition Lit441;
    static final PairWithPosition Lit442;
    static final PairWithPosition Lit443;
    static final PairWithPosition Lit444;
    static final PairWithPosition Lit445;
    static final PairWithPosition Lit446;
    static final PairWithPosition Lit447;
    static final PairWithPosition Lit448;
    static final PairWithPosition Lit449;
    static final IntNum Lit45;
    static final PairWithPosition Lit450;
    static final PairWithPosition Lit451;
    static final PairWithPosition Lit452;
    static final PairWithPosition Lit453;
    static final PairWithPosition Lit454;
    static final PairWithPosition Lit455;
    static final PairWithPosition Lit456;
    static final PairWithPosition Lit457;
    static final PairWithPosition Lit458;
    static final PairWithPosition Lit459;
    static final PairWithPosition Lit46;
    static final PairWithPosition Lit460;
    static final PairWithPosition Lit461;
    static final PairWithPosition Lit462;
    static final PairWithPosition Lit463;
    static final PairWithPosition Lit464;
    static final PairWithPosition Lit465;
    static final PairWithPosition Lit466;
    static final PairWithPosition Lit467;
    static final PairWithPosition Lit468;
    static final PairWithPosition Lit469;
    static final PairWithPosition Lit47;
    static final PairWithPosition Lit470;
    static final PairWithPosition Lit471;
    static final PairWithPosition Lit472;
    static final PairWithPosition Lit473;
    static final PairWithPosition Lit474;
    static final PairWithPosition Lit475;
    static final PairWithPosition Lit476;
    static final PairWithPosition Lit477;
    static final PairWithPosition Lit478;
    static final PairWithPosition Lit479;
    static final SimpleSymbol Lit48;
    static final PairWithPosition Lit480;
    static final PairWithPosition Lit481;
    static final PairWithPosition Lit482;
    static final PairWithPosition Lit483;
    static final PairWithPosition Lit484;
    static final PairWithPosition Lit485;
    static final PairWithPosition Lit486;
    static final PairWithPosition Lit487;
    static final PairWithPosition Lit488;
    static final PairWithPosition Lit489;
    static final SimpleSymbol Lit49;
    static final PairWithPosition Lit490;
    static final PairWithPosition Lit491;
    static final PairWithPosition Lit492;
    static final PairWithPosition Lit493;
    static final PairWithPosition Lit494;
    static final PairWithPosition Lit495;
    static final PairWithPosition Lit496;
    static final PairWithPosition Lit497;
    static final PairWithPosition Lit498;
    static final PairWithPosition Lit499;
    static final SimpleSymbol Lit5;
    static final SimpleSymbol Lit50;
    static final PairWithPosition Lit500;
    static final PairWithPosition Lit501;
    static final PairWithPosition Lit502;
    static final PairWithPosition Lit503;
    static final PairWithPosition Lit504;
    static final PairWithPosition Lit505;
    static final PairWithPosition Lit506;
    static final PairWithPosition Lit507;
    static final PairWithPosition Lit508;
    static final SimpleSymbol Lit509;
    static final SimpleSymbol Lit51;
    static final SimpleSymbol Lit510;
    static final SimpleSymbol Lit511;
    static final SimpleSymbol Lit512;
    static final SimpleSymbol Lit513;
    static final PairWithPosition Lit514;
    static final SimpleSymbol Lit515;
    static final PairWithPosition Lit516;
    static final SimpleSymbol Lit517;
    static final PairWithPosition Lit518;
    static final SimpleSymbol Lit519;
    static final SimpleSymbol Lit52;
    static final SimpleSymbol Lit520;
    static final PairWithPosition Lit521;
    static final PairWithPosition Lit522;
    static final PairWithPosition Lit523;
    static final PairWithPosition Lit524;
    static final PairWithPosition Lit525;
    static final PairWithPosition Lit526;
    static final PairWithPosition Lit527;
    static final PairWithPosition Lit528;
    static final PairWithPosition Lit529;
    static final PairWithPosition Lit53;
    static final SimpleSymbol Lit530;
    static final SimpleSymbol Lit531;
    static final PairWithPosition Lit532;
    static final SimpleSymbol Lit533;
    static final IntNum Lit534;
    static final PairWithPosition Lit535;
    static final PairWithPosition Lit536;
    static final SimpleSymbol Lit537;
    static final PairWithPosition Lit538;
    static final PairWithPosition Lit539;
    static final IntNum Lit54;
    static final PairWithPosition Lit540;
    static final PairWithPosition Lit541;
    static final PairWithPosition Lit542;
    static final PairWithPosition Lit543;
    static final PairWithPosition Lit544;
    static final SimpleSymbol Lit545;
    static final PairWithPosition Lit546;
    static final PairWithPosition Lit547;
    static final PairWithPosition Lit548;
    static final PairWithPosition Lit549;
    static final IntNum Lit55;
    static final PairWithPosition Lit550;
    static final PairWithPosition Lit551;
    static final PairWithPosition Lit552;
    static final PairWithPosition Lit553;
    static final PairWithPosition Lit554;
    static final PairWithPosition Lit555;
    static final PairWithPosition Lit556;
    static final IntNum Lit557;
    static final PairWithPosition Lit558;
    static final PairWithPosition Lit559;
    static final SimpleSymbol Lit56;
    static final PairWithPosition Lit560;
    static final PairWithPosition Lit561;
    static final PairWithPosition Lit562;
    static final PairWithPosition Lit563;
    static final PairWithPosition Lit564;
    static final SimpleSymbol Lit565;
    static final PairWithPosition Lit566;
    static final PairWithPosition Lit567;
    static final PairWithPosition Lit568;
    static final SimpleSymbol Lit569;
    static final PairWithPosition Lit57;
    static final PairWithPosition Lit570;
    static final PairWithPosition Lit571;
    static final PairWithPosition Lit572;
    static final SimpleSymbol Lit573;
    static final PairWithPosition Lit574;
    static final PairWithPosition Lit575;
    static final SimpleSymbol Lit576;
    static final PairWithPosition Lit577;
    static final PairWithPosition Lit578;
    static final PairWithPosition Lit579;
    static final IntNum Lit58;
    static final PairWithPosition Lit580;
    static final PairWithPosition Lit581;
    static final PairWithPosition Lit582;
    static final PairWithPosition Lit583;
    static final PairWithPosition Lit584;
    static final PairWithPosition Lit585;
    static final PairWithPosition Lit586;
    static final PairWithPosition Lit587;
    static final PairWithPosition Lit588;
    static final PairWithPosition Lit589;
    static final IntNum Lit59;
    static final PairWithPosition Lit590;
    static final PairWithPosition Lit591;
    static final PairWithPosition Lit592;
    static final PairWithPosition Lit593;
    static final PairWithPosition Lit594;
    static final PairWithPosition Lit595;
    static final PairWithPosition Lit596;
    static final PairWithPosition Lit597;
    static final PairWithPosition Lit598;
    static final PairWithPosition Lit599;
    static final SimpleSymbol Lit6;
    static final SimpleSymbol Lit60;
    static final PairWithPosition Lit600;
    static final PairWithPosition Lit601;
    static final PairWithPosition Lit602;
    static final PairWithPosition Lit603;
    static final PairWithPosition Lit604;
    static final PairWithPosition Lit605;
    static final PairWithPosition Lit606;
    static final PairWithPosition Lit607;
    static final PairWithPosition Lit608;
    static final PairWithPosition Lit609;
    static final PairWithPosition Lit61;
    static final PairWithPosition Lit610;
    static final PairWithPosition Lit611;
    static final PairWithPosition Lit612;
    static final SimpleSymbol Lit613;
    static final PairWithPosition Lit614;
    static final SimpleSymbol Lit615;
    static final PairWithPosition Lit616;
    static final IntNum Lit617;
    static final PairWithPosition Lit618;
    static final SimpleSymbol Lit619;
    static final SimpleSymbol Lit62;
    static final PairWithPosition Lit620;
    static final SimpleSymbol Lit621;
    static final PairWithPosition Lit622;
    static final IntNum Lit623;
    static final PairWithPosition Lit624;
    static final IntNum Lit625;
    static final PairWithPosition Lit626;
    static final IntNum Lit627;
    static final PairWithPosition Lit628;
    static final SimpleSymbol Lit629;
    static final PairWithPosition Lit63;
    static final PairWithPosition Lit630;
    static final SimpleSymbol Lit631;
    static final SimpleSymbol Lit632;
    static final SimpleSymbol Lit633;
    static final SimpleSymbol Lit634;
    static final SimpleSymbol Lit635;
    static final SimpleSymbol Lit636;
    static final SimpleSymbol Lit637;
    static final SimpleSymbol Lit638;
    static final SimpleSymbol Lit639;
    static final PairWithPosition Lit64;
    static final PairWithPosition Lit640;
    static final IntNum Lit641;
    static final PairWithPosition Lit642;
    static final SimpleSymbol Lit643;
    static final SimpleSymbol Lit644;
    static final SimpleSymbol Lit645;
    static final SimpleSymbol Lit646;
    static final SimpleSymbol Lit647;
    static final SimpleSymbol Lit648;
    static final SimpleSymbol Lit649;
    static final PairWithPosition Lit65;
    static final SimpleSymbol Lit650;
    static final SimpleSymbol Lit651;
    static final SimpleSymbol Lit652;
    static final SimpleSymbol Lit653;
    static final PairWithPosition Lit654;
    static final PairWithPosition Lit655;
    static final PairWithPosition Lit656;
    static final PairWithPosition Lit657;
    static final PairWithPosition Lit658;
    static final PairWithPosition Lit659;
    static final SimpleSymbol Lit66;
    static final PairWithPosition Lit660;
    static final PairWithPosition Lit661;
    static final PairWithPosition Lit662;
    static final PairWithPosition Lit663;
    static final PairWithPosition Lit664;
    static final PairWithPosition Lit665;
    static final PairWithPosition Lit666;
    static final SimpleSymbol Lit667;
    static final IntNum Lit668;
    static final SimpleSymbol Lit669;
    static final SimpleSymbol Lit67;
    static final SimpleSymbol Lit670;
    static final SimpleSymbol Lit671;
    static final SimpleSymbol Lit672;
    static final IntNum Lit673;
    static final SimpleSymbol Lit674;
    static final IntNum Lit675;
    static final SimpleSymbol Lit676;
    static final SimpleSymbol Lit677;
    static final SimpleSymbol Lit678;
    static final SimpleSymbol Lit679;
    static final SimpleSymbol Lit68;
    static final SimpleSymbol Lit680;
    static final SimpleSymbol Lit681;
    static final SimpleSymbol Lit682;
    static final SimpleSymbol Lit683;
    static final SimpleSymbol Lit684;
    static final SimpleSymbol Lit685;
    static final SimpleSymbol Lit686;
    static final SimpleSymbol Lit687;
    static final SimpleSymbol Lit688;
    static final SimpleSymbol Lit689;
    static final PairWithPosition Lit69;
    static final PairWithPosition Lit690;
    static final SimpleSymbol Lit691;
    static final PairWithPosition Lit692;
    static final PairWithPosition Lit693;
    static final SimpleSymbol Lit694;
    static final PairWithPosition Lit695;
    static final SimpleSymbol Lit696;
    static final SimpleSymbol Lit697;
    static final FString Lit698;
    static final SimpleSymbol Lit699;
    static final SimpleSymbol Lit7;
    static final SimpleSymbol Lit70;
    static final SimpleSymbol Lit700;
    static final IntNum Lit701;
    static final SimpleSymbol Lit702;
    static final SimpleSymbol Lit703;
    static final SimpleSymbol Lit704;
    static final FString Lit705;
    static final FString Lit706;
    static final SimpleSymbol Lit707;
    static final SimpleSymbol Lit708;
    static final IntNum Lit709;
    static final PairWithPosition Lit71;
    static final FString Lit710;
    static final FString Lit711;
    static final SimpleSymbol Lit712;
    static final SimpleSymbol Lit713;
    static final IntNum Lit714;
    static final SimpleSymbol Lit715;
    static final IntNum Lit716;
    static final IntNum Lit717;
    static final FString Lit718;
    static final SimpleSymbol Lit719;
    static final PairWithPosition Lit72;
    static final SimpleSymbol Lit720;
    static final FString Lit721;
    static final IntNum Lit722;
    static final IntNum Lit723;
    static final FString Lit724;
    static final FString Lit725;
    static final SimpleSymbol Lit726;
    static final IntNum Lit727;
    static final IntNum Lit728;
    static final FString Lit729;
    static final PairWithPosition Lit73;
    static final SimpleSymbol Lit730;
    static final PairWithPosition Lit731;
    static final PairWithPosition Lit732;
    static final PairWithPosition Lit733;
    static final SimpleSymbol Lit734;
    static final SimpleSymbol Lit735;
    static final SimpleSymbol Lit736;
    static final PairWithPosition Lit737;
    static final SimpleSymbol Lit738;
    static final SimpleSymbol Lit739;
    static final SimpleSymbol Lit74;
    static final FString Lit740;
    static final SimpleSymbol Lit741;
    static final IntNum Lit742;
    static final FString Lit743;
    static final FString Lit744;
    static final SimpleSymbol Lit745;
    static final FString Lit746;
    static final FString Lit747;
    static final SimpleSymbol Lit748;
    static final SimpleSymbol Lit749;
    static final SimpleSymbol Lit75;
    static final FString Lit750;
    static final SimpleSymbol Lit751;
    static final SimpleSymbol Lit752;
    static final FString Lit753;
    static final SimpleSymbol Lit754;
    static final IntNum Lit755;
    static final FString Lit756;
    static final FString Lit757;
    static final SimpleSymbol Lit758;
    static final IntNum Lit759;
    static final PairWithPosition Lit76;
    static final IntNum Lit760;
    static final FString Lit761;
    static final FString Lit762;
    static final SimpleSymbol Lit763;
    static final FString Lit764;
    static final FString Lit765;
    static final SimpleSymbol Lit766;
    static final SimpleSymbol Lit767;
    static final FString Lit768;
    static final SimpleSymbol Lit769;
    static final PairWithPosition Lit77;
    static final SimpleSymbol Lit770;
    static final FString Lit771;
    static final SimpleSymbol Lit772;
    static final IntNum Lit773;
    static final FString Lit774;
    static final FString Lit775;
    static final FString Lit776;
    static final FString Lit777;
    static final SimpleSymbol Lit778;
    static final SimpleSymbol Lit779;
    static final PairWithPosition Lit78;
    static final IntNum Lit780;
    static final FString Lit781;
    static final FString Lit782;
    static final SimpleSymbol Lit783;
    static final FString Lit784;
    static final FString Lit785;
    static final IntNum Lit786;
    static final IntNum Lit787;
    static final FString Lit788;
    static final FString Lit789;
    static final SimpleSymbol Lit79;
    static final IntNum Lit790;
    static final FString Lit791;
    static final FString Lit792;
    static final FString Lit793;
    static final FString Lit794;
    static final FString Lit795;
    static final FString Lit796;
    static final IntNum Lit797;
    static final FString Lit798;
    static final SimpleSymbol Lit799;
    static final SimpleSymbol Lit8;
    static final SimpleSymbol Lit80;
    static final SimpleSymbol Lit800;
    static final PairWithPosition Lit801;
    static final PairWithPosition Lit802;
    static final SimpleSymbol Lit803;
    static final SimpleSymbol Lit804;
    static final SimpleSymbol Lit805;
    static final PairWithPosition Lit806;
    static final SimpleSymbol Lit807;
    static final FString Lit808;
    static final FString Lit809;
    static final SimpleSymbol Lit81;
    static final FString Lit810;
    static final SimpleSymbol Lit811;
    static final IntNum Lit812;
    static final IntNum Lit813;
    static final IntNum Lit814;
    static final FString Lit815;
    static final SimpleSymbol Lit816;
    static final SimpleSymbol Lit817;
    static final FString Lit818;
    static final FString Lit819;
    static final SimpleSymbol Lit82;
    static final FString Lit820;
    static final IntNum Lit821;
    static final SimpleSymbol Lit822;
    static final FString Lit823;
    static final SimpleSymbol Lit824;
    static final SimpleSymbol Lit825;
    static final SimpleSymbol Lit826;
    static final SimpleSymbol Lit827;
    static final PairWithPosition Lit828;
    static final SimpleSymbol Lit829;
    static final PairWithPosition Lit83;
    static final SimpleSymbol Lit830;
    static final FString Lit831;
    static final SimpleSymbol Lit832;
    static final IntNum Lit833;
    static final FString Lit834;
    static final FString Lit835;
    static final FString Lit836;
    static final FString Lit837;
    static final SimpleSymbol Lit838;
    static final IntNum Lit839;
    static final SimpleSymbol Lit84;
    static final IntNum Lit840;
    static final FString Lit841;
    static final FString Lit842;
    static final SimpleSymbol Lit843;
    static final IntNum Lit844;
    static final SimpleSymbol Lit845;
    static final FString Lit846;
    static final FString Lit847;
    static final SimpleSymbol Lit848;
    static final FString Lit849;
    static final SimpleSymbol Lit85;
    static final FString Lit850;
    static final FString Lit851;
    static final FString Lit852;
    static final SimpleSymbol Lit853;
    static final FString Lit854;
    static final FString Lit855;
    static final IntNum Lit856;
    static final FString Lit857;
    static final FString Lit858;
    static final FString Lit859;
    static final PairWithPosition Lit86;
    static final FString Lit860;
    static final IntNum Lit861;
    static final IntNum Lit862;
    static final FString Lit863;
    static final FString Lit864;
    static final SimpleSymbol Lit865;
    static final FString Lit866;
    static final FString Lit867;
    static final IntNum Lit868;
    static final SimpleSymbol Lit869;
    static final PairWithPosition Lit87;
    static final FString Lit870;
    static final FString Lit871;
    static final FString Lit872;
    static final FString Lit873;
    static final FString Lit874;
    static final FString Lit875;
    static final SimpleSymbol Lit876;
    static final FString Lit877;
    static final FString Lit878;
    static final FString Lit879;
    static final PairWithPosition Lit88;
    static final FString Lit880;
    static final SimpleSymbol Lit881;
    static final FString Lit882;
    static final FString Lit883;
    static final FString Lit884;
    static final FString Lit885;
    static final FString Lit886;
    static final FString Lit887;
    static final IntNum Lit888;
    static final IntNum Lit889;
    static final SimpleSymbol Lit89;
    static final FString Lit890;
    static final FString Lit891;
    static final SimpleSymbol Lit892;
    static final FString Lit893;
    static final FString Lit894;
    static final FString Lit895;
    static final FString Lit896;
    static final FString Lit897;
    static final FString Lit898;
    static final FString Lit899;
    static final SimpleSymbol Lit9;
    static final PairWithPosition Lit90;
    static final SimpleSymbol Lit900;
    static final FString Lit901;
    static final SimpleSymbol Lit902;
    static final FString Lit903;
    static final FString Lit904;
    static final IntNum Lit905;
    static final FString Lit906;
    static final FString Lit907;
    static final SimpleSymbol Lit908;
    static final IntNum Lit909;
    static final PairWithPosition Lit91;
    static final FString Lit910;
    static final FString Lit911;
    static final SimpleSymbol Lit912;
    static final IntNum Lit913;
    static final IntNum Lit914;
    static final FString Lit915;
    static final FString Lit916;
    static final FString Lit917;
    static final FString Lit918;
    static final SimpleSymbol Lit919;
    static final PairWithPosition Lit92;
    static final FString Lit920;
    static final FString Lit921;
    static final FString Lit922;
    static final FString Lit923;
    static final SimpleSymbol Lit924;
    static final FString Lit925;
    static final FString Lit926;
    static final FString Lit927;
    static final FString Lit928;
    static final FString Lit929;
    static final SimpleSymbol Lit93;
    static final FString Lit930;
    static final IntNum Lit931;
    static final IntNum Lit932;
    static final FString Lit933;
    static final FString Lit934;
    static final SimpleSymbol Lit935;
    static final FString Lit936;
    static final FString Lit937;
    static final FString Lit938;
    static final FString Lit939;
    static final PairWithPosition Lit94;
    static final FString Lit940;
    static final FString Lit941;
    static final FString Lit942;
    static final FString Lit943;
    static final SimpleSymbol Lit944;
    static final FString Lit945;
    static final FString Lit946;
    static final FString Lit947;
    static final FString Lit948;
    static final SimpleSymbol Lit949;
    static final PairWithPosition Lit95;
    static final FString Lit950;
    static final FString Lit951;
    static final FString Lit952;
    static final FString Lit953;
    static final FString Lit954;
    static final FString Lit955;
    static final IntNum Lit956;
    static final IntNum Lit957;
    static final FString Lit958;
    static final FString Lit959;
    static final PairWithPosition Lit96;
    static final SimpleSymbol Lit960;
    static final FString Lit961;
    static final FString Lit962;
    static final FString Lit963;
    static final FString Lit964;
    static final FString Lit965;
    static final FString Lit966;
    static final SimpleSymbol Lit967;
    static final IntNum Lit968;
    static final IntNum Lit969;
    static final PairWithPosition Lit97;
    static final FString Lit970;
    static final FString Lit971;
    static final FString Lit972;
    static final FString Lit973;
    static final SimpleSymbol Lit974;
    static final FString Lit975;
    static final FString Lit976;
    static final FString Lit977;
    static final FString Lit978;
    static final SimpleSymbol Lit979;
    static final PairWithPosition Lit98;
    static final FString Lit980;
    static final FString Lit981;
    static final FString Lit982;
    static final FString Lit983;
    static final FString Lit984;
    static final FString Lit985;
    static final FString Lit986;
    static final FString Lit987;
    static final SimpleSymbol Lit988;
    static final FString Lit989;
    static final PairWithPosition Lit99;
    static final FString Lit990;
    static final FString Lit991;
    static final FString Lit992;
    static final SimpleSymbol Lit993;
    static final FString Lit994;
    static final FString Lit995;
    static final FString Lit996;
    static final FString Lit997;
    static final FString Lit998;
    static final SimpleSymbol Lit999;
    static final ModuleMethod lambda$Fn1 = null;
    static final ModuleMethod lambda$Fn10 = null;
    static final ModuleMethod lambda$Fn100 = null;
    static final ModuleMethod lambda$Fn101 = null;
    static final ModuleMethod lambda$Fn102 = null;
    static final ModuleMethod lambda$Fn103 = null;
    static final ModuleMethod lambda$Fn104 = null;
    static final ModuleMethod lambda$Fn105 = null;
    static final ModuleMethod lambda$Fn106 = null;
    static final ModuleMethod lambda$Fn107 = null;
    static final ModuleMethod lambda$Fn108 = null;
    static final ModuleMethod lambda$Fn11 = null;
    static final ModuleMethod lambda$Fn110 = null;
    static final ModuleMethod lambda$Fn111 = null;
    static final ModuleMethod lambda$Fn112 = null;
    static final ModuleMethod lambda$Fn113 = null;
    static final ModuleMethod lambda$Fn114 = null;
    static final ModuleMethod lambda$Fn115 = null;
    static final ModuleMethod lambda$Fn116 = null;
    static final ModuleMethod lambda$Fn117 = null;
    static final ModuleMethod lambda$Fn118 = null;
    static final ModuleMethod lambda$Fn119 = null;
    static final ModuleMethod lambda$Fn12 = null;
    static final ModuleMethod lambda$Fn120 = null;
    static final ModuleMethod lambda$Fn121 = null;
    static final ModuleMethod lambda$Fn122 = null;
    static final ModuleMethod lambda$Fn123 = null;
    static final ModuleMethod lambda$Fn124 = null;
    static final ModuleMethod lambda$Fn125 = null;
    static final ModuleMethod lambda$Fn126 = null;
    static final ModuleMethod lambda$Fn127 = null;
    static final ModuleMethod lambda$Fn128 = null;
    static final ModuleMethod lambda$Fn129 = null;
    static final ModuleMethod lambda$Fn130 = null;
    static final ModuleMethod lambda$Fn131 = null;
    static final ModuleMethod lambda$Fn132 = null;
    static final ModuleMethod lambda$Fn133 = null;
    static final ModuleMethod lambda$Fn134 = null;
    static final ModuleMethod lambda$Fn135 = null;
    static final ModuleMethod lambda$Fn136 = null;
    static final ModuleMethod lambda$Fn137 = null;
    static final ModuleMethod lambda$Fn138 = null;
    static final ModuleMethod lambda$Fn139 = null;
    static final ModuleMethod lambda$Fn14 = null;
    static final ModuleMethod lambda$Fn140 = null;
    static final ModuleMethod lambda$Fn141 = null;
    static final ModuleMethod lambda$Fn142 = null;
    static final ModuleMethod lambda$Fn143 = null;
    static final ModuleMethod lambda$Fn144 = null;
    static final ModuleMethod lambda$Fn145 = null;
    static final ModuleMethod lambda$Fn146 = null;
    static final ModuleMethod lambda$Fn147 = null;
    static final ModuleMethod lambda$Fn148 = null;
    static final ModuleMethod lambda$Fn149 = null;
    static final ModuleMethod lambda$Fn15 = null;
    static final ModuleMethod lambda$Fn150 = null;
    static final ModuleMethod lambda$Fn151 = null;
    static final ModuleMethod lambda$Fn152 = null;
    static final ModuleMethod lambda$Fn153 = null;
    static final ModuleMethod lambda$Fn154 = null;
    static final ModuleMethod lambda$Fn155 = null;
    static final ModuleMethod lambda$Fn156 = null;
    static final ModuleMethod lambda$Fn157 = null;
    static final ModuleMethod lambda$Fn158 = null;
    static final ModuleMethod lambda$Fn159 = null;
    static final ModuleMethod lambda$Fn160 = null;
    static final ModuleMethod lambda$Fn161 = null;
    static final ModuleMethod lambda$Fn162 = null;
    static final ModuleMethod lambda$Fn163 = null;
    static final ModuleMethod lambda$Fn164 = null;
    static final ModuleMethod lambda$Fn165 = null;
    static final ModuleMethod lambda$Fn166 = null;
    static final ModuleMethod lambda$Fn167 = null;
    static final ModuleMethod lambda$Fn168 = null;
    static final ModuleMethod lambda$Fn169 = null;
    static final ModuleMethod lambda$Fn17 = null;
    static final ModuleMethod lambda$Fn170 = null;
    static final ModuleMethod lambda$Fn171 = null;
    static final ModuleMethod lambda$Fn172 = null;
    static final ModuleMethod lambda$Fn173 = null;
    static final ModuleMethod lambda$Fn174 = null;
    static final ModuleMethod lambda$Fn175 = null;
    static final ModuleMethod lambda$Fn176 = null;
    static final ModuleMethod lambda$Fn177 = null;
    static final ModuleMethod lambda$Fn178 = null;
    static final ModuleMethod lambda$Fn179 = null;
    static final ModuleMethod lambda$Fn18 = null;
    static final ModuleMethod lambda$Fn180 = null;
    static final ModuleMethod lambda$Fn181 = null;
    static final ModuleMethod lambda$Fn182 = null;
    static final ModuleMethod lambda$Fn183 = null;
    static final ModuleMethod lambda$Fn184 = null;
    static final ModuleMethod lambda$Fn185 = null;
    static final ModuleMethod lambda$Fn186 = null;
    static final ModuleMethod lambda$Fn187 = null;
    static final ModuleMethod lambda$Fn188 = null;
    static final ModuleMethod lambda$Fn189 = null;
    static final ModuleMethod lambda$Fn19 = null;
    static final ModuleMethod lambda$Fn190 = null;
    static final ModuleMethod lambda$Fn191 = null;
    static final ModuleMethod lambda$Fn192 = null;
    static final ModuleMethod lambda$Fn193 = null;
    static final ModuleMethod lambda$Fn194 = null;
    static final ModuleMethod lambda$Fn195 = null;
    static final ModuleMethod lambda$Fn196 = null;
    static final ModuleMethod lambda$Fn197 = null;
    static final ModuleMethod lambda$Fn198 = null;
    static final ModuleMethod lambda$Fn199 = null;
    static final ModuleMethod lambda$Fn2 = null;
    static final ModuleMethod lambda$Fn20 = null;
    static final ModuleMethod lambda$Fn200 = null;
    static final ModuleMethod lambda$Fn201 = null;
    static final ModuleMethod lambda$Fn202 = null;
    static final ModuleMethod lambda$Fn203 = null;
    static final ModuleMethod lambda$Fn204 = null;
    static final ModuleMethod lambda$Fn205 = null;
    static final ModuleMethod lambda$Fn206 = null;
    static final ModuleMethod lambda$Fn207 = null;
    static final ModuleMethod lambda$Fn208 = null;
    static final ModuleMethod lambda$Fn209 = null;
    static final ModuleMethod lambda$Fn21 = null;
    static final ModuleMethod lambda$Fn210 = null;
    static final ModuleMethod lambda$Fn211 = null;
    static final ModuleMethod lambda$Fn212 = null;
    static final ModuleMethod lambda$Fn213 = null;
    static final ModuleMethod lambda$Fn214 = null;
    static final ModuleMethod lambda$Fn215 = null;
    static final ModuleMethod lambda$Fn216 = null;
    static final ModuleMethod lambda$Fn217 = null;
    static final ModuleMethod lambda$Fn218 = null;
    static final ModuleMethod lambda$Fn219 = null;
    static final ModuleMethod lambda$Fn22 = null;
    static final ModuleMethod lambda$Fn220 = null;
    static final ModuleMethod lambda$Fn221 = null;
    static final ModuleMethod lambda$Fn222 = null;
    static final ModuleMethod lambda$Fn223 = null;
    static final ModuleMethod lambda$Fn224 = null;
    static final ModuleMethod lambda$Fn225 = null;
    static final ModuleMethod lambda$Fn226 = null;
    static final ModuleMethod lambda$Fn227 = null;
    static final ModuleMethod lambda$Fn228 = null;
    static final ModuleMethod lambda$Fn229 = null;
    static final ModuleMethod lambda$Fn23 = null;
    static final ModuleMethod lambda$Fn230 = null;
    static final ModuleMethod lambda$Fn231 = null;
    static final ModuleMethod lambda$Fn232 = null;
    static final ModuleMethod lambda$Fn233 = null;
    static final ModuleMethod lambda$Fn234 = null;
    static final ModuleMethod lambda$Fn235 = null;
    static final ModuleMethod lambda$Fn236 = null;
    static final ModuleMethod lambda$Fn237 = null;
    static final ModuleMethod lambda$Fn238 = null;
    static final ModuleMethod lambda$Fn239 = null;
    static final ModuleMethod lambda$Fn24 = null;
    static final ModuleMethod lambda$Fn240 = null;
    static final ModuleMethod lambda$Fn241 = null;
    static final ModuleMethod lambda$Fn242 = null;
    static final ModuleMethod lambda$Fn243 = null;
    static final ModuleMethod lambda$Fn244 = null;
    static final ModuleMethod lambda$Fn245 = null;
    static final ModuleMethod lambda$Fn247 = null;
    static final ModuleMethod lambda$Fn248 = null;
    static final ModuleMethod lambda$Fn249 = null;
    static final ModuleMethod lambda$Fn25 = null;
    static final ModuleMethod lambda$Fn250 = null;
    static final ModuleMethod lambda$Fn26 = null;
    static final ModuleMethod lambda$Fn27 = null;
    static final ModuleMethod lambda$Fn28 = null;
    static final ModuleMethod lambda$Fn29 = null;
    static final ModuleMethod lambda$Fn3 = null;
    static final ModuleMethod lambda$Fn30 = null;
    static final ModuleMethod lambda$Fn31 = null;
    static final ModuleMethod lambda$Fn32 = null;
    static final ModuleMethod lambda$Fn34 = null;
    static final ModuleMethod lambda$Fn35 = null;
    static final ModuleMethod lambda$Fn37 = null;
    static final ModuleMethod lambda$Fn39 = null;
    static final ModuleMethod lambda$Fn4 = null;
    static final ModuleMethod lambda$Fn40 = null;
    static final ModuleMethod lambda$Fn42 = null;
    static final ModuleMethod lambda$Fn43 = null;
    static final ModuleMethod lambda$Fn44 = null;
    static final ModuleMethod lambda$Fn45 = null;
    static final ModuleMethod lambda$Fn47 = null;
    static final ModuleMethod lambda$Fn48 = null;
    static final ModuleMethod lambda$Fn5 = null;
    static final ModuleMethod lambda$Fn50 = null;
    static final ModuleMethod lambda$Fn51 = null;
    static final ModuleMethod lambda$Fn52 = null;
    static final ModuleMethod lambda$Fn53 = null;
    static final ModuleMethod lambda$Fn54 = null;
    static final ModuleMethod lambda$Fn55 = null;
    static final ModuleMethod lambda$Fn56 = null;
    static final ModuleMethod lambda$Fn59 = null;
    static final ModuleMethod lambda$Fn6 = null;
    static final ModuleMethod lambda$Fn60 = null;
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
    static final ModuleMethod lambda$Fn89 = null;
    static final ModuleMethod lambda$Fn9 = null;
    static final ModuleMethod lambda$Fn90 = null;
    static final ModuleMethod lambda$Fn91 = null;
    static final ModuleMethod lambda$Fn92 = null;
    static final ModuleMethod lambda$Fn93 = null;
    static final ModuleMethod lambda$Fn94 = null;
    static final ModuleMethod lambda$Fn95 = null;
    static final ModuleMethod lambda$Fn96 = null;
    static final ModuleMethod lambda$Fn97 = null;
    static final ModuleMethod lambda$Fn98 = null;
    static final ModuleMethod lambda$Fn99 = null;
    static final ModuleMethod proc$Fn57 = null;
    static final ModuleMethod proc$Fn58 = null;
    static final ModuleMethod proc$Fn61 = null;
    static final ModuleMethod proc$Fn62 = null;
    public static scrFIIDII scrFIIDII;
    public Boolean $Stdebug$Mnform$St;
    public final ModuleMethod $define;
    public AlphaDialog AlphaDialog1;
    public Button Button1;
    public final ModuleMethod Button1$Click;
    public NiotronCardView Card_View1;
    public NiotronCardView Card_View2;
    public NiotronCardView Card_View3;
    public NiotronCardView Card_View4;
    public NiotronCardView Card_View5;
    public NiotronCardView Card_View6;
    public CheckBox Check_Box1;
    public CheckBox Check_Box2;
    public CheckBox Check_Box3;
    public Clock Clock1;
    public CustomWebView CustomWebView1;
    public DatePicker Date_Picker1;
    public final ModuleMethod Date_Picker1$AfterDateSet;
    public FacebookBannerAd Facebook_Banner1;
    public HorizontalArrangement Horizontal_Arrangement1;
    public HorizontalArrangement Horizontal_Arrangement10;
    public HorizontalArrangement Horizontal_Arrangement11;
    public HorizontalArrangement Horizontal_Arrangement12;
    public HorizontalArrangement Horizontal_Arrangement13;
    public HorizontalArrangement Horizontal_Arrangement14;
    public HorizontalArrangement Horizontal_Arrangement16;
    public HorizontalArrangement Horizontal_Arrangement17;
    public HorizontalArrangement Horizontal_Arrangement19;
    public HorizontalArrangement Horizontal_Arrangement2;
    public HorizontalArrangement Horizontal_Arrangement20;
    public HorizontalArrangement Horizontal_Arrangement21;
    public HorizontalArrangement Horizontal_Arrangement22;
    public final ModuleMethod Horizontal_Arrangement22$Click;
    public HorizontalArrangement Horizontal_Arrangement3;
    public HorizontalArrangement Horizontal_Arrangement4;
    public HorizontalArrangement Horizontal_Arrangement5;
    public HorizontalArrangement Horizontal_Arrangement6;
    public HorizontalArrangement Horizontal_Arrangement7;
    public HorizontalArrangement Horizontal_Arrangement8;
    public HorizontalArrangement Horizontal_Arrangement9;
    public Label Label1;
    public Label Label10;
    public Label Label11;
    public Label Label12;
    public Label Label13;
    public Label Label14;
    public Label Label16;
    public Label Label19;
    public Label Label2;
    public Label Label22;
    public Label Label23;
    public Label Label24;
    public Label Label25;
    public Label Label26;
    public Label Label27;
    public Label Label3;
    public Label Label4;
    public Label Label5;
    public Label Label7;
    public Label Label8;
    public Label Label9;
    public Notifier Notifier1;
    public Spinner Spinner1;
    public final ModuleMethod Spinner1$AfterSelecting;
    public TinyDB TinyDBLogin;
    public VerticalArrangement Vertical_Arrangement1;
    public VerticalArrangement Vertical_Arrangement3;
    public VerticalArrangement Vertical_Arrangement4;
    public VerticalArrangement Vertical_Arrangement5;
    public VerticalScrollArrangement Vertical_Scroll_Arrangement1;
    public Web Web1;
    public final ModuleMethod Web1$GotText;
    public final ModuleMethod add$Mnto$Mncomponents;
    public final ModuleMethod add$Mnto$Mnevents;
    public final ModuleMethod add$Mnto$Mnform$Mndo$Mnafter$Mncreation;
    public final ModuleMethod add$Mnto$Mnform$Mnenvironment;
    public final ModuleMethod add$Mnto$Mnglobal$Mnvar$Mnenvironment;
    public final ModuleMethod add$Mnto$Mnglobal$Mnvars;
    public final ModuleMethod android$Mnlog$Mnform;
    public Button btnApplyFilter;
    public final ModuleMethod btnApplyFilter$Click;
    public Label btnBack;
    public final ModuleMethod btnBack$Click;
    public Label callsdiff;
    public Label callsdirection;
    public Label callslong;
    public Label callslongoichg;
    public Label callsoidiff;
    public Label callsoidirection;
    public Label callsshort;
    public Label callsshortoichg;
    public Label chartTitle;
    public LList components$Mnto$Mncreate;
    public NiotronCardView cvDate;
    public final ModuleMethod cvDate$Click;
    public NiotronCardView cvFiiDiiTradingChart;
    public final ModuleMethod cvFiiDiiTradingChart$Click;
    public NiotronCardView cvOITimeChart;
    public final ModuleMethod cvOITimeChart$Click;
    public NiotronCardView cvfilter;
    public final ModuleMethod dispatchEvent;
    public final ModuleMethod dispatchGenericEvent;
    public LList events$Mnto$Mnregister;
    public LList form$Mndo$Mnafter$Mncreation;
    public Environment form$Mnenvironment;
    public Symbol form$Mnname$Mnsymbol;
    public final ModuleMethod get$Mnsimple$Mnname;
    public Environment global$Mnvar$Mnenvironment;
    public LList global$Mnvars$Mnto$Mncreate;
    public Label indexfuturesfii;
    public final ModuleMethod is$Mnbound$Mnin$Mnform$Mnenvironment;
    public Label lblFIIDIICash;
    public Label lblOITimeChart;
    public final ModuleMethod lookup$Mnhandler;
    public final ModuleMethod lookup$Mnin$Mnform$Mnenvironment;
    public final ModuleMethod onCreate;
    public final ModuleMethod process$Mnexception;
    public Label putsdiff;
    public Label putsdirection;
    public Label putslong;
    public Label putslongoichg;
    public Label putsoidiff;
    public Label putsoidirection;
    public Label putsshort;
    public Label putsshortoichg;
    public final ModuleMethod scrFIIDII$BackPressed;
    public final ModuleMethod scrFIIDII$Initialize;
    public final ModuleMethod send$Mnerror;
    public Label stocksdii;
    public Label stocksfii;
    public VerticalArrangement vaFiiDiiMain;
    public VerticalArrangement vafiidiiChart;
    static final SimpleSymbol Lit1078 = (SimpleSymbol) new SimpleSymbol("dictionary").readResolve();
    static final SimpleSymbol Lit1077 = (SimpleSymbol) new SimpleSymbol("component").readResolve();
    static final SimpleSymbol Lit1076 = (SimpleSymbol) new SimpleSymbol("any").readResolve();
    static final SimpleSymbol Lit1075 = (SimpleSymbol) new SimpleSymbol("InstantInTime").readResolve();
    static final SimpleSymbol Lit1074 = (SimpleSymbol) new SimpleSymbol("lookup-handler").readResolve();
    static final SimpleSymbol Lit1073 = (SimpleSymbol) new SimpleSymbol("dispatchGenericEvent").readResolve();
    static final SimpleSymbol Lit1072 = (SimpleSymbol) new SimpleSymbol("dispatchEvent").readResolve();
    static final SimpleSymbol Lit1071 = (SimpleSymbol) new SimpleSymbol("send-error").readResolve();
    static final SimpleSymbol Lit1070 = (SimpleSymbol) new SimpleSymbol("add-to-form-do-after-creation").readResolve();
    static final SimpleSymbol Lit1069 = (SimpleSymbol) new SimpleSymbol("add-to-global-vars").readResolve();
    static final SimpleSymbol Lit1068 = (SimpleSymbol) new SimpleSymbol("add-to-components").readResolve();
    static final SimpleSymbol Lit1067 = (SimpleSymbol) new SimpleSymbol("add-to-events").readResolve();
    static final SimpleSymbol Lit1066 = (SimpleSymbol) new SimpleSymbol("add-to-global-var-environment").readResolve();
    static final SimpleSymbol Lit1065 = (SimpleSymbol) new SimpleSymbol("is-bound-in-form-environment").readResolve();
    static final SimpleSymbol Lit1064 = (SimpleSymbol) new SimpleSymbol("lookup-in-form-environment").readResolve();
    static final SimpleSymbol Lit1063 = (SimpleSymbol) new SimpleSymbol("add-to-form-environment").readResolve();
    static final SimpleSymbol Lit1062 = (SimpleSymbol) new SimpleSymbol("android-log-form").readResolve();
    static final SimpleSymbol Lit1061 = (SimpleSymbol) new SimpleSymbol("get-simple-name").readResolve();
    static final FString Lit1060 = new FString("com.google.appinventor.components.runtime.TinyDB");
    static final SimpleSymbol Lit1059 = (SimpleSymbol) new SimpleSymbol("Namespace").readResolve();
    static final FString Lit1058 = new FString("com.google.appinventor.components.runtime.TinyDB");
    static final FString Lit1057 = new FString("com.google.appinventor.components.runtime.Notifier");
    static final FString Lit1056 = new FString("com.google.appinventor.components.runtime.Notifier");
    static final FString Lit1055 = new FString("com.dreamers.AlphaDialog.AlphaDialog");
    static final FString Lit1054 = new FString("com.dreamers.AlphaDialog.AlphaDialog");
    static final FString Lit1053 = new FString("com.sunny.CustomWebView.CustomWebView");
    static final FString Lit1052 = new FString("com.sunny.CustomWebView.CustomWebView");
    static final FString Lit1051 = new FString("com.google.appinventor.components.runtime.Clock");
    static final SimpleSymbol Lit1050 = (SimpleSymbol) new SimpleSymbol("TimerEnabled").readResolve();
    static final FString Lit1049 = new FString("com.google.appinventor.components.runtime.Clock");
    static final SimpleSymbol Lit1048 = (SimpleSymbol) new SimpleSymbol("GotText").readResolve();
    static final SimpleSymbol Lit1047 = (SimpleSymbol) new SimpleSymbol("Web1$GotText").readResolve();

    static {
        SimpleSymbol simpleSymbol = (SimpleSymbol) new SimpleSymbol(PropertyTypeConstants.PROPERTY_TYPE_TEXT).readResolve();
        Lit62 = simpleSymbol;
        Lit1046 = PairWithPosition.make(simpleSymbol, PairWithPosition.make(simpleSymbol, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6008710), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6008704);
        SimpleSymbol simpleSymbol2 = Lit62;
        Lit1045 = PairWithPosition.make(simpleSymbol2, PairWithPosition.make(simpleSymbol2, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6008676), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6008670);
        SimpleSymbol simpleSymbol3 = Lit1075;
        SimpleSymbol simpleSymbol4 = (SimpleSymbol) new SimpleSymbol("number").readResolve();
        Lit36 = simpleSymbol4;
        Lit1044 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol4, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6008330), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6008315);
        SimpleSymbol simpleSymbol5 = Lit36;
        Lit1043 = PairWithPosition.make(simpleSymbol5, PairWithPosition.make(simpleSymbol5, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6008299), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6008291);
        Lit1042 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6008036), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6008021);
        Lit1041 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6007996), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6007981);
        SimpleSymbol simpleSymbol6 = Lit36;
        Lit1040 = PairWithPosition.make(simpleSymbol6, PairWithPosition.make(simpleSymbol6, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6007965), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6007957);
        Lit1039 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6007644), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6007629);
        Lit1038 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6007604), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6007589);
        SimpleSymbol simpleSymbol7 = Lit36;
        Lit1037 = PairWithPosition.make(simpleSymbol7, PairWithPosition.make(simpleSymbol7, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6007573), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6007565);
        SimpleSymbol simpleSymbol8 = Lit36;
        Lit1036 = PairWithPosition.make(simpleSymbol8, PairWithPosition.make(simpleSymbol8, PairWithPosition.make(simpleSymbol8, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6007252), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6007245), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6007237);
        Lit1035 = PairWithPosition.make(Lit1075, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6007218);
        Lit1034 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6007207), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6007192);
        SimpleSymbol simpleSymbol9 = Lit36;
        Lit1033 = PairWithPosition.make(simpleSymbol9, PairWithPosition.make(simpleSymbol9, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6007176), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6007168);
        Lit1032 = (SimpleSymbol) new SimpleSymbol("DayOfMonth").readResolve();
        Lit1031 = PairWithPosition.make(Lit1075, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6006891);
        Lit1030 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6006880), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6006865);
        SimpleSymbol simpleSymbol10 = Lit36;
        Lit1029 = PairWithPosition.make(simpleSymbol10, PairWithPosition.make(simpleSymbol10, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6006849), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6006841);
        Lit1028 = PairWithPosition.make(Lit1075, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6006569);
        Lit1027 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6006558), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6006543);
        SimpleSymbol simpleSymbol11 = Lit36;
        Lit1026 = PairWithPosition.make(simpleSymbol11, PairWithPosition.make(simpleSymbol11, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6006527), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6006519);
        SimpleSymbol simpleSymbol12 = Lit1076;
        Lit1025 = PairWithPosition.make(simpleSymbol12, PairWithPosition.make(simpleSymbol12, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6006168), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6006163);
        SimpleSymbol simpleSymbol13 = (SimpleSymbol) new SimpleSymbol("list").readResolve();
        Lit34 = simpleSymbol13;
        Lit1024 = PairWithPosition.make(simpleSymbol13, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6006035), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6006024), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6006018);
        Lit1023 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6005919);
        SimpleSymbol simpleSymbol14 = Lit1076;
        Lit1022 = PairWithPosition.make(simpleSymbol14, PairWithPosition.make(simpleSymbol14, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6005808), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6005803);
        Lit1021 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6005793), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6005778);
        Lit1020 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6005753), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6005738);
        SimpleSymbol simpleSymbol15 = Lit36;
        Lit1019 = PairWithPosition.make(simpleSymbol15, PairWithPosition.make(simpleSymbol15, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6005722), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6005714);
        Lit1018 = (SimpleSymbol) new SimpleSymbol("$responseContent").readResolve();
        SimpleSymbol simpleSymbol16 = Lit62;
        Lit1017 = PairWithPosition.make(simpleSymbol16, PairWithPosition.make(simpleSymbol16, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6005132), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6005126);
        SimpleSymbol simpleSymbol17 = Lit62;
        Lit1016 = PairWithPosition.make(simpleSymbol17, PairWithPosition.make(simpleSymbol17, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6005098), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6005092);
        Lit1015 = (SimpleSymbol) new SimpleSymbol("$url").readResolve();
        SimpleSymbol simpleSymbol18 = Lit1076;
        Lit1014 = PairWithPosition.make(simpleSymbol18, PairWithPosition.make(simpleSymbol18, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6004839), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 6004834);
        Lit1013 = (SimpleSymbol) new SimpleSymbol("$responseCode").readResolve();
        Lit1012 = new FString("com.google.appinventor.components.runtime.Web");
        Lit1011 = new FString("com.google.appinventor.components.runtime.Web");
        Lit1010 = new FString("com.google.appinventor.components.runtime.Label");
        Lit1009 = IntNum.make(new int[]{-10453621, 0});
        Lit1008 = (SimpleSymbol) new SimpleSymbol("Label19").readResolve();
        Lit1007 = new FString("com.google.appinventor.components.runtime.Label");
        Lit1006 = new FString("com.google.appinventor.components.runtime.Label");
        Lit1005 = IntNum.make(new int[]{-10453621, 0});
        Lit1004 = new FString("com.google.appinventor.components.runtime.Label");
        Lit1003 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit1002 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement20").readResolve();
        Lit1001 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit1000 = (SimpleSymbol) new SimpleSymbol("cvFiiDiiTradingChart$Click").readResolve();
        Lit999 = (SimpleSymbol) new SimpleSymbol("lblFIIDIICash").readResolve();
        Lit998 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit997 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit996 = new FString("com.google.appinventor.components.runtime.Label");
        Lit995 = new FString("com.google.appinventor.components.runtime.Label");
        Lit994 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit993 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement19").readResolve();
        Lit992 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit991 = new FString("com.google.appinventor.components.runtime.Label");
        Lit990 = new FString("com.google.appinventor.components.runtime.Label");
        Lit989 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit988 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement17").readResolve();
        Lit987 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit986 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit985 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit984 = new FString("com.google.appinventor.components.runtime.Label");
        Lit983 = new FString("com.google.appinventor.components.runtime.Label");
        Lit982 = new FString("com.google.appinventor.components.runtime.Label");
        Lit981 = new FString("com.google.appinventor.components.runtime.Label");
        Lit980 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit979 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement16").readResolve();
        Lit978 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit977 = new FString("com.google.appinventor.components.runtime.Label");
        Lit976 = new FString("com.google.appinventor.components.runtime.Label");
        Lit975 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit974 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement14").readResolve();
        Lit973 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit972 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit971 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit970 = new FString("com.google.appinventor.components.runtime.Label");
        Lit969 = IntNum.make(-1080);
        Lit968 = IntNum.make(new int[]{-10453621, 0});
        Lit967 = (SimpleSymbol) new SimpleSymbol("Label13").readResolve();
        Lit966 = new FString("com.google.appinventor.components.runtime.Label");
        Lit965 = new FString("com.google.appinventor.components.runtime.Label");
        Lit964 = new FString("com.google.appinventor.components.runtime.Label");
        Lit963 = new FString("com.google.appinventor.components.runtime.Label");
        Lit962 = new FString("com.google.appinventor.components.runtime.Label");
        Lit961 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit960 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement13").readResolve();
        Lit959 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit958 = new FString("com.google.appinventor.components.runtime.Label");
        Lit957 = IntNum.make(new int[]{-11751600, 0});
        Lit956 = IntNum.make(860663627);
        Lit955 = new FString("com.google.appinventor.components.runtime.Label");
        Lit954 = new FString("com.google.appinventor.components.runtime.Label");
        Lit953 = new FString("com.google.appinventor.components.runtime.Label");
        Lit952 = new FString("com.google.appinventor.components.runtime.Label");
        Lit951 = new FString("com.google.appinventor.components.runtime.Label");
        Lit950 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit949 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement12").readResolve();
        Lit948 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit947 = new FString("com.google.appinventor.components.runtime.Label");
        Lit946 = new FString("com.google.appinventor.components.runtime.Label");
        Lit945 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit944 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement11").readResolve();
        Lit943 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit942 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit941 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit940 = new FString("com.google.appinventor.components.runtime.Label");
        Lit939 = new FString("com.google.appinventor.components.runtime.Label");
        Lit938 = new FString("com.google.appinventor.components.runtime.Label");
        Lit937 = new FString("com.google.appinventor.components.runtime.Label");
        Lit936 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit935 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement10").readResolve();
        Lit934 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit933 = new FString("com.google.appinventor.components.runtime.Label");
        Lit932 = IntNum.make(new int[]{-11751600, 0});
        Lit931 = IntNum.make(860663627);
        Lit930 = new FString("com.google.appinventor.components.runtime.Label");
        Lit929 = new FString("com.google.appinventor.components.runtime.Label");
        Lit928 = new FString("com.google.appinventor.components.runtime.Label");
        Lit927 = new FString("com.google.appinventor.components.runtime.Label");
        Lit926 = new FString("com.google.appinventor.components.runtime.Label");
        Lit925 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit924 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement9").readResolve();
        Lit923 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit922 = new FString("com.google.appinventor.components.runtime.Label");
        Lit921 = new FString("com.google.appinventor.components.runtime.Label");
        Lit920 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit919 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement8").readResolve();
        Lit918 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit917 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit916 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit915 = new FString("com.google.appinventor.components.runtime.Label");
        Lit914 = IntNum.make(-1080);
        Lit913 = IntNum.make(new int[]{-10453621, 0});
        Lit912 = (SimpleSymbol) new SimpleSymbol("Label8").readResolve();
        Lit911 = new FString("com.google.appinventor.components.runtime.Label");
        Lit910 = new FString("com.google.appinventor.components.runtime.Label");
        Lit909 = IntNum.make(new int[]{-10453621, 0});
        Lit908 = (SimpleSymbol) new SimpleSymbol("Label7").readResolve();
        Lit907 = new FString("com.google.appinventor.components.runtime.Label");
        Lit906 = new FString("com.google.appinventor.components.runtime.Label");
        Lit905 = IntNum.make(new int[]{-10453621, 0});
        Lit904 = new FString("com.google.appinventor.components.runtime.Label");
        Lit903 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit902 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement7").readResolve();
        Lit901 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit900 = (SimpleSymbol) new SimpleSymbol("cvOITimeChart$Click").readResolve();
        Lit899 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit898 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit897 = new FString("com.google.appinventor.components.runtime.Label");
        Lit896 = new FString("com.google.appinventor.components.runtime.Label");
        Lit895 = new FString("com.google.appinventor.components.runtime.Label");
        Lit894 = new FString("com.google.appinventor.components.runtime.Label");
        Lit893 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit892 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement6").readResolve();
        Lit891 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit890 = new FString("com.google.appinventor.components.runtime.Label");
        Lit889 = IntNum.make(new int[]{-11751600, 0});
        Lit888 = IntNum.make(860663627);
        Lit887 = new FString("com.google.appinventor.components.runtime.Label");
        Lit886 = new FString("com.google.appinventor.components.runtime.Label");
        Lit885 = new FString("com.google.appinventor.components.runtime.Label");
        Lit884 = new FString("com.google.appinventor.components.runtime.Label");
        Lit883 = new FString("com.google.appinventor.components.runtime.Label");
        Lit882 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit881 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement5").readResolve();
        Lit880 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit879 = new FString("com.google.appinventor.components.runtime.Label");
        Lit878 = new FString("com.google.appinventor.components.runtime.Label");
        Lit877 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit876 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement4").readResolve();
        Lit875 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit874 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit873 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit872 = new FString("com.google.appinventor.components.runtime.Label");
        Lit871 = new FString("com.google.appinventor.components.runtime.Label");
        Lit870 = new FString("com.google.appinventor.components.runtime.Label");
        Lit869 = (SimpleSymbol) new SimpleSymbol("HTMLFormat").readResolve();
        Lit868 = IntNum.make(16);
        Lit867 = new FString("com.google.appinventor.components.runtime.Label");
        Lit866 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit865 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement3").readResolve();
        Lit864 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit863 = new FString("com.google.appinventor.components.runtime.Label");
        Lit862 = IntNum.make(new int[]{-11751600, 0});
        Lit861 = IntNum.make(860663627);
        Lit860 = new FString("com.google.appinventor.components.runtime.Label");
        Lit859 = new FString("com.google.appinventor.components.runtime.Label");
        Lit858 = new FString("com.google.appinventor.components.runtime.Label");
        Lit857 = new FString("com.google.appinventor.components.runtime.Label");
        Lit856 = IntNum.make(12);
        Lit855 = new FString("com.google.appinventor.components.runtime.Label");
        Lit854 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit853 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement2").readResolve();
        Lit852 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit851 = new FString("com.google.appinventor.components.runtime.Label");
        Lit850 = new FString("com.google.appinventor.components.runtime.Label");
        Lit849 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit848 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement1").readResolve();
        Lit847 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit846 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit845 = (SimpleSymbol) new SimpleSymbol("RippleEnabled").readResolve();
        Lit844 = IntNum.make(10);
        Lit843 = (SimpleSymbol) new SimpleSymbol("ContentPaddingLeft").readResolve();
        Lit842 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit841 = new FString("com.google.appinventor.components.runtime.Label");
        Lit840 = IntNum.make(-1080);
        Lit839 = IntNum.make(new int[]{-10453621, 0});
        Lit838 = (SimpleSymbol) new SimpleSymbol("TextAlignment").readResolve();
        Lit837 = new FString("com.google.appinventor.components.runtime.Label");
        Lit836 = new FString("com.google.appinventor.components.runtime.FacebookBannerAd");
        Lit835 = new FString("com.google.appinventor.components.runtime.FacebookBannerAd");
        Lit834 = new FString("com.google.appinventor.components.runtime.VerticalScrollArrangement");
        Lit833 = IntNum.make(-1095);
        Lit832 = (SimpleSymbol) new SimpleSymbol("ScrollbarVisible").readResolve();
        Lit831 = new FString("com.google.appinventor.components.runtime.VerticalScrollArrangement");
        Lit830 = (SimpleSymbol) new SimpleSymbol("AfterDateSet").readResolve();
        Lit829 = (SimpleSymbol) new SimpleSymbol("Date_Picker1$AfterDateSet").readResolve();
        SimpleSymbol simpleSymbol19 = Lit36;
        Lit828 = PairWithPosition.make(simpleSymbol19, PairWithPosition.make(simpleSymbol19, PairWithPosition.make(simpleSymbol19, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 1831116), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 1831109), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 1831101);
        Lit827 = (SimpleSymbol) new SimpleSymbol("Day").readResolve();
        Lit826 = (SimpleSymbol) new SimpleSymbol("Month").readResolve();
        Lit825 = (SimpleSymbol) new SimpleSymbol("Year").readResolve();
        Lit824 = (SimpleSymbol) new SimpleSymbol("SetDateToDisplay").readResolve();
        Lit823 = new FString("com.google.appinventor.components.runtime.DatePicker");
        Lit822 = (SimpleSymbol) new SimpleSymbol("ShowFeedback").readResolve();
        Lit821 = IntNum.make(new int[]{-1, 0});
        Lit820 = new FString("com.google.appinventor.components.runtime.DatePicker");
        Lit819 = new FString("com.google.appinventor.components.runtime.Label");
        Lit818 = new FString("com.google.appinventor.components.runtime.Label");
        Lit817 = (SimpleSymbol) new SimpleSymbol("cvDate$Click").readResolve();
        Lit816 = (SimpleSymbol) new SimpleSymbol("PerformClick").readResolve();
        Lit815 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit814 = IntNum.make(-1080);
        Lit813 = IntNum.make(70);
        Lit812 = IntNum.make(5);
        Lit811 = (SimpleSymbol) new SimpleSymbol("Elevation").readResolve();
        Lit810 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit809 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit808 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit807 = (SimpleSymbol) new SimpleSymbol("btnApplyFilter$Click").readResolve();
        Lit806 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 1537034);
        Lit805 = (SimpleSymbol) new SimpleSymbol("ShowAlert").readResolve();
        Lit804 = (SimpleSymbol) new SimpleSymbol("Notifier1").readResolve();
        Lit803 = (SimpleSymbol) new SimpleSymbol("Dismiss").readResolve();
        SimpleSymbol simpleSymbol20 = Lit1076;
        Lit802 = PairWithPosition.make(simpleSymbol20, PairWithPosition.make(simpleSymbol20, PairWithPosition.make(simpleSymbol20, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 1536762), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 1536758), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 1536753);
        Lit801 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 1536583), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 1536577);
        Lit800 = (SimpleSymbol) new SimpleSymbol("$name").readResolve();
        Lit799 = (SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.CheckBox").readResolve();
        Lit798 = new FString("com.google.appinventor.components.runtime.Button");
        Lit797 = IntNum.make(200);
        Lit796 = new FString("com.google.appinventor.components.runtime.Button");
        Lit795 = new FString("com.google.appinventor.components.runtime.CheckBox");
        Lit794 = new FString("com.google.appinventor.components.runtime.CheckBox");
        Lit793 = new FString("com.google.appinventor.components.runtime.CheckBox");
        Lit792 = new FString("com.google.appinventor.components.runtime.CheckBox");
        Lit791 = new FString("com.google.appinventor.components.runtime.CheckBox");
        Lit790 = IntNum.make(36);
        Lit789 = new FString("com.google.appinventor.components.runtime.CheckBox");
        Lit788 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit787 = IntNum.make(-1060);
        Lit786 = IntNum.make(new int[]{-1776412, 0});
        Lit785 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit784 = new FString("com.google.appinventor.components.runtime.Label");
        Lit783 = (SimpleSymbol) new SimpleSymbol("FontBold").readResolve();
        Lit782 = new FString("com.google.appinventor.components.runtime.Label");
        Lit781 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit780 = IntNum.make(20);
        Lit779 = (SimpleSymbol) new SimpleSymbol("Radius").readResolve();
        Lit778 = (SimpleSymbol) new SimpleSymbol("CompatPadding").readResolve();
        Lit777 = new FString("com.google.appinventor.components.runtime.NiotronCardView");
        Lit776 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit775 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit774 = new FString("com.google.appinventor.components.runtime.Label");
        Lit773 = IntNum.make(new int[]{-6381922, 0});
        Lit772 = (SimpleSymbol) new SimpleSymbol("Label24").readResolve();
        Lit771 = new FString("com.google.appinventor.components.runtime.Label");
        Lit770 = (SimpleSymbol) new SimpleSymbol("AfterSelecting").readResolve();
        Lit769 = (SimpleSymbol) new SimpleSymbol("Spinner1$AfterSelecting").readResolve();
        Lit768 = new FString("com.google.appinventor.components.runtime.Spinner");
        Lit767 = (SimpleSymbol) new SimpleSymbol("Selection").readResolve();
        Lit766 = (SimpleSymbol) new SimpleSymbol("ElementsFromString").readResolve();
        Lit765 = new FString("com.google.appinventor.components.runtime.Spinner");
        Lit764 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit763 = (SimpleSymbol) new SimpleSymbol("Vertical_Arrangement5").readResolve();
        Lit762 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit761 = new FString("com.google.appinventor.components.runtime.Label");
        Lit760 = IntNum.make(new int[]{-10453621, 0});
        Lit759 = IntNum.make(30);
        Lit758 = (SimpleSymbol) new SimpleSymbol("Label27").readResolve();
        Lit757 = new FString("com.google.appinventor.components.runtime.Label");
        Lit756 = new FString("com.google.appinventor.components.runtime.Label");
        Lit755 = IntNum.make(new int[]{-10453621, 0});
        Lit754 = (SimpleSymbol) new SimpleSymbol("Label26").readResolve();
        Lit753 = new FString("com.google.appinventor.components.runtime.Label");
        Lit752 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement22$Click").readResolve();
        Lit751 = (SimpleSymbol) new SimpleSymbol("DisplayDropdown").readResolve();
        Lit750 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit749 = (SimpleSymbol) new SimpleSymbol("FullClickable").readResolve();
        Lit748 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement22").readResolve();
        Lit747 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit746 = new FString("com.google.appinventor.components.runtime.Label");
        Lit745 = (SimpleSymbol) new SimpleSymbol("Label22").readResolve();
        Lit744 = new FString("com.google.appinventor.components.runtime.Label");
        Lit743 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit742 = IntNum.make(-1090);
        Lit741 = (SimpleSymbol) new SimpleSymbol("Vertical_Arrangement1").readResolve();
        Lit740 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit739 = (SimpleSymbol) new SimpleSymbol("Button1$Click").readResolve();
        Lit738 = (SimpleSymbol) new SimpleSymbol("Show").readResolve();
        SimpleSymbol simpleSymbol21 = Lit1077;
        SimpleSymbol simpleSymbol22 = (SimpleSymbol) new SimpleSymbol("boolean").readResolve();
        Lit81 = simpleSymbol22;
        Lit737 = PairWithPosition.make(simpleSymbol21, PairWithPosition.make(simpleSymbol22, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 586496), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 586485);
        Lit736 = (SimpleSymbol) new SimpleSymbol("CreateDialog").readResolve();
        Lit735 = (SimpleSymbol) new SimpleSymbol("WrapContent").readResolve();
        Lit734 = (SimpleSymbol) new SimpleSymbol("AlphaDialog1").readResolve();
        Lit733 = PairWithPosition.make(Lit1076, PairWithPosition.make(Lit34, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 586288), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 586283);
        Lit732 = PairWithPosition.make(Lit1076, PairWithPosition.make(Lit34, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 586093), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 586088);
        Lit731 = PairWithPosition.make(Lit1076, PairWithPosition.make(Lit34, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 585898), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 585893);
        Lit730 = (SimpleSymbol) new SimpleSymbol("Checked").readResolve();
        Lit729 = new FString("com.google.appinventor.components.runtime.Button");
        Lit728 = IntNum.make(new int[]{-10453621, 0});
        Lit727 = IntNum.make(16777215);
        Lit726 = (SimpleSymbol) new SimpleSymbol("Button1").readResolve();
        Lit725 = new FString("com.google.appinventor.components.runtime.Button");
        Lit724 = new FString("com.google.appinventor.components.runtime.Label");
        Lit723 = IntNum.make(new int[]{-10453621, 0});
        Lit722 = IntNum.make(18);
        Lit721 = new FString("com.google.appinventor.components.runtime.Label");
        Lit720 = (SimpleSymbol) new SimpleSymbol("Click").readResolve();
        Lit719 = (SimpleSymbol) new SimpleSymbol("btnBack$Click").readResolve();
        Lit718 = new FString("com.google.appinventor.components.runtime.Label");
        Lit717 = IntNum.make(50);
        Lit716 = IntNum.make(new int[]{-10453621, 0});
        Lit715 = (SimpleSymbol) new SimpleSymbol("FontTypeface").readResolve();
        Lit714 = IntNum.make(25);
        Lit713 = (SimpleSymbol) new SimpleSymbol("FontSize").readResolve();
        Lit712 = (SimpleSymbol) new SimpleSymbol("btnBack").readResolve();
        Lit711 = new FString("com.google.appinventor.components.runtime.Label");
        Lit710 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit709 = IntNum.make(60);
        Lit708 = (SimpleSymbol) new SimpleSymbol("AlignVertical").readResolve();
        Lit707 = (SimpleSymbol) new SimpleSymbol("Horizontal_Arrangement21").readResolve();
        Lit706 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
        Lit705 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit704 = (SimpleSymbol) new SimpleSymbol("Width").readResolve();
        Lit703 = (SimpleSymbol) new SimpleSymbol("HeihPadding").readResolve();
        Lit702 = (SimpleSymbol) new SimpleSymbol("HeihMargin").readResolve();
        Lit701 = IntNum.make(-2);
        Lit700 = (SimpleSymbol) new SimpleSymbol("Height").readResolve();
        Lit699 = (SimpleSymbol) new SimpleSymbol("AlignHorizontal").readResolve();
        Lit698 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
        Lit697 = (SimpleSymbol) new SimpleSymbol("Initialize").readResolve();
        Lit696 = (SimpleSymbol) new SimpleSymbol("scrFIIDII$Initialize").readResolve();
        Lit695 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 222056), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 222050);
        Lit694 = (SimpleSymbol) new SimpleSymbol("LoadBannerAd").readResolve();
        Lit693 = PairWithPosition.make(Lit81, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 221819);
        Lit692 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 221811), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 221805);
        Lit691 = (SimpleSymbol) new SimpleSymbol("Facebook_Banner1").readResolve();
        SimpleSymbol simpleSymbol23 = Lit62;
        Lit690 = PairWithPosition.make(simpleSymbol23, PairWithPosition.make(simpleSymbol23, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 221533), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 221527);
        Lit689 = (SimpleSymbol) new SimpleSymbol("BackPressed").readResolve();
        Lit688 = (SimpleSymbol) new SimpleSymbol("scrFIIDII$BackPressed").readResolve();
        Lit687 = (SimpleSymbol) new SimpleSymbol("vaFiiDiiMain").readResolve();
        Lit686 = (SimpleSymbol) new SimpleSymbol("vafiidiiChart").readResolve();
        Lit685 = (SimpleSymbol) new SimpleSymbol("TitleVisible").readResolve();
        Lit684 = (SimpleSymbol) new SimpleSymbol("Title").readResolve();
        Lit683 = (SimpleSymbol) new SimpleSymbol("SplashImage").readResolve();
        Lit682 = (SimpleSymbol) new SimpleSymbol("Sizing").readResolve();
        Lit681 = (SimpleSymbol) new SimpleSymbol("ShowStatusBar").readResolve();
        Lit680 = (SimpleSymbol) new SimpleSymbol("ShowOptionsMenu").readResolve();
        Lit679 = (SimpleSymbol) new SimpleSymbol("ShowNavigationBar").readResolve();
        Lit678 = (SimpleSymbol) new SimpleSymbol("ShowListsAsJson").readResolve();
        Lit677 = (SimpleSymbol) new SimpleSymbol("ShowAboutInMenu").readResolve();
        Lit676 = (SimpleSymbol) new SimpleSymbol("Scrollable").readResolve();
        Lit675 = IntNum.make(new int[]{-16742201, 0});
        Lit674 = (SimpleSymbol) new SimpleSymbol("PrimaryColorDark").readResolve();
        Lit673 = IntNum.make(new int[]{-16602892, 0});
        Lit672 = (SimpleSymbol) new SimpleSymbol("PrimaryColor").readResolve();
        Lit671 = (SimpleSymbol) new SimpleSymbol("Icon").readResolve();
        Lit670 = (SimpleSymbol) new SimpleSymbol("AppName").readResolve();
        Lit669 = (SimpleSymbol) new SimpleSymbol("ActionBar").readResolve();
        Lit668 = IntNum.make(new int[]{-16729388, 0});
        Lit667 = (SimpleSymbol) new SimpleSymbol("AccentColor").readResolve();
        SimpleSymbol simpleSymbol24 = Lit1076;
        Lit666 = PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, PairWithPosition.make(simpleSymbol24, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125764), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125760), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125756), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125752), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125748), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125744), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125740), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125736), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125732), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125728), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125724), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125720), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125716), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125712), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125708), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125704), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125700), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125696), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125692), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125688), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125683);
        Lit665 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125076), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125070);
        SimpleSymbol simpleSymbol25 = Lit1076;
        Lit664 = PairWithPosition.make(simpleSymbol25, PairWithPosition.make(simpleSymbol25, PairWithPosition.make(simpleSymbol25, PairWithPosition.make(simpleSymbol25, PairWithPosition.make(simpleSymbol25, PairWithPosition.make(simpleSymbol25, PairWithPosition.make(simpleSymbol25, PairWithPosition.make(simpleSymbol25, PairWithPosition.make(simpleSymbol25, PairWithPosition.make(simpleSymbol25, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124816), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124812), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124808), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124804), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124800), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124796), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124792), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124788), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124784), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124779);
        Lit663 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124427), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124421);
        Lit662 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124166), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124160);
        Lit661 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124006), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124000);
        Lit660 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123846), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123840);
        Lit659 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123686), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123680);
        Lit658 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123517), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123511);
        Lit657 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123355), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123349);
        Lit656 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123198), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123192);
        Lit655 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123044), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123038);
        SimpleSymbol simpleSymbol26 = Lit1076;
        Lit654 = PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, PairWithPosition.make(simpleSymbol26, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125764), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125760), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125756), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125752), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125748), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125744), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125740), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125736), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125732), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125728), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125724), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125720), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125716), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125712), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125708), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125704), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125700), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125696), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125692), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125688), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125683);
        Lit653 = (SimpleSymbol) new SimpleSymbol("Label5").readResolve();
        Lit652 = (SimpleSymbol) new SimpleSymbol("Label4").readResolve();
        Lit651 = (SimpleSymbol) new SimpleSymbol("Label3").readResolve();
        Lit650 = (SimpleSymbol) new SimpleSymbol("Label2").readResolve();
        Lit649 = (SimpleSymbol) new SimpleSymbol("Label10").readResolve();
        Lit648 = (SimpleSymbol) new SimpleSymbol("Label9").readResolve();
        Lit647 = (SimpleSymbol) new SimpleSymbol("Label14").readResolve();
        Lit646 = (SimpleSymbol) new SimpleSymbol("Label12").readResolve();
        Lit645 = (SimpleSymbol) new SimpleSymbol("Label11").readResolve();
        Lit644 = (SimpleSymbol) new SimpleSymbol("Label16").readResolve();
        Lit643 = (SimpleSymbol) new SimpleSymbol("Label23").readResolve();
        Lit642 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125076), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 125070);
        Lit641 = IntNum.make(-13421773);
        SimpleSymbol simpleSymbol27 = Lit1076;
        Lit640 = PairWithPosition.make(simpleSymbol27, PairWithPosition.make(simpleSymbol27, PairWithPosition.make(simpleSymbol27, PairWithPosition.make(simpleSymbol27, PairWithPosition.make(simpleSymbol27, PairWithPosition.make(simpleSymbol27, PairWithPosition.make(simpleSymbol27, PairWithPosition.make(simpleSymbol27, PairWithPosition.make(simpleSymbol27, PairWithPosition.make(simpleSymbol27, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124816), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124812), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124808), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124804), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124800), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124796), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124792), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124788), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124784), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124779);
        Lit639 = (SimpleSymbol) new SimpleSymbol("cvFiiDiiTradingChart").readResolve();
        Lit638 = (SimpleSymbol) new SimpleSymbol("cvOITimeChart").readResolve();
        Lit637 = (SimpleSymbol) new SimpleSymbol("Card_View6").readResolve();
        Lit636 = (SimpleSymbol) new SimpleSymbol("Card_View5").readResolve();
        Lit635 = (SimpleSymbol) new SimpleSymbol("Card_View4").readResolve();
        Lit634 = (SimpleSymbol) new SimpleSymbol("Card_View3").readResolve();
        Lit633 = (SimpleSymbol) new SimpleSymbol("Card_View2").readResolve();
        Lit632 = (SimpleSymbol) new SimpleSymbol("Card_View1").readResolve();
        Lit631 = (SimpleSymbol) new SimpleSymbol("cvfilter").readResolve();
        Lit630 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124427), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124421);
        Lit629 = (SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.NiotronCardView").readResolve();
        Lit628 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124166), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124160);
        Lit627 = IntNum.make(-13421773);
        Lit626 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124006), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124000);
        Lit625 = IntNum.make(-13421773);
        Lit624 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123846), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123840);
        Lit623 = IntNum.make(-13421773);
        Lit622 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123686), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123680);
        Lit621 = (SimpleSymbol) new SimpleSymbol("Vertical_Arrangement4").readResolve();
        Lit620 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123517), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123511);
        Lit619 = (SimpleSymbol) new SimpleSymbol("btnApplyFilter").readResolve();
        Lit618 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123355), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123349);
        Lit617 = IntNum.make(-13421773);
        Lit616 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123198), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123192);
        Lit615 = (SimpleSymbol) new SimpleSymbol("cvDate").readResolve();
        Lit614 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123044), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123038);
        Lit613 = (SimpleSymbol) new SimpleSymbol("p$darkmode").readResolve();
        SimpleSymbol simpleSymbol28 = Lit1076;
        Lit612 = PairWithPosition.make(simpleSymbol28, PairWithPosition.make(simpleSymbol28, PairWithPosition.make(simpleSymbol28, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124672), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124668), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124663);
        Lit611 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124653), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124638);
        Lit610 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124529), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124514);
        Lit609 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124320);
        SimpleSymbol simpleSymbol29 = Lit62;
        Lit608 = PairWithPosition.make(simpleSymbol29, PairWithPosition.make(simpleSymbol29, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124208), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124202);
        SimpleSymbol simpleSymbol30 = Lit1076;
        Lit607 = PairWithPosition.make(simpleSymbol30, PairWithPosition.make(simpleSymbol30, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123403), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123398);
        Lit606 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123284), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123269);
        Lit605 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123254), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123239);
        Lit604 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123058);
        Lit603 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123049), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123034);
        Lit602 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123009), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122994);
        SimpleSymbol simpleSymbol31 = Lit36;
        Lit601 = PairWithPosition.make(simpleSymbol31, PairWithPosition.make(simpleSymbol31, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122978), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122970);
        SimpleSymbol simpleSymbol32 = Lit36;
        Lit600 = PairWithPosition.make(simpleSymbol32, PairWithPosition.make(simpleSymbol32, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122954), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122946);
        Lit599 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122528), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122513);
        SimpleSymbol simpleSymbol33 = Lit36;
        Lit598 = PairWithPosition.make(simpleSymbol33, PairWithPosition.make(simpleSymbol33, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122498), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122490);
        SimpleSymbol simpleSymbol34 = Lit36;
        Lit597 = PairWithPosition.make(simpleSymbol34, PairWithPosition.make(simpleSymbol34, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122235), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122227);
        Lit596 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122117), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122102);
        Lit595 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122088);
        Lit594 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122079), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122064);
        Lit593 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121770);
        Lit592 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121761), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121746);
        Lit591 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121721), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121706);
        Lit590 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121417), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121402);
        SimpleSymbol simpleSymbol35 = Lit1076;
        Lit589 = PairWithPosition.make(simpleSymbol35, PairWithPosition.make(simpleSymbol35, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121233), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121228);
        Lit588 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121029);
        Lit587 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121020), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121005);
        SimpleSymbol simpleSymbol36 = Lit1076;
        Lit586 = PairWithPosition.make(simpleSymbol36, PairWithPosition.make(simpleSymbol36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120676), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120671);
        SimpleSymbol simpleSymbol37 = Lit1076;
        Lit585 = PairWithPosition.make(simpleSymbol37, PairWithPosition.make(simpleSymbol37, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120376), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120371);
        Lit584 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120259), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120244);
        Lit583 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120086), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120071);
        SimpleSymbol simpleSymbol38 = Lit1076;
        Lit582 = PairWithPosition.make(simpleSymbol38, PairWithPosition.make(simpleSymbol38, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119901), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119896);
        Lit581 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119697), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119682);
        Lit580 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119668), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119653);
        SimpleSymbol simpleSymbol39 = Lit1076;
        Lit579 = PairWithPosition.make(simpleSymbol39, PairWithPosition.make(simpleSymbol39, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119422), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119417);
        Lit578 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119218), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119203);
        SimpleSymbol simpleSymbol40 = Lit1076;
        Lit577 = PairWithPosition.make(simpleSymbol40, PairWithPosition.make(simpleSymbol40, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119033), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119028);
        Lit576 = (SimpleSymbol) new SimpleSymbol("Get").readResolve();
        SimpleSymbol simpleSymbol41 = Lit1076;
        Lit575 = PairWithPosition.make(simpleSymbol41, PairWithPosition.make(simpleSymbol41, PairWithPosition.make(simpleSymbol41, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124672), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124668), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124663);
        Lit574 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124653), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124638);
        Lit573 = (SimpleSymbol) new SimpleSymbol("$EndDt").readResolve();
        Lit572 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124529), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124514);
        Lit571 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124320);
        SimpleSymbol simpleSymbol42 = Lit62;
        Lit570 = PairWithPosition.make(simpleSymbol42, PairWithPosition.make(simpleSymbol42, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124208), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124202);
        Lit569 = (SimpleSymbol) new SimpleSymbol("Url").readResolve();
        SimpleSymbol simpleSymbol43 = Lit1076;
        Lit568 = PairWithPosition.make(simpleSymbol43, PairWithPosition.make(simpleSymbol43, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123403), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123398);
        Lit567 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123284), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123269);
        Lit566 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123254), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123239);
        Lit565 = (SimpleSymbol) new SimpleSymbol("$startDt").readResolve();
        Lit564 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123058);
        Lit563 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123049), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123034);
        Lit562 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123009), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122994);
        SimpleSymbol simpleSymbol44 = Lit36;
        Lit561 = PairWithPosition.make(simpleSymbol44, PairWithPosition.make(simpleSymbol44, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122978), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122970);
        SimpleSymbol simpleSymbol45 = Lit36;
        Lit560 = PairWithPosition.make(simpleSymbol45, PairWithPosition.make(simpleSymbol45, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122954), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122946);
        Lit559 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122528), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122513);
        SimpleSymbol simpleSymbol46 = Lit36;
        Lit558 = PairWithPosition.make(simpleSymbol46, PairWithPosition.make(simpleSymbol46, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122498), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122490);
        Lit557 = IntNum.make(3);
        SimpleSymbol simpleSymbol47 = Lit36;
        Lit556 = PairWithPosition.make(simpleSymbol47, PairWithPosition.make(simpleSymbol47, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122235), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122227);
        Lit555 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122117), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122102);
        Lit554 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122088);
        Lit553 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122079), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 122064);
        Lit552 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121770);
        Lit551 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121761), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121746);
        Lit550 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121721), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121706);
        Lit549 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121417), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121402);
        SimpleSymbol simpleSymbol48 = Lit1076;
        Lit548 = PairWithPosition.make(simpleSymbol48, PairWithPosition.make(simpleSymbol48, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121233), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121228);
        Lit547 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121029);
        Lit546 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121020), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121005);
        Lit545 = (SimpleSymbol) new SimpleSymbol("MakeInstant").readResolve();
        SimpleSymbol simpleSymbol49 = Lit1076;
        Lit544 = PairWithPosition.make(simpleSymbol49, PairWithPosition.make(simpleSymbol49, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120676), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120671);
        SimpleSymbol simpleSymbol50 = Lit1076;
        Lit543 = PairWithPosition.make(simpleSymbol50, PairWithPosition.make(simpleSymbol50, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120376), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120371);
        Lit542 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120259), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120244);
        Lit541 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120086), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120071);
        SimpleSymbol simpleSymbol51 = Lit1076;
        Lit540 = PairWithPosition.make(simpleSymbol51, PairWithPosition.make(simpleSymbol51, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119901), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119896);
        Lit539 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119697), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119682);
        Lit538 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119668), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119653);
        Lit537 = (SimpleSymbol) new SimpleSymbol("AddWeeks").readResolve();
        SimpleSymbol simpleSymbol52 = Lit1076;
        Lit536 = PairWithPosition.make(simpleSymbol52, PairWithPosition.make(simpleSymbol52, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119422), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119417);
        Lit535 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119218), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119203);
        Lit534 = IntNum.make(-7);
        Lit533 = (SimpleSymbol) new SimpleSymbol("AddDays").readResolve();
        SimpleSymbol simpleSymbol53 = Lit1076;
        Lit532 = PairWithPosition.make(simpleSymbol53, PairWithPosition.make(simpleSymbol53, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119033), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119028);
        Lit531 = (SimpleSymbol) new SimpleSymbol("$selection").readResolve();
        Lit530 = (SimpleSymbol) new SimpleSymbol("p$spinnerChange").readResolve();
        Lit529 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124082);
        SimpleSymbol simpleSymbol54 = Lit1076;
        Lit528 = PairWithPosition.make(simpleSymbol54, PairWithPosition.make(simpleSymbol54, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124058), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124053);
        Lit527 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123935), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123929);
        Lit526 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123761);
        Lit525 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115092);
        Lit524 = PairWithPosition.make(Lit1077, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115009), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114998);
        Lit523 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124082);
        SimpleSymbol simpleSymbol55 = Lit1076;
        Lit522 = PairWithPosition.make(simpleSymbol55, PairWithPosition.make(simpleSymbol55, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124058), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 124053);
        Lit521 = PairWithPosition.make(Lit62, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123935), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123929);
        Lit520 = (SimpleSymbol) new SimpleSymbol("GetValue").readResolve();
        Lit519 = (SimpleSymbol) new SimpleSymbol("TinyDBLogin").readResolve();
        Lit518 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 123761);
        Lit517 = (SimpleSymbol) new SimpleSymbol("LoadHtml").readResolve();
        Lit516 = PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115092);
        Lit515 = (SimpleSymbol) new SimpleSymbol("SetWebView").readResolve();
        Lit514 = PairWithPosition.make(Lit1077, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115009), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114998);
        Lit513 = (SimpleSymbol) new SimpleSymbol("Vertical_Arrangement3").readResolve();
        Lit512 = (SimpleSymbol) new SimpleSymbol("CreateWebView").readResolve();
        Lit511 = (SimpleSymbol) new SimpleSymbol("CustomWebView1").readResolve();
        Lit510 = (SimpleSymbol) new SimpleSymbol("$datasetlist").readResolve();
        Lit509 = (SimpleSymbol) new SimpleSymbol("$dates").readResolve();
        SimpleSymbol simpleSymbol56 = Lit1076;
        Lit508 = PairWithPosition.make(simpleSymbol56, PairWithPosition.make(simpleSymbol56, PairWithPosition.make(simpleSymbol56, PairWithPosition.make(simpleSymbol56, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121574), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121570), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121566), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121561);
        Lit507 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121455);
        SimpleSymbol simpleSymbol57 = Lit1076;
        Lit506 = PairWithPosition.make(simpleSymbol57, PairWithPosition.make(simpleSymbol57, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121307), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121302);
        Lit505 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121125), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121118), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121112);
        Lit504 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120974), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120968);
        Lit503 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120828), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120822);
        Lit502 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120681), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120675);
        Lit501 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120548), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120542);
        Lit500 = PairWithPosition.make(Lit1076, PairWithPosition.make(Lit34, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120411), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120406);
        Lit499 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120261), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120255);
        Lit498 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120112), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120106);
        Lit497 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119966), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119960);
        Lit496 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119828), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119822);
        Lit495 = PairWithPosition.make(Lit1076, PairWithPosition.make(Lit34, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119689), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119684);
        Lit494 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119539), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119533);
        Lit493 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119392), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119386);
        Lit492 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119244), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119238);
        Lit491 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119112), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119106);
        Lit490 = PairWithPosition.make(Lit1076, PairWithPosition.make(Lit34, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118975), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118970);
        Lit489 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118827), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118821);
        Lit488 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118485), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118479);
        Lit487 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118448), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118442);
        Lit486 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118235), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118229);
        SimpleSymbol simpleSymbol58 = Lit36;
        Lit485 = PairWithPosition.make(simpleSymbol58, PairWithPosition.make(simpleSymbol58, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118197), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118189);
        Lit484 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118148), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118137), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118131);
        Lit483 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118032);
        Lit482 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118002), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117996);
        Lit481 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117817);
        Lit480 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117483), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117477);
        SimpleSymbol simpleSymbol59 = Lit36;
        Lit479 = PairWithPosition.make(simpleSymbol59, PairWithPosition.make(simpleSymbol59, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117445), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117437);
        Lit478 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117396), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117385), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117379);
        Lit477 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117280);
        Lit476 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117250), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117244);
        Lit475 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117065);
        Lit474 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116717), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116711);
        SimpleSymbol simpleSymbol60 = Lit36;
        Lit473 = PairWithPosition.make(simpleSymbol60, PairWithPosition.make(simpleSymbol60, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116679), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116671);
        Lit472 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116630), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116619), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116613);
        Lit471 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116514);
        Lit470 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116484), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116478);
        Lit469 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116299);
        Lit468 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115941), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115935);
        SimpleSymbol simpleSymbol61 = Lit36;
        Lit467 = PairWithPosition.make(simpleSymbol61, PairWithPosition.make(simpleSymbol61, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115903), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115895);
        Lit466 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115854), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115843), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115837);
        Lit465 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115738);
        Lit464 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115708), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115702);
        Lit463 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115523);
        Lit462 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115163), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115157);
        SimpleSymbol simpleSymbol62 = Lit36;
        Lit461 = PairWithPosition.make(simpleSymbol62, PairWithPosition.make(simpleSymbol62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115125), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115117);
        Lit460 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115076), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115065), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115059);
        Lit459 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114960);
        Lit458 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114930), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114924);
        Lit457 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114745);
        Lit456 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114399), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114393);
        SimpleSymbol simpleSymbol63 = Lit36;
        Lit455 = PairWithPosition.make(simpleSymbol63, PairWithPosition.make(simpleSymbol63, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114361), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114353);
        Lit454 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114312), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114301), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114295);
        Lit453 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114196);
        Lit452 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114166), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114160);
        Lit451 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 113981);
        Lit450 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 113623), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 113617);
        Lit449 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 113577), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 113566), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 113560);
        Lit448 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 113461);
        Lit447 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 113431), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 113425);
        Lit446 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 113246);
        Lit445 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112975), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112969);
        Lit444 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112929), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112918), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112912);
        Lit443 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112813);
        Lit442 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112783), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112777);
        Lit441 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112598);
        Lit440 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112310), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112304);
        Lit439 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112264), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112253), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112247);
        Lit438 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112148);
        Lit437 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112118), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112112);
        Lit436 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 111933);
        SimpleSymbol simpleSymbol64 = Lit1076;
        Lit435 = PairWithPosition.make(simpleSymbol64, PairWithPosition.make(simpleSymbol64, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 111650), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 111645);
        Lit434 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 110725);
        SimpleSymbol simpleSymbol65 = Lit1076;
        Lit433 = PairWithPosition.make(simpleSymbol65, PairWithPosition.make(simpleSymbol65, PairWithPosition.make(simpleSymbol65, PairWithPosition.make(simpleSymbol65, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121574), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121570), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121566), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121561);
        Lit432 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121455);
        SimpleSymbol simpleSymbol66 = Lit1076;
        Lit431 = PairWithPosition.make(simpleSymbol66, PairWithPosition.make(simpleSymbol66, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121307), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121302);
        Lit430 = (SimpleSymbol) new SimpleSymbol("p$ShowChart").readResolve();
        Lit429 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121125), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121118), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 121112);
        Lit428 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120974), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120968);
        Lit427 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120828), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120822);
        Lit426 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120681), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120675);
        Lit425 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120548), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120542);
        Lit424 = PairWithPosition.make(Lit1076, PairWithPosition.make(Lit34, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120411), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120406);
        Lit423 = (SimpleSymbol) new SimpleSymbol("Check_Box3").readResolve();
        Lit422 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120261), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120255);
        Lit421 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120112), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 120106);
        Lit420 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119966), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119960);
        Lit419 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119828), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119822);
        Lit418 = PairWithPosition.make(Lit1076, PairWithPosition.make(Lit34, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119689), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119684);
        Lit417 = (SimpleSymbol) new SimpleSymbol("Check_Box2").readResolve();
        Lit416 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119539), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119533);
        Lit415 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119392), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119386);
        Lit414 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119244), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119238);
        Lit413 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119112), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 119106);
        Lit412 = PairWithPosition.make(Lit1076, PairWithPosition.make(Lit34, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118975), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118970);
        Lit411 = (SimpleSymbol) new SimpleSymbol("Check_Box1").readResolve();
        Lit410 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118827), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118821);
        Lit409 = (SimpleSymbol) new SimpleSymbol("$data").readResolve();
        Lit408 = (SimpleSymbol) new SimpleSymbol("$fiidiidata").readResolve();
        Lit407 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118485), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118479);
        Lit406 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118448), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118442);
        Lit405 = (SimpleSymbol) new SimpleSymbol("$dates_label").readResolve();
        Lit404 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118235), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118229);
        SimpleSymbol simpleSymbol67 = Lit36;
        Lit403 = PairWithPosition.make(simpleSymbol67, PairWithPosition.make(simpleSymbol67, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118197), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118189);
        Lit402 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118148), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118137), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118131);
        Lit401 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118032);
        Lit400 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 118002), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117996);
        Lit399 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117817);
        Lit398 = (SimpleSymbol) new SimpleSymbol("$fii_fut_oi").readResolve();
        Lit397 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117483), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117477);
        SimpleSymbol simpleSymbol68 = Lit36;
        Lit396 = PairWithPosition.make(simpleSymbol68, PairWithPosition.make(simpleSymbol68, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117445), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117437);
        Lit395 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117396), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117385), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117379);
        Lit394 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117280);
        Lit393 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117250), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117244);
        Lit392 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 117065);
        Lit391 = (SimpleSymbol) new SimpleSymbol("$fii_fut").readResolve();
        Lit390 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116717), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116711);
        SimpleSymbol simpleSymbol69 = Lit36;
        Lit389 = PairWithPosition.make(simpleSymbol69, PairWithPosition.make(simpleSymbol69, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116679), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116671);
        Lit388 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116630), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116619), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116613);
        Lit387 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116514);
        Lit386 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116484), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116478);
        Lit385 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 116299);
        Lit384 = (SimpleSymbol) new SimpleSymbol("$fii_puts").readResolve();
        Lit383 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115941), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115935);
        SimpleSymbol simpleSymbol70 = Lit36;
        Lit382 = PairWithPosition.make(simpleSymbol70, PairWithPosition.make(simpleSymbol70, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115903), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115895);
        Lit381 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115854), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115843), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115837);
        Lit380 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115738);
        Lit379 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115708), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115702);
        Lit378 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115523);
        Lit377 = (SimpleSymbol) new SimpleSymbol("$fii_calls").readResolve();
        Lit376 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115163), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115157);
        SimpleSymbol simpleSymbol71 = Lit36;
        Lit375 = PairWithPosition.make(simpleSymbol71, PairWithPosition.make(simpleSymbol71, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115125), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115117);
        Lit374 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115076), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115065), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 115059);
        Lit373 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114960);
        Lit372 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114930), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114924);
        Lit371 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114745);
        Lit370 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114399), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114393);
        SimpleSymbol simpleSymbol72 = Lit36;
        Lit369 = PairWithPosition.make(simpleSymbol72, PairWithPosition.make(simpleSymbol72, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114361), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114353);
        Lit368 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114312), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114301), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114295);
        Lit367 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114196);
        Lit366 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114166), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 114160);
        Lit365 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 113981);
        Lit364 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 113623), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 113617);
        Lit363 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 113577), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 113566), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 113560);
        Lit362 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 113461);
        Lit361 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 113431), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 113425);
        Lit360 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 113246);
        Lit359 = (SimpleSymbol) new SimpleSymbol("$fii_oi").readResolve();
        Lit358 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112975), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112969);
        Lit357 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112929), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112918), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112912);
        Lit356 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112813);
        Lit355 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112783), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112777);
        Lit354 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112598);
        Lit353 = (SimpleSymbol) new SimpleSymbol("$puts_oi").readResolve();
        Lit352 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112310), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112304);
        Lit351 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112264), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112253), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112247);
        Lit350 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112148);
        Lit349 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112118), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 112112);
        Lit348 = (SimpleSymbol) new SimpleSymbol("$item").readResolve();
        Lit347 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 111933);
        Lit346 = (SimpleSymbol) new SimpleSymbol("$calls_oi").readResolve();
        SimpleSymbol simpleSymbol73 = Lit1076;
        Lit345 = PairWithPosition.make(simpleSymbol73, PairWithPosition.make(simpleSymbol73, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 111650), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 111645);
        Lit344 = (SimpleSymbol) new SimpleSymbol("lblOITimeChart").readResolve();
        Lit343 = (SimpleSymbol) new SimpleSymbol("chartTitle").readResolve();
        Lit342 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 110725);
        Lit341 = (SimpleSymbol) new SimpleSymbol("p$selection").readResolve();
        SimpleSymbol simpleSymbol74 = Lit36;
        Lit340 = PairWithPosition.make(simpleSymbol74, PairWithPosition.make(simpleSymbol74, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 106901), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 106893);
        SimpleSymbol simpleSymbol75 = Lit62;
        Lit339 = PairWithPosition.make(simpleSymbol75, PairWithPosition.make(simpleSymbol75, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 106796), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 106790);
        SimpleSymbol simpleSymbol76 = Lit36;
        Lit338 = PairWithPosition.make(simpleSymbol76, PairWithPosition.make(simpleSymbol76, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 106758), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 106750);
        SimpleSymbol simpleSymbol77 = Lit36;
        Lit337 = PairWithPosition.make(simpleSymbol77, PairWithPosition.make(simpleSymbol77, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 106596), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 106588);
        SimpleSymbol simpleSymbol78 = Lit36;
        Lit336 = PairWithPosition.make(simpleSymbol78, PairWithPosition.make(simpleSymbol78, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 106901), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 106893);
        SimpleSymbol simpleSymbol79 = Lit62;
        Lit335 = PairWithPosition.make(simpleSymbol79, PairWithPosition.make(simpleSymbol79, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 106796), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 106790);
        SimpleSymbol simpleSymbol80 = Lit36;
        Lit334 = PairWithPosition.make(simpleSymbol80, PairWithPosition.make(simpleSymbol80, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 106758), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 106750);
        SimpleSymbol simpleSymbol81 = Lit36;
        Lit333 = PairWithPosition.make(simpleSymbol81, PairWithPosition.make(simpleSymbol81, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 106596), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 106588);
        SimpleSymbol simpleSymbol82 = Lit62;
        Lit332 = PairWithPosition.make(simpleSymbol82, PairWithPosition.make(simpleSymbol82, PairWithPosition.make(simpleSymbol82, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 103236), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 103231), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 103225);
        Lit331 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 103195), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 103189);
        Lit330 = PairWithPosition.make(Lit1076, PairWithPosition.make(Lit34, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 103164), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 103159);
        SimpleSymbol simpleSymbol83 = Lit1076;
        Lit329 = PairWithPosition.make(simpleSymbol83, PairWithPosition.make(simpleSymbol83, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 102786), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 102781);
        Lit328 = PairWithPosition.make(Lit34, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 102754);
        Lit327 = PairWithPosition.make(Lit34, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 102641);
        SimpleSymbol simpleSymbol84 = Lit62;
        Lit326 = PairWithPosition.make(simpleSymbol84, PairWithPosition.make(simpleSymbol84, PairWithPosition.make(simpleSymbol84, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 103236), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 103231), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 103225);
        Lit325 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 103195), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 103189);
        Lit324 = PairWithPosition.make(Lit1076, PairWithPosition.make(Lit34, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 103164), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 103159);
        Lit323 = (SimpleSymbol) new SimpleSymbol("$keyitem").readResolve();
        Lit322 = (SimpleSymbol) new SimpleSymbol("$result").readResolve();
        SimpleSymbol simpleSymbol85 = Lit1076;
        Lit321 = PairWithPosition.make(simpleSymbol85, PairWithPosition.make(simpleSymbol85, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 102786), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 102781);
        Lit320 = PairWithPosition.make(Lit34, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 102754);
        Lit319 = (SimpleSymbol) new SimpleSymbol("$ValueList").readResolve();
        Lit318 = PairWithPosition.make(Lit34, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 102641);
        Lit317 = (SimpleSymbol) new SimpleSymbol("$KeyList").readResolve();
        Lit316 = (SimpleSymbol) new SimpleSymbol("$Text").readResolve();
        Lit315 = (SimpleSymbol) new SimpleSymbol("p$replaceAll").readResolve();
        Lit314 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99281), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99275);
        SimpleSymbol simpleSymbol86 = Lit1076;
        Lit313 = PairWithPosition.make(simpleSymbol86, PairWithPosition.make(simpleSymbol86, PairWithPosition.make(simpleSymbol86, PairWithPosition.make(simpleSymbol86, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99247), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99243), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99239), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99234);
        Lit312 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99202), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99196);
        Lit311 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99106), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99100);
        Lit310 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99068), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99062);
        Lit309 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98648), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98642);
        Lit308 = (SimpleSymbol) new SimpleSymbol("proc").readResolve();
        Lit307 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99281), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99275);
        SimpleSymbol simpleSymbol87 = Lit1076;
        Lit306 = PairWithPosition.make(simpleSymbol87, PairWithPosition.make(simpleSymbol87, PairWithPosition.make(simpleSymbol87, PairWithPosition.make(simpleSymbol87, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99247), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99243), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99239), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99234);
        Lit305 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99202), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99196);
        Lit304 = (SimpleSymbol) new SimpleSymbol("$datasetList").readResolve();
        Lit303 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99106), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99100);
        Lit302 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99068), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99062);
        Lit301 = (SimpleSymbol) new SimpleSymbol("$list").readResolve();
        Lit300 = (SimpleSymbol) new SimpleSymbol("$temp").readResolve();
        Lit299 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98648), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98642);
        Lit298 = (SimpleSymbol) new SimpleSymbol("$labelList").readResolve();
        Lit297 = (SimpleSymbol) new SimpleSymbol("$title").readResolve();
        Lit296 = (SimpleSymbol) new SimpleSymbol("$type").readResolve();
        Lit295 = (SimpleSymbol) new SimpleSymbol("p$MakeWebString").readResolve();
        SimpleSymbol simpleSymbol88 = Lit62;
        Lit294 = PairWithPosition.make(simpleSymbol88, PairWithPosition.make(simpleSymbol88, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94516), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94510);
        SimpleSymbol simpleSymbol89 = Lit36;
        Lit293 = PairWithPosition.make(simpleSymbol89, PairWithPosition.make(simpleSymbol89, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94474), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94466);
        SimpleSymbol simpleSymbol90 = Lit36;
        Lit292 = PairWithPosition.make(simpleSymbol90, PairWithPosition.make(simpleSymbol90, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94439), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94431);
        SimpleSymbol simpleSymbol91 = Lit62;
        Lit291 = PairWithPosition.make(simpleSymbol91, PairWithPosition.make(simpleSymbol91, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94516), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94510);
        SimpleSymbol simpleSymbol92 = Lit36;
        Lit290 = PairWithPosition.make(simpleSymbol92, PairWithPosition.make(simpleSymbol92, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94474), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94466);
        SimpleSymbol simpleSymbol93 = Lit36;
        Lit289 = PairWithPosition.make(simpleSymbol93, PairWithPosition.make(simpleSymbol93, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94439), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94431);
        Lit288 = IntNum.make(Form.MAX_PERMISSION_NONCE);
        SimpleSymbol simpleSymbol94 = Lit62;
        Lit287 = PairWithPosition.make(simpleSymbol94, PairWithPosition.make(simpleSymbol94, PairWithPosition.make(simpleSymbol94, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90595), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90590), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90584);
        SimpleSymbol simpleSymbol95 = Lit62;
        Lit286 = PairWithPosition.make(simpleSymbol95, PairWithPosition.make(simpleSymbol95, PairWithPosition.make(simpleSymbol95, PairWithPosition.make(simpleSymbol95, PairWithPosition.make(simpleSymbol95, PairWithPosition.make(simpleSymbol95, PairWithPosition.make(simpleSymbol95, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90533), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90528), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90523), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90518), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90513), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90508), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90502);
        SimpleSymbol simpleSymbol96 = Lit62;
        Lit285 = PairWithPosition.make(simpleSymbol96, PairWithPosition.make(simpleSymbol96, PairWithPosition.make(simpleSymbol96, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90595), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90590), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90584);
        Lit284 = (SimpleSymbol) new SimpleSymbol("$LongShort").readResolve();
        SimpleSymbol simpleSymbol97 = Lit62;
        Lit283 = PairWithPosition.make(simpleSymbol97, PairWithPosition.make(simpleSymbol97, PairWithPosition.make(simpleSymbol97, PairWithPosition.make(simpleSymbol97, PairWithPosition.make(simpleSymbol97, PairWithPosition.make(simpleSymbol97, PairWithPosition.make(simpleSymbol97, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90533), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90528), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90523), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90518), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90513), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90508), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90502);
        Lit282 = (SimpleSymbol) new SimpleSymbol("$oi_per").readResolve();
        Lit281 = (SimpleSymbol) new SimpleSymbol("$oi_chg").readResolve();
        SimpleSymbol simpleSymbol98 = Lit62;
        Lit280 = PairWithPosition.make(simpleSymbol98, PairWithPosition.make(simpleSymbol98, PairWithPosition.make(simpleSymbol98, PairWithPosition.make(simpleSymbol98, PairWithPosition.make(simpleSymbol98, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99959), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99954), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99949), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99944), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99938);
        Lit279 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99681), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99670), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99664);
        Lit278 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99608);
        SimpleSymbol simpleSymbol99 = Lit62;
        Lit277 = PairWithPosition.make(simpleSymbol99, PairWithPosition.make(simpleSymbol99, PairWithPosition.make(simpleSymbol99, PairWithPosition.make(simpleSymbol99, PairWithPosition.make(simpleSymbol99, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99348), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99343), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99338), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99333), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99327);
        Lit276 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99070), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99059), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99053);
        Lit275 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98997);
        SimpleSymbol simpleSymbol100 = Lit62;
        Lit274 = PairWithPosition.make(simpleSymbol100, PairWithPosition.make(simpleSymbol100, PairWithPosition.make(simpleSymbol100, PairWithPosition.make(simpleSymbol100, PairWithPosition.make(simpleSymbol100, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98745), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98740), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98735), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98730), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98724);
        Lit273 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98467), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98456), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98450);
        Lit272 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98394);
        SimpleSymbol simpleSymbol101 = Lit36;
        Lit271 = PairWithPosition.make(simpleSymbol101, PairWithPosition.make(simpleSymbol101, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98120), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98112);
        Lit270 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98073), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98062), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98056);
        Lit269 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98000);
        Lit268 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97790), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97779), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97773);
        Lit267 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97717);
        SimpleSymbol simpleSymbol102 = Lit62;
        Lit266 = PairWithPosition.make(simpleSymbol102, PairWithPosition.make(simpleSymbol102, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97456), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97450);
        SimpleSymbol simpleSymbol103 = Lit36;
        Lit265 = PairWithPosition.make(simpleSymbol103, PairWithPosition.make(simpleSymbol103, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97427), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97419);
        Lit264 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97380), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97369), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97363);
        Lit263 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97307);
        Lit262 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97096), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97085), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97079);
        Lit261 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97023);
        SimpleSymbol simpleSymbol104 = Lit36;
        Lit260 = PairWithPosition.make(simpleSymbol104, PairWithPosition.make(simpleSymbol104, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 96664), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 96656);
        Lit259 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 96615), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 96604), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 96598);
        Lit258 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 96542);
        Lit257 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 96263), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 96252), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 96246);
        Lit256 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 96190);
        SimpleSymbol simpleSymbol105 = Lit36;
        Lit255 = PairWithPosition.make(simpleSymbol105, PairWithPosition.make(simpleSymbol105, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95882), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95874);
        Lit254 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95833), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95822), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95816);
        Lit253 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95760);
        Lit252 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95482), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95471), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95465);
        Lit251 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95409);
        SimpleSymbol simpleSymbol106 = Lit36;
        Lit250 = PairWithPosition.make(simpleSymbol106, PairWithPosition.make(simpleSymbol106, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95100), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95092);
        Lit249 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95053), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95042), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95036);
        Lit248 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94980);
        Lit247 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94767), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94756), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94750);
        Lit246 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94694);
        SimpleSymbol simpleSymbol107 = Lit62;
        Lit245 = PairWithPosition.make(simpleSymbol107, PairWithPosition.make(simpleSymbol107, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94432), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94426);
        SimpleSymbol simpleSymbol108 = Lit36;
        Lit244 = PairWithPosition.make(simpleSymbol108, PairWithPosition.make(simpleSymbol108, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94403), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94395);
        Lit243 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94356), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94345), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94339);
        Lit242 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94283);
        Lit241 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94071), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94060), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94054);
        Lit240 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93998);
        SimpleSymbol simpleSymbol109 = Lit36;
        Lit239 = PairWithPosition.make(simpleSymbol109, PairWithPosition.make(simpleSymbol109, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93637), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93629);
        Lit238 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93588), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93577), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93571);
        Lit237 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93515);
        Lit236 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93236), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93225), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93219);
        Lit235 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93163);
        SimpleSymbol simpleSymbol110 = Lit36;
        Lit234 = PairWithPosition.make(simpleSymbol110, PairWithPosition.make(simpleSymbol110, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92875), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92867);
        Lit233 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92826), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92815), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92809);
        Lit232 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92753);
        Lit231 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92474), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92463), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92457);
        Lit230 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92401);
        SimpleSymbol simpleSymbol111 = Lit36;
        Lit229 = PairWithPosition.make(simpleSymbol111, PairWithPosition.make(simpleSymbol111, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92093), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92085);
        Lit228 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92046), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92035), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92029);
        Lit227 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91973);
        Lit226 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91762), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91751), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91745);
        Lit225 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91689);
        SimpleSymbol simpleSymbol112 = Lit36;
        Lit224 = PairWithPosition.make(simpleSymbol112, PairWithPosition.make(simpleSymbol112, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91428), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91420);
        Lit223 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91381), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91370), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91364);
        Lit222 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91308);
        Lit221 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91096), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91085), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91079);
        Lit220 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91023);
        SimpleSymbol simpleSymbol113 = Lit62;
        Lit219 = PairWithPosition.make(simpleSymbol113, PairWithPosition.make(simpleSymbol113, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90725), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90719);
        Lit218 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90678), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90667), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90661);
        Lit217 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90605);
        SimpleSymbol simpleSymbol114 = Lit62;
        Lit216 = PairWithPosition.make(simpleSymbol114, PairWithPosition.make(simpleSymbol114, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90257), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90251);
        Lit215 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90210), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90199), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90193);
        Lit214 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90137);
        SimpleSymbol simpleSymbol115 = Lit36;
        Lit213 = PairWithPosition.make(simpleSymbol115, PairWithPosition.make(simpleSymbol115, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89769), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89761);
        Lit212 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89722), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89711), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89705);
        Lit211 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89649);
        Lit210 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89436), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89425), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89419);
        Lit209 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89363);
        SimpleSymbol simpleSymbol116 = Lit36;
        Lit208 = PairWithPosition.make(simpleSymbol116, PairWithPosition.make(simpleSymbol116, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89102), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89094);
        Lit207 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89055), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89044), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89038);
        Lit206 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88982);
        Lit205 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88769), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88758), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88752);
        Lit204 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88696);
        SimpleSymbol simpleSymbol117 = Lit62;
        Lit203 = PairWithPosition.make(simpleSymbol117, PairWithPosition.make(simpleSymbol117, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88396), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88390);
        Lit202 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88349), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88338), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88332);
        Lit201 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88276);
        SimpleSymbol simpleSymbol118 = Lit62;
        Lit200 = PairWithPosition.make(simpleSymbol118, PairWithPosition.make(simpleSymbol118, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 87926), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 87920);
        Lit199 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 87879), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 87868), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 87862);
        Lit198 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 87806);
        SimpleSymbol simpleSymbol119 = Lit62;
        Lit197 = PairWithPosition.make(simpleSymbol119, PairWithPosition.make(simpleSymbol119, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 87459), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 87453);
        SimpleSymbol simpleSymbol120 = Lit1076;
        Lit196 = PairWithPosition.make(simpleSymbol120, PairWithPosition.make(simpleSymbol120, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 87165), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 87160);
        Lit195 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86953), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86942), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86936);
        Lit194 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86837);
        SimpleSymbol simpleSymbol121 = Lit1076;
        Lit193 = PairWithPosition.make(simpleSymbol121, PairWithPosition.make(simpleSymbol121, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86726), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86721);
        Lit192 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86711), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86696);
        Lit191 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86399), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86384);
        Lit190 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86213), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86198);
        SimpleSymbol simpleSymbol122 = Lit62;
        Lit189 = PairWithPosition.make(simpleSymbol122, PairWithPosition.make(simpleSymbol122, PairWithPosition.make(simpleSymbol122, PairWithPosition.make(simpleSymbol122, PairWithPosition.make(simpleSymbol122, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99959), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99954), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99949), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99944), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99938);
        Lit188 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99681), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99670), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99664);
        Lit187 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99608);
        Lit186 = (SimpleSymbol) new SimpleSymbol("indexfuturesfii").readResolve();
        SimpleSymbol simpleSymbol123 = Lit62;
        Lit185 = PairWithPosition.make(simpleSymbol123, PairWithPosition.make(simpleSymbol123, PairWithPosition.make(simpleSymbol123, PairWithPosition.make(simpleSymbol123, PairWithPosition.make(simpleSymbol123, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99348), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99343), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99338), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99333), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99327);
        Lit184 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99070), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99059), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 99053);
        Lit183 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98997);
        Lit182 = (SimpleSymbol) new SimpleSymbol("stocksdii").readResolve();
        SimpleSymbol simpleSymbol124 = Lit62;
        Lit181 = PairWithPosition.make(simpleSymbol124, PairWithPosition.make(simpleSymbol124, PairWithPosition.make(simpleSymbol124, PairWithPosition.make(simpleSymbol124, PairWithPosition.make(simpleSymbol124, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98745), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98740), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98735), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98730), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98724);
        Lit180 = (SimpleSymbol) new SimpleSymbol("$diff").readResolve();
        Lit179 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98467), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98456), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98450);
        Lit178 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98394);
        Lit177 = (SimpleSymbol) new SimpleSymbol("stocksfii").readResolve();
        Lit176 = (SimpleSymbol) new SimpleSymbol("putsoidirection").readResolve();
        SimpleSymbol simpleSymbol125 = Lit36;
        Lit175 = PairWithPosition.make(simpleSymbol125, PairWithPosition.make(simpleSymbol125, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98120), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98112);
        Lit174 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98073), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98062), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98056);
        Lit173 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 98000);
        Lit172 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97790), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97779), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97773);
        Lit171 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97717);
        SimpleSymbol simpleSymbol126 = Lit62;
        Lit170 = PairWithPosition.make(simpleSymbol126, PairWithPosition.make(simpleSymbol126, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97456), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97450);
        SimpleSymbol simpleSymbol127 = Lit36;
        Lit169 = PairWithPosition.make(simpleSymbol127, PairWithPosition.make(simpleSymbol127, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97427), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97419);
        Lit168 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97380), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97369), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97363);
        Lit167 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97307);
        Lit166 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97096), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97085), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97079);
        Lit165 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 97023);
        Lit164 = (SimpleSymbol) new SimpleSymbol("putsoidiff").readResolve();
        SimpleSymbol simpleSymbol128 = Lit36;
        Lit163 = PairWithPosition.make(simpleSymbol128, PairWithPosition.make(simpleSymbol128, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 96664), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 96656);
        Lit162 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 96615), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 96604), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 96598);
        Lit161 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 96542);
        Lit160 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 96263), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 96252), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 96246);
        Lit159 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 96190);
        Lit158 = (SimpleSymbol) new SimpleSymbol("putsshortoichg").readResolve();
        SimpleSymbol simpleSymbol129 = Lit36;
        Lit157 = PairWithPosition.make(simpleSymbol129, PairWithPosition.make(simpleSymbol129, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95882), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95874);
        Lit156 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95833), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95822), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95816);
        Lit155 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95760);
        Lit154 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95482), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95471), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95465);
        Lit153 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95409);
        Lit152 = (SimpleSymbol) new SimpleSymbol("putslongoichg").readResolve();
        Lit151 = (SimpleSymbol) new SimpleSymbol("callsoidirection").readResolve();
        SimpleSymbol simpleSymbol130 = Lit36;
        Lit150 = PairWithPosition.make(simpleSymbol130, PairWithPosition.make(simpleSymbol130, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95100), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95092);
        Lit149 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95053), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95042), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 95036);
        Lit148 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94980);
        Lit147 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94767), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94756), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94750);
        Lit146 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94694);
        SimpleSymbol simpleSymbol131 = Lit62;
        Lit145 = PairWithPosition.make(simpleSymbol131, PairWithPosition.make(simpleSymbol131, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94432), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94426);
        SimpleSymbol simpleSymbol132 = Lit36;
        Lit144 = PairWithPosition.make(simpleSymbol132, PairWithPosition.make(simpleSymbol132, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94403), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94395);
        Lit143 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94356), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94345), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94339);
        Lit142 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94283);
        Lit141 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94071), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94060), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 94054);
        Lit140 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93998);
        Lit139 = (SimpleSymbol) new SimpleSymbol("callsoidiff").readResolve();
        SimpleSymbol simpleSymbol133 = Lit36;
        Lit138 = PairWithPosition.make(simpleSymbol133, PairWithPosition.make(simpleSymbol133, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93637), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93629);
        Lit137 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93588), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93577), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93571);
        Lit136 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93515);
        Lit135 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93236), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93225), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93219);
        Lit134 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 93163);
        Lit133 = (SimpleSymbol) new SimpleSymbol("callsshortoichg").readResolve();
        SimpleSymbol simpleSymbol134 = Lit36;
        Lit132 = PairWithPosition.make(simpleSymbol134, PairWithPosition.make(simpleSymbol134, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92875), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92867);
        Lit131 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92826), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92815), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92809);
        Lit130 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92753);
        Lit129 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92474), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92463), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92457);
        Lit128 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92401);
        Lit127 = (SimpleSymbol) new SimpleSymbol("p$positive").readResolve();
        Lit126 = (SimpleSymbol) new SimpleSymbol("p$htmltag").readResolve();
        Lit125 = (SimpleSymbol) new SimpleSymbol("callslongoichg").readResolve();
        Lit124 = (SimpleSymbol) new SimpleSymbol("putsdirection").readResolve();
        SimpleSymbol simpleSymbol135 = Lit36;
        Lit123 = PairWithPosition.make(simpleSymbol135, PairWithPosition.make(simpleSymbol135, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92093), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92085);
        Lit122 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92046), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92035), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 92029);
        Lit121 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91973);
        Lit120 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91762), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91751), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91745);
        Lit119 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91689);
        SimpleSymbol simpleSymbol136 = Lit36;
        Lit118 = PairWithPosition.make(simpleSymbol136, PairWithPosition.make(simpleSymbol136, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91428), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91420);
        Lit117 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91381), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91370), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91364);
        Lit116 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91308);
        Lit115 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91096), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91085), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91079);
        Lit114 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 91023);
        Lit113 = (SimpleSymbol) new SimpleSymbol("putsdiff").readResolve();
        SimpleSymbol simpleSymbol137 = Lit62;
        Lit112 = PairWithPosition.make(simpleSymbol137, PairWithPosition.make(simpleSymbol137, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90725), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90719);
        Lit111 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90678), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90667), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90661);
        Lit110 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90605);
        Lit109 = (SimpleSymbol) new SimpleSymbol("putsshort").readResolve();
        SimpleSymbol simpleSymbol138 = Lit62;
        Lit108 = PairWithPosition.make(simpleSymbol138, PairWithPosition.make(simpleSymbol138, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90257), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90251);
        Lit107 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90210), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90199), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90193);
        Lit106 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 90137);
        Lit105 = (SimpleSymbol) new SimpleSymbol("putslong").readResolve();
        Lit104 = (SimpleSymbol) new SimpleSymbol("callsdirection").readResolve();
        SimpleSymbol simpleSymbol139 = Lit36;
        Lit103 = PairWithPosition.make(simpleSymbol139, PairWithPosition.make(simpleSymbol139, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89769), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89761);
        Lit102 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89722), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89711), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89705);
        Lit101 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89649);
        Lit100 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89436), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89425), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89419);
        Lit99 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89363);
        SimpleSymbol simpleSymbol140 = Lit36;
        Lit98 = PairWithPosition.make(simpleSymbol140, PairWithPosition.make(simpleSymbol140, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89102), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89094);
        Lit97 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89055), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89044), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 89038);
        Lit96 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88982);
        Lit95 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88769), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88758), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88752);
        Lit94 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88696);
        Lit93 = (SimpleSymbol) new SimpleSymbol("callsdiff").readResolve();
        SimpleSymbol simpleSymbol141 = Lit62;
        Lit92 = PairWithPosition.make(simpleSymbol141, PairWithPosition.make(simpleSymbol141, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88396), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88390);
        Lit91 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88349), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88338), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88332);
        Lit90 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 88276);
        Lit89 = (SimpleSymbol) new SimpleSymbol("callsshort").readResolve();
        SimpleSymbol simpleSymbol142 = Lit62;
        Lit88 = PairWithPosition.make(simpleSymbol142, PairWithPosition.make(simpleSymbol142, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 87926), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 87920);
        Lit87 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 87879), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 87868), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 87862);
        Lit86 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 87806);
        Lit85 = (SimpleSymbol) new SimpleSymbol("p$lakh").readResolve();
        Lit84 = (SimpleSymbol) new SimpleSymbol("callslong").readResolve();
        SimpleSymbol simpleSymbol143 = Lit62;
        Lit83 = PairWithPosition.make(simpleSymbol143, PairWithPosition.make(simpleSymbol143, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 87459), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 87453);
        Lit82 = (SimpleSymbol) new SimpleSymbol("Label1").readResolve();
        Lit80 = (SimpleSymbol) new SimpleSymbol("Visible").readResolve();
        Lit79 = (SimpleSymbol) new SimpleSymbol("Vertical_Scroll_Arrangement1").readResolve();
        SimpleSymbol simpleSymbol144 = Lit1076;
        Lit78 = PairWithPosition.make(simpleSymbol144, PairWithPosition.make(simpleSymbol144, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 87165), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 87160);
        Lit77 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1078, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86953), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86942), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86936);
        Lit76 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86837);
        Lit75 = (SimpleSymbol) new SimpleSymbol("JsonTextDecode").readResolve();
        Lit74 = (SimpleSymbol) new SimpleSymbol("Web1").readResolve();
        SimpleSymbol simpleSymbol145 = Lit1076;
        Lit73 = PairWithPosition.make(simpleSymbol145, PairWithPosition.make(simpleSymbol145, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86726), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86721);
        Lit72 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86711), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86696);
        Lit71 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86399), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86384);
        Lit70 = (SimpleSymbol) new SimpleSymbol("Label25").readResolve();
        Lit69 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86213), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 86198);
        Lit68 = (SimpleSymbol) new SimpleSymbol("Instant").readResolve();
        Lit67 = (SimpleSymbol) new SimpleSymbol("Date_Picker1").readResolve();
        Lit66 = (SimpleSymbol) new SimpleSymbol("p$fiidii").readResolve();
        SimpleSymbol simpleSymbol146 = Lit36;
        Lit65 = PairWithPosition.make(simpleSymbol146, PairWithPosition.make(simpleSymbol146, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 82637), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 82629);
        SimpleSymbol simpleSymbol147 = Lit36;
        Lit64 = PairWithPosition.make(simpleSymbol147, PairWithPosition.make(simpleSymbol147, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 82401), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 82393);
        SimpleSymbol simpleSymbol148 = Lit36;
        Lit63 = PairWithPosition.make(simpleSymbol148, PairWithPosition.make(simpleSymbol148, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 82162), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 82154);
        SimpleSymbol simpleSymbol149 = Lit36;
        Lit61 = PairWithPosition.make(simpleSymbol149, PairWithPosition.make(simpleSymbol149, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 82637), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 82629);
        Lit60 = (SimpleSymbol) new SimpleSymbol("Text").readResolve();
        Lit59 = IntNum.make(-834762);
        Lit58 = IntNum.make(-11751600);
        SimpleSymbol simpleSymbol150 = Lit36;
        Lit57 = PairWithPosition.make(simpleSymbol150, PairWithPosition.make(simpleSymbol150, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 82401), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 82393);
        Lit56 = (SimpleSymbol) new SimpleSymbol("TextColor").readResolve();
        Lit55 = IntNum.make(-13108);
        Lit54 = IntNum.make(-6684775);
        SimpleSymbol simpleSymbol151 = Lit36;
        Lit53 = PairWithPosition.make(simpleSymbol151, PairWithPosition.make(simpleSymbol151, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 82162), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 82154);
        Lit52 = (SimpleSymbol) new SimpleSymbol("$value").readResolve();
        Lit51 = (SimpleSymbol) new SimpleSymbol("BackgroundColor").readResolve();
        Lit50 = (SimpleSymbol) new SimpleSymbol("com.google.appinventor.components.runtime.Label").readResolve();
        Lit49 = (SimpleSymbol) new SimpleSymbol("$label").readResolve();
        Lit48 = (SimpleSymbol) new SimpleSymbol("p$direction").readResolve();
        SimpleSymbol simpleSymbol152 = Lit36;
        Lit47 = PairWithPosition.make(simpleSymbol152, PairWithPosition.make(simpleSymbol152, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 77921), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 77913);
        SimpleSymbol simpleSymbol153 = Lit36;
        Lit46 = PairWithPosition.make(simpleSymbol153, PairWithPosition.make(simpleSymbol153, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 77921), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 77913);
        Lit45 = IntNum.make(0);
        Lit44 = (SimpleSymbol) new SimpleSymbol("$x").readResolve();
        Lit43 = (SimpleSymbol) new SimpleSymbol("p$color").readResolve();
        Lit42 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74577), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74571);
        Lit41 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74561), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74546);
        Lit40 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74523), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74508);
        SimpleSymbol simpleSymbol154 = Lit36;
        Lit39 = PairWithPosition.make(simpleSymbol154, PairWithPosition.make(simpleSymbol154, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74492), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74484);
        SimpleSymbol simpleSymbol155 = Lit34;
        Lit38 = PairWithPosition.make(simpleSymbol155, PairWithPosition.make(simpleSymbol155, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74083), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74077);
        Lit37 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74047);
        Lit35 = (SimpleSymbol) new SimpleSymbol("SelectionIndex").readResolve();
        Lit33 = (SimpleSymbol) new SimpleSymbol("Elements").readResolve();
        Lit32 = (SimpleSymbol) new SimpleSymbol("Spinner1").readResolve();
        Lit31 = IntNum.make(1);
        Lit30 = IntNum.make(4);
        Lit29 = IntNum.make(2);
        Lit28 = PairWithPosition.make(Lit34, PairWithPosition.make(Lit1076, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74577), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74571);
        Lit27 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74561), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74546);
        Lit26 = PairWithPosition.make(Lit1075, PairWithPosition.make(Lit36, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74523), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74508);
        SimpleSymbol simpleSymbol156 = Lit36;
        Lit25 = PairWithPosition.make(simpleSymbol156, PairWithPosition.make(simpleSymbol156, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74492), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74484);
        Lit24 = (SimpleSymbol) new SimpleSymbol("$number").readResolve();
        Lit23 = IntNum.make(-1);
        Lit22 = (SimpleSymbol) new SimpleSymbol("Now").readResolve();
        Lit21 = (SimpleSymbol) new SimpleSymbol("AddMonths").readResolve();
        Lit20 = (SimpleSymbol) new SimpleSymbol("FormatDate").readResolve();
        Lit19 = (SimpleSymbol) new SimpleSymbol("Clock1").readResolve();
        SimpleSymbol simpleSymbol157 = Lit34;
        Lit18 = PairWithPosition.make(simpleSymbol157, PairWithPosition.make(simpleSymbol157, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74083), "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74077);
        Lit17 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 74047);
        Lit16 = (SimpleSymbol) new SimpleSymbol("$addmonth").readResolve();
        Lit15 = (SimpleSymbol) new SimpleSymbol("p$add_months").readResolve();
        Lit14 = (SimpleSymbol) new SimpleSymbol("g$labelList").readResolve();
        Lit13 = (SimpleSymbol) new SimpleSymbol("g$chartdata").readResolve();
        Lit12 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 61537);
        Lit11 = PairWithPosition.make(Lit62, LList.Empty, "/tmp/1697048046080_0.04117344744990048-0/youngandroidproject/../src/com/niotron/tmk_june/vt118/scrFIIDII.yail", 61537);
        Lit10 = (SimpleSymbol) new SimpleSymbol("g$filter").readResolve();
        Lit9 = (SimpleSymbol) new SimpleSymbol("g$fiidiidata").readResolve();
        Lit8 = (SimpleSymbol) new SimpleSymbol("g$datasetList").readResolve();
        Lit7 = (SimpleSymbol) new SimpleSymbol("g$type").readResolve();
        Lit6 = (SimpleSymbol) new SimpleSymbol("g$title").readResolve();
        Lit5 = (SimpleSymbol) new SimpleSymbol("g$lastfiidiidt").readResolve();
        Lit4 = (SimpleSymbol) new SimpleSymbol("g$fiidiitdy").readResolve();
        Lit3 = (SimpleSymbol) new SimpleSymbol("g$fiidiicsv").readResolve();
        Lit2 = (SimpleSymbol) new SimpleSymbol("*the-null-value*").readResolve();
        Lit1 = (SimpleSymbol) new SimpleSymbol("getMessage").readResolve();
        Lit0 = (SimpleSymbol) new SimpleSymbol("scrFIIDII").readResolve();
    }

    public scrFIIDII() {
        ModuleInfo.register(this);
        frame frameVar = new frame();
        frameVar.$main = this;
        this.get$Mnsimple$Mnname = new ModuleMethod(frameVar, 11, Lit1061, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.onCreate = new ModuleMethod(frameVar, 12, "onCreate", FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.android$Mnlog$Mnform = new ModuleMethod(frameVar, 13, Lit1062, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.add$Mnto$Mnform$Mnenvironment = new ModuleMethod(frameVar, 14, Lit1063, 8194);
        this.lookup$Mnin$Mnform$Mnenvironment = new ModuleMethod(frameVar, 15, Lit1064, 8193);
        this.is$Mnbound$Mnin$Mnform$Mnenvironment = new ModuleMethod(frameVar, 17, Lit1065, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.add$Mnto$Mnglobal$Mnvar$Mnenvironment = new ModuleMethod(frameVar, 18, Lit1066, 8194);
        this.add$Mnto$Mnevents = new ModuleMethod(frameVar, 19, Lit1067, 8194);
        this.add$Mnto$Mncomponents = new ModuleMethod(frameVar, 20, Lit1068, 16388);
        this.add$Mnto$Mnglobal$Mnvars = new ModuleMethod(frameVar, 21, Lit1069, 8194);
        this.add$Mnto$Mnform$Mndo$Mnafter$Mncreation = new ModuleMethod(frameVar, 22, Lit1070, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.send$Mnerror = new ModuleMethod(frameVar, 23, Lit1071, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.process$Mnexception = new ModuleMethod(frameVar, 24, "process-exception", FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.dispatchEvent = new ModuleMethod(frameVar, 25, Lit1072, 16388);
        this.dispatchGenericEvent = new ModuleMethod(frameVar, 26, Lit1073, 16388);
        this.lookup$Mnhandler = new ModuleMethod(frameVar, 27, Lit1074, 8194);
        ModuleMethod moduleMethod = new ModuleMethod(frameVar, 28, null, 0);
        moduleMethod.setProperty("source-location", "/tmp/runtime5309383982059515266.scm:627");
        lambda$Fn1 = moduleMethod;
        this.$define = new ModuleMethod(frameVar, 29, "$define", 0);
        lambda$Fn2 = new ModuleMethod(frameVar, 30, null, 0);
        lambda$Fn3 = new ModuleMethod(frameVar, 31, null, 0);
        lambda$Fn4 = new ModuleMethod(frameVar, 32, null, 0);
        lambda$Fn5 = new ModuleMethod(frameVar, 33, null, 0);
        lambda$Fn6 = new ModuleMethod(frameVar, 34, null, 0);
        lambda$Fn7 = new ModuleMethod(frameVar, 35, null, 0);
        lambda$Fn8 = new ModuleMethod(frameVar, 36, null, 0);
        lambda$Fn9 = new ModuleMethod(frameVar, 37, null, 0);
        lambda$Fn10 = new ModuleMethod(frameVar, 38, null, 0);
        lambda$Fn11 = new ModuleMethod(frameVar, 39, null, 0);
        lambda$Fn12 = new ModuleMethod(frameVar, 40, null, 0);
        lambda$Fn15 = new ModuleMethod(frameVar, 41, null, 0);
        lambda$Fn14 = new ModuleMethod(frameVar, 42, null, 0);
        lambda$Fn17 = new ModuleMethod(frameVar, 43, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn19 = new ModuleMethod(frameVar, 44, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn18 = new ModuleMethod(frameVar, 45, null, 0);
        lambda$Fn20 = new ModuleMethod(frameVar, 46, null, 8194);
        lambda$Fn22 = new ModuleMethod(frameVar, 47, null, 8194);
        lambda$Fn21 = new ModuleMethod(frameVar, 48, null, 0);
        lambda$Fn23 = new ModuleMethod(frameVar, 49, null, 0);
        lambda$Fn25 = new ModuleMethod(frameVar, 50, null, 0);
        lambda$Fn24 = new ModuleMethod(frameVar, 51, null, 0);
        lambda$Fn26 = new ModuleMethod(frameVar, 52, null, 12291);
        lambda$Fn28 = new ModuleMethod(frameVar, 53, null, 12291);
        lambda$Fn27 = new ModuleMethod(frameVar, 54, null, 0);
        lambda$Fn29 = new ModuleMethod(frameVar, 55, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn31 = new ModuleMethod(frameVar, 56, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn30 = new ModuleMethod(frameVar, 57, null, 0);
        lambda$Fn32 = new ModuleMethod(frameVar, 58, null, 16388);
        lambda$Fn35 = new ModuleMethod(frameVar, 59, null, 16388);
        lambda$Fn34 = new ModuleMethod(frameVar, 60, null, 0);
        lambda$Fn37 = new ModuleMethod(frameVar, 61, null, 12291);
        lambda$Fn40 = new ModuleMethod(frameVar, 62, null, 12291);
        lambda$Fn39 = new ModuleMethod(frameVar, 63, null, 0);
        lambda$Fn42 = new ModuleMethod(frameVar, 64, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn44 = new ModuleMethod(frameVar, 65, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn43 = new ModuleMethod(frameVar, 66, null, 0);
        lambda$Fn45 = new ModuleMethod(frameVar, 67, null, 0);
        lambda$Fn48 = new ModuleMethod(frameVar, 68, null, 0);
        lambda$Fn47 = new ModuleMethod(frameVar, 69, null, 0);
        lambda$Fn50 = new ModuleMethod(frameVar, 70, null, 8194);
        lambda$Fn52 = new ModuleMethod(frameVar, 71, null, 8194);
        lambda$Fn51 = new ModuleMethod(frameVar, 72, null, 0);
        lambda$Fn53 = new ModuleMethod(frameVar, 73, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn55 = new ModuleMethod(frameVar, 74, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn54 = new ModuleMethod(frameVar, 75, null, 0);
        proc$Fn57 = new ModuleMethod(frameVar, 76, Lit308, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        proc$Fn58 = new ModuleMethod(frameVar, 77, Lit308, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn56 = new ModuleMethod(frameVar, 78, null, 0);
        proc$Fn61 = new ModuleMethod(frameVar, 79, Lit308, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        proc$Fn62 = new ModuleMethod(frameVar, 80, Lit308, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn60 = new ModuleMethod(frameVar, 81, null, 0);
        lambda$Fn59 = new ModuleMethod(frameVar, 82, null, 0);
        lambda$Fn63 = new ModuleMethod(frameVar, 83, null, 0);
        this.scrFIIDII$BackPressed = new ModuleMethod(frameVar, 84, Lit688, 0);
        this.scrFIIDII$Initialize = new ModuleMethod(frameVar, 85, Lit696, 0);
        lambda$Fn64 = new ModuleMethod(frameVar, 86, null, 0);
        lambda$Fn65 = new ModuleMethod(frameVar, 87, null, 0);
        lambda$Fn66 = new ModuleMethod(frameVar, 88, null, 0);
        lambda$Fn67 = new ModuleMethod(frameVar, 89, null, 0);
        lambda$Fn68 = new ModuleMethod(frameVar, 90, null, 0);
        lambda$Fn69 = new ModuleMethod(frameVar, 91, null, 0);
        this.btnBack$Click = new ModuleMethod(frameVar, 92, Lit719, 0);
        lambda$Fn70 = new ModuleMethod(frameVar, 93, null, 0);
        lambda$Fn71 = new ModuleMethod(frameVar, 94, null, 0);
        lambda$Fn72 = new ModuleMethod(frameVar, 95, null, 0);
        lambda$Fn73 = new ModuleMethod(frameVar, 96, null, 0);
        this.Button1$Click = new ModuleMethod(frameVar, 97, Lit739, 0);
        lambda$Fn74 = new ModuleMethod(frameVar, 98, null, 0);
        lambda$Fn75 = new ModuleMethod(frameVar, 99, null, 0);
        lambda$Fn76 = new ModuleMethod(frameVar, 100, null, 0);
        lambda$Fn77 = new ModuleMethod(frameVar, 101, null, 0);
        lambda$Fn78 = new ModuleMethod(frameVar, 102, null, 0);
        lambda$Fn79 = new ModuleMethod(frameVar, 103, null, 0);
        this.Horizontal_Arrangement22$Click = new ModuleMethod(frameVar, 104, Lit752, 0);
        lambda$Fn80 = new ModuleMethod(frameVar, 105, null, 0);
        lambda$Fn81 = new ModuleMethod(frameVar, 106, null, 0);
        lambda$Fn82 = new ModuleMethod(frameVar, 107, null, 0);
        lambda$Fn83 = new ModuleMethod(frameVar, 108, null, 0);
        lambda$Fn84 = new ModuleMethod(frameVar, 109, null, 0);
        lambda$Fn85 = new ModuleMethod(frameVar, 110, null, 0);
        lambda$Fn86 = new ModuleMethod(frameVar, 111, null, 0);
        lambda$Fn87 = new ModuleMethod(frameVar, 112, null, 0);
        this.Spinner1$AfterSelecting = new ModuleMethod(frameVar, 113, Lit769, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        lambda$Fn88 = new ModuleMethod(frameVar, 114, null, 0);
        lambda$Fn89 = new ModuleMethod(frameVar, 115, null, 0);
        lambda$Fn90 = new ModuleMethod(frameVar, 116, null, 0);
        lambda$Fn91 = new ModuleMethod(frameVar, 117, null, 0);
        lambda$Fn92 = new ModuleMethod(frameVar, 118, null, 0);
        lambda$Fn93 = new ModuleMethod(frameVar, 119, null, 0);
        lambda$Fn94 = new ModuleMethod(frameVar, 120, null, 0);
        lambda$Fn95 = new ModuleMethod(frameVar, 121, null, 0);
        lambda$Fn96 = new ModuleMethod(frameVar, 122, null, 0);
        lambda$Fn97 = new ModuleMethod(frameVar, 123, null, 0);
        lambda$Fn98 = new ModuleMethod(frameVar, 124, null, 0);
        lambda$Fn99 = new ModuleMethod(frameVar, 125, null, 0);
        lambda$Fn100 = new ModuleMethod(frameVar, 126, null, 0);
        lambda$Fn101 = new ModuleMethod(frameVar, WorkQueueKt.MASK, null, 0);
        lambda$Fn102 = new ModuleMethod(frameVar, 128, null, 0);
        lambda$Fn103 = new ModuleMethod(frameVar, 129, null, 0);
        lambda$Fn104 = new ModuleMethod(frameVar, 130, null, 0);
        lambda$Fn105 = new ModuleMethod(frameVar, 131, null, 0);
        lambda$Fn106 = new ModuleMethod(frameVar, 132, null, 0);
        lambda$Fn107 = new ModuleMethod(frameVar, 133, null, 0);
        lambda$Fn108 = new ModuleMethod(frameVar, 134, null, 0);
        this.btnApplyFilter$Click = new ModuleMethod(frameVar, 135, Lit807, 0);
        lambda$Fn110 = new ModuleMethod(frameVar, 136, null, 0);
        lambda$Fn111 = new ModuleMethod(frameVar, 137, null, 0);
        lambda$Fn112 = new ModuleMethod(frameVar, 138, null, 0);
        lambda$Fn113 = new ModuleMethod(frameVar, 139, null, 0);
        this.cvDate$Click = new ModuleMethod(frameVar, 140, Lit817, 0);
        lambda$Fn114 = new ModuleMethod(frameVar, 141, null, 0);
        lambda$Fn115 = new ModuleMethod(frameVar, 142, null, 0);
        lambda$Fn116 = new ModuleMethod(frameVar, 143, null, 0);
        lambda$Fn117 = new ModuleMethod(frameVar, 144, null, 0);
        this.Date_Picker1$AfterDateSet = new ModuleMethod(frameVar, 145, Lit829, 0);
        lambda$Fn118 = new ModuleMethod(frameVar, 146, null, 0);
        lambda$Fn119 = new ModuleMethod(frameVar, 147, null, 0);
        lambda$Fn120 = new ModuleMethod(frameVar, 148, null, 0);
        lambda$Fn121 = new ModuleMethod(frameVar, 149, null, 0);
        lambda$Fn122 = new ModuleMethod(frameVar, 150, null, 0);
        lambda$Fn123 = new ModuleMethod(frameVar, 151, null, 0);
        lambda$Fn124 = new ModuleMethod(frameVar, 152, null, 0);
        lambda$Fn125 = new ModuleMethod(frameVar, 153, null, 0);
        lambda$Fn126 = new ModuleMethod(frameVar, 154, null, 0);
        lambda$Fn127 = new ModuleMethod(frameVar, 155, null, 0);
        lambda$Fn128 = new ModuleMethod(frameVar, 156, null, 0);
        lambda$Fn129 = new ModuleMethod(frameVar, 157, null, 0);
        lambda$Fn130 = new ModuleMethod(frameVar, 158, null, 0);
        lambda$Fn131 = new ModuleMethod(frameVar, 159, null, 0);
        lambda$Fn132 = new ModuleMethod(frameVar, ComponentConstants.TEXTBOX_PREFERRED_WIDTH, null, 0);
        lambda$Fn133 = new ModuleMethod(frameVar, 161, null, 0);
        lambda$Fn134 = new ModuleMethod(frameVar, 162, null, 0);
        lambda$Fn135 = new ModuleMethod(frameVar, 163, null, 0);
        lambda$Fn136 = new ModuleMethod(frameVar, 164, null, 0);
        lambda$Fn137 = new ModuleMethod(frameVar, 165, null, 0);
        lambda$Fn138 = new ModuleMethod(frameVar, 166, null, 0);
        lambda$Fn139 = new ModuleMethod(frameVar, 167, null, 0);
        lambda$Fn140 = new ModuleMethod(frameVar, 168, null, 0);
        lambda$Fn141 = new ModuleMethod(frameVar, 169, null, 0);
        lambda$Fn142 = new ModuleMethod(frameVar, 170, null, 0);
        lambda$Fn143 = new ModuleMethod(frameVar, 171, null, 0);
        lambda$Fn144 = new ModuleMethod(frameVar, 172, null, 0);
        lambda$Fn145 = new ModuleMethod(frameVar, 173, null, 0);
        lambda$Fn146 = new ModuleMethod(frameVar, 174, null, 0);
        lambda$Fn147 = new ModuleMethod(frameVar, 175, null, 0);
        lambda$Fn148 = new ModuleMethod(frameVar, 176, null, 0);
        lambda$Fn149 = new ModuleMethod(frameVar, 177, null, 0);
        lambda$Fn150 = new ModuleMethod(frameVar, 178, null, 0);
        lambda$Fn151 = new ModuleMethod(frameVar, 179, null, 0);
        lambda$Fn152 = new ModuleMethod(frameVar, 180, null, 0);
        lambda$Fn153 = new ModuleMethod(frameVar, 181, null, 0);
        lambda$Fn154 = new ModuleMethod(frameVar, 182, null, 0);
        lambda$Fn155 = new ModuleMethod(frameVar, 183, null, 0);
        lambda$Fn156 = new ModuleMethod(frameVar, 184, null, 0);
        lambda$Fn157 = new ModuleMethod(frameVar, 185, null, 0);
        lambda$Fn158 = new ModuleMethod(frameVar, 186, null, 0);
        lambda$Fn159 = new ModuleMethod(frameVar, 187, null, 0);
        lambda$Fn160 = new ModuleMethod(frameVar, 188, null, 0);
        lambda$Fn161 = new ModuleMethod(frameVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_DIALOG_FLAG, null, 0);
        lambda$Fn162 = new ModuleMethod(frameVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SEEK, null, 0);
        lambda$Fn163 = new ModuleMethod(frameVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PLAY, null, 0);
        lambda$Fn164 = new ModuleMethod(frameVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE, null, 0);
        lambda$Fn165 = new ModuleMethod(frameVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_STOP, null, 0);
        this.cvOITimeChart$Click = new ModuleMethod(frameVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SOURCE, Lit900, 0);
        lambda$Fn166 = new ModuleMethod(frameVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN, null, 0);
        lambda$Fn167 = new ModuleMethod(frameVar, FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_DURATION, null, 0);
        lambda$Fn168 = new ModuleMethod(frameVar, 197, null, 0);
        lambda$Fn169 = new ModuleMethod(frameVar, 198, null, 0);
        lambda$Fn170 = new ModuleMethod(frameVar, 199, null, 0);
        lambda$Fn171 = new ModuleMethod(frameVar, 200, null, 0);
        lambda$Fn172 = new ModuleMethod(frameVar, ErrorMessages.ERROR_CAMERA_NO_IMAGE_RETURNED, null, 0);
        lambda$Fn173 = new ModuleMethod(frameVar, ErrorMessages.ERROR_NO_CAMERA_PERMISSION, null, 0);
        lambda$Fn174 = new ModuleMethod(frameVar, 203, null, 0);
        lambda$Fn175 = new ModuleMethod(frameVar, 204, null, 0);
        lambda$Fn176 = new ModuleMethod(frameVar, 205, null, 0);
        lambda$Fn177 = new ModuleMethod(frameVar, 206, null, 0);
        lambda$Fn178 = new ModuleMethod(frameVar, 207, null, 0);
        lambda$Fn179 = new ModuleMethod(frameVar, 208, null, 0);
        lambda$Fn180 = new ModuleMethod(frameVar, 209, null, 0);
        lambda$Fn181 = new ModuleMethod(frameVar, 210, null, 0);
        lambda$Fn182 = new ModuleMethod(frameVar, 211, null, 0);
        lambda$Fn183 = new ModuleMethod(frameVar, 212, null, 0);
        lambda$Fn184 = new ModuleMethod(frameVar, YaVersion.YOUNG_ANDROID_VERSION, null, 0);
        lambda$Fn185 = new ModuleMethod(frameVar, 214, null, 0);
        lambda$Fn186 = new ModuleMethod(frameVar, 215, null, 0);
        lambda$Fn187 = new ModuleMethod(frameVar, 216, null, 0);
        lambda$Fn188 = new ModuleMethod(frameVar, 217, null, 0);
        lambda$Fn189 = new ModuleMethod(frameVar, 218, null, 0);
        lambda$Fn190 = new ModuleMethod(frameVar, 219, null, 0);
        lambda$Fn191 = new ModuleMethod(frameVar, 220, null, 0);
        lambda$Fn192 = new ModuleMethod(frameVar, 221, null, 0);
        lambda$Fn193 = new ModuleMethod(frameVar, 222, null, 0);
        lambda$Fn194 = new ModuleMethod(frameVar, 223, null, 0);
        lambda$Fn195 = new ModuleMethod(frameVar, 224, null, 0);
        lambda$Fn196 = new ModuleMethod(frameVar, 225, null, 0);
        lambda$Fn197 = new ModuleMethod(frameVar, 226, null, 0);
        lambda$Fn198 = new ModuleMethod(frameVar, 227, null, 0);
        lambda$Fn199 = new ModuleMethod(frameVar, 228, null, 0);
        lambda$Fn200 = new ModuleMethod(frameVar, 229, null, 0);
        lambda$Fn201 = new ModuleMethod(frameVar, 230, null, 0);
        lambda$Fn202 = new ModuleMethod(frameVar, 231, null, 0);
        lambda$Fn203 = new ModuleMethod(frameVar, 232, null, 0);
        lambda$Fn204 = new ModuleMethod(frameVar, 233, null, 0);
        lambda$Fn205 = new ModuleMethod(frameVar, 234, null, 0);
        lambda$Fn206 = new ModuleMethod(frameVar, 235, null, 0);
        lambda$Fn207 = new ModuleMethod(frameVar, 236, null, 0);
        lambda$Fn208 = new ModuleMethod(frameVar, 237, null, 0);
        lambda$Fn209 = new ModuleMethod(frameVar, 238, null, 0);
        lambda$Fn210 = new ModuleMethod(frameVar, 239, null, 0);
        lambda$Fn211 = new ModuleMethod(frameVar, 240, null, 0);
        lambda$Fn212 = new ModuleMethod(frameVar, LispEscapeFormat.ESCAPE_NORMAL, null, 0);
        lambda$Fn213 = new ModuleMethod(frameVar, LispEscapeFormat.ESCAPE_ALL, null, 0);
        lambda$Fn214 = new ModuleMethod(frameVar, 243, null, 0);
        lambda$Fn215 = new ModuleMethod(frameVar, 244, null, 0);
        lambda$Fn216 = new ModuleMethod(frameVar, 245, null, 0);
        lambda$Fn217 = new ModuleMethod(frameVar, 246, null, 0);
        lambda$Fn218 = new ModuleMethod(frameVar, 247, null, 0);
        lambda$Fn219 = new ModuleMethod(frameVar, 248, null, 0);
        lambda$Fn220 = new ModuleMethod(frameVar, 249, null, 0);
        lambda$Fn221 = new ModuleMethod(frameVar, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, null, 0);
        lambda$Fn222 = new ModuleMethod(frameVar, Telnet.WILL, null, 0);
        lambda$Fn223 = new ModuleMethod(frameVar, Telnet.WONT, null, 0);
        lambda$Fn224 = new ModuleMethod(frameVar, Telnet.DO, null, 0);
        lambda$Fn225 = new ModuleMethod(frameVar, Telnet.DONT, null, 0);
        lambda$Fn226 = new ModuleMethod(frameVar, 255, null, 0);
        lambda$Fn227 = new ModuleMethod(frameVar, 256, null, 0);
        lambda$Fn228 = new ModuleMethod(frameVar, 257, null, 0);
        lambda$Fn229 = new ModuleMethod(frameVar, 258, null, 0);
        lambda$Fn230 = new ModuleMethod(frameVar, 259, null, 0);
        lambda$Fn231 = new ModuleMethod(frameVar, 260, null, 0);
        lambda$Fn232 = new ModuleMethod(frameVar, 261, null, 0);
        lambda$Fn233 = new ModuleMethod(frameVar, 262, null, 0);
        lambda$Fn234 = new ModuleMethod(frameVar, 263, null, 0);
        lambda$Fn235 = new ModuleMethod(frameVar, 264, null, 0);
        lambda$Fn236 = new ModuleMethod(frameVar, 265, null, 0);
        lambda$Fn237 = new ModuleMethod(frameVar, 266, null, 0);
        lambda$Fn238 = new ModuleMethod(frameVar, 267, null, 0);
        lambda$Fn239 = new ModuleMethod(frameVar, 268, null, 0);
        this.cvFiiDiiTradingChart$Click = new ModuleMethod(frameVar, 269, Lit1000, 0);
        lambda$Fn240 = new ModuleMethod(frameVar, 270, null, 0);
        lambda$Fn241 = new ModuleMethod(frameVar, 271, null, 0);
        lambda$Fn242 = new ModuleMethod(frameVar, 272, null, 0);
        lambda$Fn243 = new ModuleMethod(frameVar, 273, null, 0);
        lambda$Fn244 = new ModuleMethod(frameVar, 274, null, 0);
        lambda$Fn245 = new ModuleMethod(frameVar, 275, null, 0);
        this.Web1$GotText = new ModuleMethod(frameVar, 276, Lit1047, 16388);
        lambda$Fn247 = new ModuleMethod(frameVar, 277, null, 0);
        lambda$Fn248 = new ModuleMethod(frameVar, 278, null, 0);
        lambda$Fn249 = new ModuleMethod(frameVar, 279, null, 0);
        lambda$Fn250 = new ModuleMethod(frameVar, 280, null, 0);
    }

    static Object lambda2() {
        return null;
    }

    static String lambda3() {
        return "";
    }

    static String lambda4() {
        return "";
    }

    static String lambda5() {
        return "";
    }

    static String lambda6() {
        return "";
    }

    static String lambda7() {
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
        Consumer consumer = callContext.consumer;
        runtime.$instance.run();
        this.$Stdebug$Mnform$St = Boolean.FALSE;
        this.form$Mnenvironment = Environment.make(Lit0.toString());
        FString fStringStringAppend = strings.stringAppend(Lit0.toString(), "-global-vars");
        this.global$Mnvar$Mnenvironment = Environment.make(fStringStringAppend == null ? null : fStringStringAppend.toString());
        scrFIIDII = null;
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
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit5, ""), consumer);
        } else {
            addToGlobalVars(Lit5, lambda$Fn4);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit6, ""), consumer);
        } else {
            addToGlobalVars(Lit6, lambda$Fn5);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit7, ""), consumer);
        } else {
            addToGlobalVars(Lit7, lambda$Fn6);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit8, runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list")), consumer);
        } else {
            addToGlobalVars(Lit8, lambda$Fn7);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit9, runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), consumer);
        } else {
            addToGlobalVars(Lit9, lambda$Fn8);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit10, runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("FII/DII Cash"), Lit11, "list from csv row")), consumer);
        } else {
            addToGlobalVars(Lit10, lambda$Fn9);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit13, runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list")), consumer);
        } else {
            addToGlobalVars(Lit13, lambda$Fn10);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit14, runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list")), consumer);
        } else {
            addToGlobalVars(Lit14, lambda$Fn11);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit15, lambda$Fn12), consumer);
        } else {
            addToGlobalVars(Lit15, lambda$Fn14);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit43, lambda$Fn17), consumer);
        } else {
            addToGlobalVars(Lit43, lambda$Fn18);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit48, lambda$Fn20), consumer);
        } else {
            addToGlobalVars(Lit48, lambda$Fn21);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit66, lambda$Fn23), consumer);
        } else {
            addToGlobalVars(Lit66, lambda$Fn24);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit126, lambda$Fn26), consumer);
        } else {
            addToGlobalVars(Lit126, lambda$Fn27);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit85, lambda$Fn29), consumer);
        } else {
            addToGlobalVars(Lit85, lambda$Fn30);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit295, lambda$Fn32), consumer);
        } else {
            addToGlobalVars(Lit295, lambda$Fn34);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit315, lambda$Fn37), consumer);
        } else {
            addToGlobalVars(Lit315, lambda$Fn39);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit127, lambda$Fn42), consumer);
        } else {
            addToGlobalVars(Lit127, lambda$Fn43);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit341, lambda$Fn45), consumer);
        } else {
            addToGlobalVars(Lit341, lambda$Fn47);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit430, lambda$Fn50), consumer);
        } else {
            addToGlobalVars(Lit430, lambda$Fn51);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit530, lambda$Fn53), consumer);
        } else {
            addToGlobalVars(Lit530, lambda$Fn54);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit613, lambda$Fn56), consumer);
        } else {
            addToGlobalVars(Lit613, lambda$Fn59);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.setAndCoerceProperty$Ex(Lit0, Lit667, Lit668, Lit36);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit669, Boolean.TRUE, Lit81);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit670, "vt17_3", Lit62);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit671, "VirtualTrading_icon.png", Lit62);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit672, Lit673, Lit36);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit674, Lit675, Lit36);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit676, Boolean.TRUE, Lit81);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit677, Boolean.FALSE, Lit81);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit678, Boolean.TRUE, Lit81);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit679, Boolean.FALSE, Lit81);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit680, Boolean.FALSE, Lit81);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit681, Boolean.FALSE, Lit81);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit682, "Responsive", Lit62);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit683, "vt_splash.png", Lit62);
            runtime.setAndCoerceProperty$Ex(Lit0, Lit684, "scrFIIDII", Lit62);
            Values.writeValues(runtime.setAndCoerceProperty$Ex(Lit0, Lit685, Boolean.FALSE, Lit81), consumer);
        } else {
            addToFormDoAfterCreation(new Promise(lambda$Fn63));
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit688, this.scrFIIDII$BackPressed);
        } else {
            addToFormEnvironment(Lit688, this.scrFIIDII$BackPressed);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "scrFIIDII", "BackPressed");
        } else {
            addToEvents(Lit0, Lit689);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit696, this.scrFIIDII$Initialize);
        } else {
            addToFormEnvironment(Lit696, this.scrFIIDII$Initialize);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "scrFIIDII", "Initialize");
        } else {
            addToEvents(Lit0, Lit697);
        }
        this.vafiidiiChart = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit698, Lit686, lambda$Fn64), consumer);
        } else {
            addToComponents(Lit0, Lit705, Lit686, lambda$Fn65);
        }
        this.Horizontal_Arrangement21 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit686, Lit706, Lit707, lambda$Fn66), consumer);
        } else {
            addToComponents(Lit686, Lit710, Lit707, lambda$Fn67);
        }
        this.btnBack = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit707, Lit711, Lit712, lambda$Fn68), consumer);
        } else {
            addToComponents(Lit707, Lit718, Lit712, lambda$Fn69);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit719, this.btnBack$Click);
        } else {
            addToFormEnvironment(Lit719, this.btnBack$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "btnBack", "Click");
        } else {
            addToEvents(Lit712, Lit720);
        }
        this.chartTitle = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit707, Lit721, Lit343, lambda$Fn70), consumer);
        } else {
            addToComponents(Lit707, Lit724, Lit343, lambda$Fn71);
        }
        this.Button1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit707, Lit725, Lit726, lambda$Fn72), consumer);
        } else {
            addToComponents(Lit707, Lit729, Lit726, lambda$Fn73);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit739, this.Button1$Click);
        } else {
            addToFormEnvironment(Lit739, this.Button1$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button1", "Click");
        } else {
            addToEvents(Lit726, Lit720);
        }
        this.Vertical_Arrangement1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit686, Lit740, Lit741, lambda$Fn74), consumer);
        } else {
            addToComponents(Lit686, Lit743, Lit741, lambda$Fn75);
        }
        this.Label22 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit741, Lit744, Lit745, lambda$Fn76), consumer);
        } else {
            addToComponents(Lit741, Lit746, Lit745, lambda$Fn77);
        }
        this.Horizontal_Arrangement22 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit741, Lit747, Lit748, lambda$Fn78), consumer);
        } else {
            addToComponents(Lit741, Lit750, Lit748, lambda$Fn79);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit752, this.Horizontal_Arrangement22$Click);
        } else {
            addToFormEnvironment(Lit752, this.Horizontal_Arrangement22$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Horizontal_Arrangement22", "Click");
        } else {
            addToEvents(Lit748, Lit720);
        }
        this.Label26 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit748, Lit753, Lit754, lambda$Fn80), consumer);
        } else {
            addToComponents(Lit748, Lit756, Lit754, lambda$Fn81);
        }
        this.Label27 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit748, Lit757, Lit758, lambda$Fn82), consumer);
        } else {
            addToComponents(Lit748, Lit761, Lit758, lambda$Fn83);
        }
        this.Vertical_Arrangement5 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit741, Lit762, Lit763, lambda$Fn84), consumer);
        } else {
            addToComponents(Lit741, Lit764, Lit763, lambda$Fn85);
        }
        this.Spinner1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit763, Lit765, Lit32, lambda$Fn86), consumer);
        } else {
            addToComponents(Lit763, Lit768, Lit32, lambda$Fn87);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit769, this.Spinner1$AfterSelecting);
        } else {
            addToFormEnvironment(Lit769, this.Spinner1$AfterSelecting);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Spinner1", "AfterSelecting");
        } else {
            addToEvents(Lit32, Lit770);
        }
        this.Label24 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit741, Lit771, Lit772, lambda$Fn88), consumer);
        } else {
            addToComponents(Lit741, Lit774, Lit772, lambda$Fn89);
        }
        this.Vertical_Arrangement3 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit686, Lit775, Lit513, lambda$Fn90), consumer);
        } else {
            addToComponents(Lit686, Lit776, Lit513, lambda$Fn91);
        }
        this.cvfilter = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit777, Lit631, lambda$Fn92), consumer);
        } else {
            addToComponents(Lit0, Lit781, Lit631, lambda$Fn93);
        }
        this.Label23 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit631, Lit782, Lit643, lambda$Fn94), consumer);
        } else {
            addToComponents(Lit631, Lit784, Lit643, lambda$Fn95);
        }
        this.Vertical_Arrangement4 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit631, Lit785, Lit621, lambda$Fn96), consumer);
        } else {
            addToComponents(Lit631, Lit788, Lit621, lambda$Fn97);
        }
        this.Check_Box1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit621, Lit789, Lit411, lambda$Fn98), consumer);
        } else {
            addToComponents(Lit621, Lit791, Lit411, lambda$Fn99);
        }
        this.Check_Box2 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit621, Lit792, Lit417, lambda$Fn100), consumer);
        } else {
            addToComponents(Lit621, Lit793, Lit417, lambda$Fn101);
        }
        this.Check_Box3 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit621, Lit794, Lit423, lambda$Fn102), consumer);
        } else {
            addToComponents(Lit621, Lit795, Lit423, lambda$Fn103);
        }
        this.btnApplyFilter = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit631, Lit796, Lit619, lambda$Fn104), consumer);
        } else {
            addToComponents(Lit631, Lit798, Lit619, lambda$Fn105);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit807, this.btnApplyFilter$Click);
        } else {
            addToFormEnvironment(Lit807, this.btnApplyFilter$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "btnApplyFilter", "Click");
        } else {
            addToEvents(Lit619, Lit720);
        }
        this.vaFiiDiiMain = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit808, Lit687, lambda$Fn110), consumer);
        } else {
            addToComponents(Lit0, Lit809, Lit687, lambda$Fn111);
        }
        this.cvDate = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit687, Lit810, Lit615, lambda$Fn112), consumer);
        } else {
            addToComponents(Lit687, Lit815, Lit615, lambda$Fn113);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit817, this.cvDate$Click);
        } else {
            addToFormEnvironment(Lit817, this.cvDate$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "cvDate", "Click");
        } else {
            addToEvents(Lit615, Lit720);
        }
        this.Label25 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit615, Lit818, Lit70, lambda$Fn114), consumer);
        } else {
            addToComponents(Lit615, Lit819, Lit70, lambda$Fn115);
        }
        this.Date_Picker1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit615, Lit820, Lit67, lambda$Fn116), consumer);
        } else {
            addToComponents(Lit615, Lit823, Lit67, lambda$Fn117);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit829, this.Date_Picker1$AfterDateSet);
        } else {
            addToFormEnvironment(Lit829, this.Date_Picker1$AfterDateSet);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Date_Picker1", "AfterDateSet");
        } else {
            addToEvents(Lit67, Lit830);
        }
        this.Vertical_Scroll_Arrangement1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit687, Lit831, Lit79, lambda$Fn118), consumer);
        } else {
            addToComponents(Lit687, Lit834, Lit79, lambda$Fn119);
        }
        this.Facebook_Banner1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit79, Lit835, Lit691, lambda$Fn120), consumer);
        } else {
            addToComponents(Lit79, Lit836, Lit691, lambda$Fn121);
        }
        this.Label1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit79, Lit837, Lit82, lambda$Fn122), consumer);
        } else {
            addToComponents(Lit79, Lit841, Lit82, lambda$Fn123);
        }
        this.Card_View1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit79, Lit842, Lit632, lambda$Fn124), consumer);
        } else {
            addToComponents(Lit79, Lit846, Lit632, lambda$Fn125);
        }
        this.Horizontal_Arrangement1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit632, Lit847, Lit848, lambda$Fn126), consumer);
        } else {
            addToComponents(Lit632, Lit849, Lit848, lambda$Fn127);
        }
        this.Label2 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit848, Lit850, Lit650, lambda$Fn128), consumer);
        } else {
            addToComponents(Lit848, Lit851, Lit650, lambda$Fn129);
        }
        this.Horizontal_Arrangement2 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit848, Lit852, Lit853, lambda$Fn130), consumer);
        } else {
            addToComponents(Lit848, Lit854, Lit853, lambda$Fn131);
        }
        this.Label3 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit853, Lit855, Lit651, lambda$Fn132), consumer);
        } else {
            addToComponents(Lit853, Lit857, Lit651, lambda$Fn133);
        }
        this.callsdiff = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit853, Lit858, Lit93, lambda$Fn134), consumer);
        } else {
            addToComponents(Lit853, Lit859, Lit93, lambda$Fn135);
        }
        this.callsdirection = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit853, Lit860, Lit104, lambda$Fn136), consumer);
        } else {
            addToComponents(Lit853, Lit863, Lit104, lambda$Fn137);
        }
        this.Horizontal_Arrangement3 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit632, Lit864, Lit865, lambda$Fn138), consumer);
        } else {
            addToComponents(Lit632, Lit866, Lit865, lambda$Fn139);
        }
        this.callslong = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit865, Lit867, Lit84, lambda$Fn140), consumer);
        } else {
            addToComponents(Lit865, Lit870, Lit84, lambda$Fn141);
        }
        this.callsshort = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit865, Lit871, Lit89, lambda$Fn142), consumer);
        } else {
            addToComponents(Lit865, Lit872, Lit89, lambda$Fn143);
        }
        this.Card_View2 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit79, Lit873, Lit633, lambda$Fn144), consumer);
        } else {
            addToComponents(Lit79, Lit874, Lit633, lambda$Fn145);
        }
        this.Horizontal_Arrangement4 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit633, Lit875, Lit876, lambda$Fn146), consumer);
        } else {
            addToComponents(Lit633, Lit877, Lit876, lambda$Fn147);
        }
        this.Label4 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit876, Lit878, Lit652, lambda$Fn148), consumer);
        } else {
            addToComponents(Lit876, Lit879, Lit652, lambda$Fn149);
        }
        this.Horizontal_Arrangement5 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit876, Lit880, Lit881, lambda$Fn150), consumer);
        } else {
            addToComponents(Lit876, Lit882, Lit881, lambda$Fn151);
        }
        this.Label5 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit881, Lit883, Lit653, lambda$Fn152), consumer);
        } else {
            addToComponents(Lit881, Lit884, Lit653, lambda$Fn153);
        }
        this.putsdiff = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit881, Lit885, Lit113, lambda$Fn154), consumer);
        } else {
            addToComponents(Lit881, Lit886, Lit113, lambda$Fn155);
        }
        this.putsdirection = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit881, Lit887, Lit124, lambda$Fn156), consumer);
        } else {
            addToComponents(Lit881, Lit890, Lit124, lambda$Fn157);
        }
        this.Horizontal_Arrangement6 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit633, Lit891, Lit892, lambda$Fn158), consumer);
        } else {
            addToComponents(Lit633, Lit893, Lit892, lambda$Fn159);
        }
        this.putslong = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit892, Lit894, Lit105, lambda$Fn160), consumer);
        } else {
            addToComponents(Lit892, Lit895, Lit105, lambda$Fn161);
        }
        this.putsshort = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit892, Lit896, Lit109, lambda$Fn162), consumer);
        } else {
            addToComponents(Lit892, Lit897, Lit109, lambda$Fn163);
        }
        this.cvOITimeChart = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit79, Lit898, Lit638, lambda$Fn164), consumer);
        } else {
            addToComponents(Lit79, Lit899, Lit638, lambda$Fn165);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit900, this.cvOITimeChart$Click);
        } else {
            addToFormEnvironment(Lit900, this.cvOITimeChart$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "cvOITimeChart", "Click");
        } else {
            addToEvents(Lit638, Lit720);
        }
        this.Horizontal_Arrangement7 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit638, Lit901, Lit902, lambda$Fn166), consumer);
        } else {
            addToComponents(Lit638, Lit903, Lit902, lambda$Fn167);
        }
        this.lblOITimeChart = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit902, Lit904, Lit344, lambda$Fn168), consumer);
        } else {
            addToComponents(Lit902, Lit906, Lit344, lambda$Fn169);
        }
        this.Label7 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit902, Lit907, Lit908, lambda$Fn170), consumer);
        } else {
            addToComponents(Lit902, Lit910, Lit908, lambda$Fn171);
        }
        this.Label8 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit79, Lit911, Lit912, lambda$Fn172), consumer);
        } else {
            addToComponents(Lit79, Lit915, Lit912, lambda$Fn173);
        }
        this.Card_View3 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit79, Lit916, Lit634, lambda$Fn174), consumer);
        } else {
            addToComponents(Lit79, Lit917, Lit634, lambda$Fn175);
        }
        this.Horizontal_Arrangement8 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit634, Lit918, Lit919, lambda$Fn176), consumer);
        } else {
            addToComponents(Lit634, Lit920, Lit919, lambda$Fn177);
        }
        this.Label9 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit919, Lit921, Lit648, lambda$Fn178), consumer);
        } else {
            addToComponents(Lit919, Lit922, Lit648, lambda$Fn179);
        }
        this.Horizontal_Arrangement9 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit919, Lit923, Lit924, lambda$Fn180), consumer);
        } else {
            addToComponents(Lit919, Lit925, Lit924, lambda$Fn181);
        }
        this.Label10 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit924, Lit926, Lit649, lambda$Fn182), consumer);
        } else {
            addToComponents(Lit924, Lit927, Lit649, lambda$Fn183);
        }
        this.callsoidiff = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit924, Lit928, Lit139, lambda$Fn184), consumer);
        } else {
            addToComponents(Lit924, Lit929, Lit139, lambda$Fn185);
        }
        this.callsoidirection = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit924, Lit930, Lit151, lambda$Fn186), consumer);
        } else {
            addToComponents(Lit924, Lit933, Lit151, lambda$Fn187);
        }
        this.Horizontal_Arrangement10 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit634, Lit934, Lit935, lambda$Fn188), consumer);
        } else {
            addToComponents(Lit634, Lit936, Lit935, lambda$Fn189);
        }
        this.callslongoichg = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit935, Lit937, Lit125, lambda$Fn190), consumer);
        } else {
            addToComponents(Lit935, Lit938, Lit125, lambda$Fn191);
        }
        this.callsshortoichg = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit935, Lit939, Lit133, lambda$Fn192), consumer);
        } else {
            addToComponents(Lit935, Lit940, Lit133, lambda$Fn193);
        }
        this.Card_View4 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit79, Lit941, Lit635, lambda$Fn194), consumer);
        } else {
            addToComponents(Lit79, Lit942, Lit635, lambda$Fn195);
        }
        this.Horizontal_Arrangement11 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit635, Lit943, Lit944, lambda$Fn196), consumer);
        } else {
            addToComponents(Lit635, Lit945, Lit944, lambda$Fn197);
        }
        this.Label11 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit944, Lit946, Lit645, lambda$Fn198), consumer);
        } else {
            addToComponents(Lit944, Lit947, Lit645, lambda$Fn199);
        }
        this.Horizontal_Arrangement12 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit944, Lit948, Lit949, lambda$Fn200), consumer);
        } else {
            addToComponents(Lit944, Lit950, Lit949, lambda$Fn201);
        }
        this.Label12 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit949, Lit951, Lit646, lambda$Fn202), consumer);
        } else {
            addToComponents(Lit949, Lit952, Lit646, lambda$Fn203);
        }
        this.putsoidiff = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit949, Lit953, Lit164, lambda$Fn204), consumer);
        } else {
            addToComponents(Lit949, Lit954, Lit164, lambda$Fn205);
        }
        this.putsoidirection = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit949, Lit955, Lit176, lambda$Fn206), consumer);
        } else {
            addToComponents(Lit949, Lit958, Lit176, lambda$Fn207);
        }
        this.Horizontal_Arrangement13 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit635, Lit959, Lit960, lambda$Fn208), consumer);
        } else {
            addToComponents(Lit635, Lit961, Lit960, lambda$Fn209);
        }
        this.putslongoichg = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit960, Lit962, Lit152, lambda$Fn210), consumer);
        } else {
            addToComponents(Lit960, Lit963, Lit152, lambda$Fn211);
        }
        this.putsshortoichg = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit960, Lit964, Lit158, lambda$Fn212), consumer);
        } else {
            addToComponents(Lit960, Lit965, Lit158, lambda$Fn213);
        }
        this.Label13 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit79, Lit966, Lit967, lambda$Fn214), consumer);
        } else {
            addToComponents(Lit79, Lit970, Lit967, lambda$Fn215);
        }
        this.Card_View5 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit79, Lit971, Lit636, lambda$Fn216), consumer);
        } else {
            addToComponents(Lit79, Lit972, Lit636, lambda$Fn217);
        }
        this.Horizontal_Arrangement14 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit636, Lit973, Lit974, lambda$Fn218), consumer);
        } else {
            addToComponents(Lit636, Lit975, Lit974, lambda$Fn219);
        }
        this.Label14 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit974, Lit976, Lit647, lambda$Fn220), consumer);
        } else {
            addToComponents(Lit974, Lit977, Lit647, lambda$Fn221);
        }
        this.Horizontal_Arrangement16 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit636, Lit978, Lit979, lambda$Fn222), consumer);
        } else {
            addToComponents(Lit636, Lit980, Lit979, lambda$Fn223);
        }
        this.stocksfii = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit979, Lit981, Lit177, lambda$Fn224), consumer);
        } else {
            addToComponents(Lit979, Lit982, Lit177, lambda$Fn225);
        }
        this.stocksdii = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit979, Lit983, Lit182, lambda$Fn226), consumer);
        } else {
            addToComponents(Lit979, Lit984, Lit182, lambda$Fn227);
        }
        this.Card_View6 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit79, Lit985, Lit637, lambda$Fn228), consumer);
        } else {
            addToComponents(Lit79, Lit986, Lit637, lambda$Fn229);
        }
        this.Horizontal_Arrangement17 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit637, Lit987, Lit988, lambda$Fn230), consumer);
        } else {
            addToComponents(Lit637, Lit989, Lit988, lambda$Fn231);
        }
        this.Label16 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit988, Lit990, Lit644, lambda$Fn232), consumer);
        } else {
            addToComponents(Lit988, Lit991, Lit644, lambda$Fn233);
        }
        this.Horizontal_Arrangement19 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit637, Lit992, Lit993, lambda$Fn234), consumer);
        } else {
            addToComponents(Lit637, Lit994, Lit993, lambda$Fn235);
        }
        this.indexfuturesfii = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit993, Lit995, Lit186, lambda$Fn236), consumer);
        } else {
            addToComponents(Lit993, Lit996, Lit186, lambda$Fn237);
        }
        this.cvFiiDiiTradingChart = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit79, Lit997, Lit639, lambda$Fn238), consumer);
        } else {
            addToComponents(Lit79, Lit998, Lit639, lambda$Fn239);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit1000, this.cvFiiDiiTradingChart$Click);
        } else {
            addToFormEnvironment(Lit1000, this.cvFiiDiiTradingChart$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "cvFiiDiiTradingChart", "Click");
        } else {
            addToEvents(Lit639, Lit720);
        }
        this.Horizontal_Arrangement20 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit639, Lit1001, Lit1002, lambda$Fn240), consumer);
        } else {
            addToComponents(Lit639, Lit1003, Lit1002, lambda$Fn241);
        }
        this.lblFIIDIICash = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit1002, Lit1004, Lit999, lambda$Fn242), consumer);
        } else {
            addToComponents(Lit1002, Lit1006, Lit999, lambda$Fn243);
        }
        this.Label19 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit1002, Lit1007, Lit1008, lambda$Fn244), consumer);
        } else {
            addToComponents(Lit1002, Lit1010, Lit1008, lambda$Fn245);
        }
        this.Web1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit1011, Lit74, Boolean.FALSE), consumer);
        } else {
            addToComponents(Lit0, Lit1012, Lit74, Boolean.FALSE);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit1047, this.Web1$GotText);
        } else {
            addToFormEnvironment(Lit1047, this.Web1$GotText);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Web1", "GotText");
        } else {
            addToEvents(Lit74, Lit1048);
        }
        this.Clock1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit1049, Lit19, lambda$Fn247), consumer);
        } else {
            addToComponents(Lit0, Lit1051, Lit19, lambda$Fn248);
        }
        this.CustomWebView1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit1052, Lit511, Boolean.FALSE), consumer);
        } else {
            addToComponents(Lit0, Lit1053, Lit511, Boolean.FALSE);
        }
        this.AlphaDialog1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit1054, Lit734, Boolean.FALSE), consumer);
        } else {
            addToComponents(Lit0, Lit1055, Lit734, Boolean.FALSE);
        }
        this.Notifier1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit1056, Lit804, Boolean.FALSE), consumer);
        } else {
            addToComponents(Lit0, Lit1057, Lit804, Boolean.FALSE);
        }
        this.TinyDBLogin = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit0, Lit1058, Lit519, lambda$Fn249), consumer);
        } else {
            addToComponents(Lit0, Lit1060, Lit519, lambda$Fn250);
        }
        runtime.initRuntime();
    }

    static Object lambda8() {
        return runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
    }

    static Object lambda9() {
        return runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary");
    }

    static Object lambda10() {
        return runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("FII/DII Cash"), Lit12, "list from csv row");
    }

    static Object lambda11() {
        return runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
    }

    /* compiled from: scrFIIDII.yail */
    public class frame0 extends ModuleBody {
        Object $addmonth;
        final ModuleMethod lambda$Fn13 = new ModuleMethod(this, 1, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            return moduleMethod.selector == 1 ? lambda14(obj) : super.apply1(moduleMethod, obj);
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

        Object lambda14(Object obj) throws Throwable {
            ModuleMethod moduleMethod = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
            Object objSignalRuntimeError = this.$addmonth;
            if (objSignalRuntimeError instanceof Package) {
                objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit16), " is not bound in the current context"), "Unbound Variable");
            }
            SimpleSymbol simpleSymbol = scrFIIDII.Lit19;
            SimpleSymbol simpleSymbol2 = scrFIIDII.Lit20;
            SimpleSymbol simpleSymbol3 = scrFIIDII.Lit19;
            SimpleSymbol simpleSymbol4 = scrFIIDII.Lit21;
            Object objCallComponentMethod = runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit22, LList.Empty, LList.Empty);
            MultiplyOp multiplyOp = MultiplyOp.$St;
            IntNum intNum = scrFIIDII.Lit23;
            Object objSignalRuntimeError2 = obj;
            if (objSignalRuntimeError2 instanceof Package) {
                objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit24), " is not bound in the current context"), "Unbound Variable");
            }
            return runtime.callYailPrimitive(moduleMethod, LList.list2(objSignalRuntimeError, runtime.callComponentMethod(simpleSymbol, simpleSymbol2, LList.list2(runtime.callComponentMethod(simpleSymbol3, simpleSymbol4, LList.list2(objCallComponentMethod, runtime.callYailPrimitive(multiplyOp, LList.list2(intNum, objSignalRuntimeError2), scrFIIDII.Lit25, "*")), scrFIIDII.Lit26), "MMM yyyy"), scrFIIDII.Lit27)), scrFIIDII.Lit28, "add items to list");
        }
    }

    /* compiled from: scrFIIDII.yail */
    public class frame1 extends ModuleBody {
        Object $addmonth;
        final ModuleMethod lambda$Fn16 = new ModuleMethod(this, 2, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            return moduleMethod.selector == 2 ? lambda17(obj) : super.apply1(moduleMethod, obj);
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

        Object lambda17(Object obj) throws Throwable {
            ModuleMethod moduleMethod = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
            Object objSignalRuntimeError = this.$addmonth;
            if (objSignalRuntimeError instanceof Package) {
                objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit16), " is not bound in the current context"), "Unbound Variable");
            }
            SimpleSymbol simpleSymbol = scrFIIDII.Lit19;
            SimpleSymbol simpleSymbol2 = scrFIIDII.Lit20;
            SimpleSymbol simpleSymbol3 = scrFIIDII.Lit19;
            SimpleSymbol simpleSymbol4 = scrFIIDII.Lit21;
            Object objCallComponentMethod = runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit22, LList.Empty, LList.Empty);
            MultiplyOp multiplyOp = MultiplyOp.$St;
            IntNum intNum = scrFIIDII.Lit23;
            Object objSignalRuntimeError2 = obj;
            if (objSignalRuntimeError2 instanceof Package) {
                objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit24), " is not bound in the current context"), "Unbound Variable");
            }
            return runtime.callYailPrimitive(moduleMethod, LList.list2(objSignalRuntimeError, runtime.callComponentMethod(simpleSymbol, simpleSymbol2, LList.list2(runtime.callComponentMethod(simpleSymbol3, simpleSymbol4, LList.list2(objCallComponentMethod, runtime.callYailPrimitive(multiplyOp, LList.list2(intNum, objSignalRuntimeError2), scrFIIDII.Lit39, "*")), scrFIIDII.Lit40), "MMM yyyy"), scrFIIDII.Lit41)), scrFIIDII.Lit42, "add items to list");
        }
    }

    static Object lambda12() {
        return runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
    }

    static Object lambda13() throws Throwable {
        frame0 frame0Var = new frame0();
        frame0Var.$addmonth = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        runtime.callYailPrimitive(runtime.yail$Mnlist$Mnappend$Ex, LList.list2(frame0Var.$addmonth instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit16), " is not bound in the current context"), "Unbound Variable") : frame0Var.$addmonth, runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("Select,Last 7 Days,This Month,Last Month"), Lit17, "list from csv row")), Lit18, "append to list");
        runtime.yailForRange(frame0Var.lambda$Fn13, Lit29, Lit30, Lit31);
        runtime.setAndCoerceProperty$Ex(Lit32, Lit33, frame0Var.$addmonth instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit16), " is not bound in the current context"), "Unbound Variable") : frame0Var.$addmonth, Lit34);
        return runtime.setAndCoerceProperty$Ex(Lit32, Lit35, Lit29, Lit36);
    }

    static Procedure lambda15() {
        return lambda$Fn15;
    }

    static Object lambda16() throws Throwable {
        frame1 frame1Var = new frame1();
        frame1Var.$addmonth = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        runtime.callYailPrimitive(runtime.yail$Mnlist$Mnappend$Ex, LList.list2(frame1Var.$addmonth instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit16), " is not bound in the current context"), "Unbound Variable") : frame1Var.$addmonth, runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("Select,Last 7 Days,This Month,Last Month"), Lit37, "list from csv row")), Lit38, "append to list");
        runtime.yailForRange(frame1Var.lambda$Fn16, Lit29, Lit30, Lit31);
        runtime.setAndCoerceProperty$Ex(Lit32, Lit33, frame1Var.$addmonth instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit16), " is not bound in the current context"), "Unbound Variable") : frame1Var.$addmonth, Lit34);
        return runtime.setAndCoerceProperty$Ex(Lit32, Lit35, Lit29, Lit36);
    }

    static String lambda18(Object obj) {
        NumberCompare numberCompare = Scheme.numGrt;
        if (obj instanceof Package) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit44), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callYailPrimitive(numberCompare, LList.list2(obj, Lit45), Lit46, ">") != Boolean.FALSE ? "#039855" : "#C22E00";
    }

    static Procedure lambda19() {
        return lambda$Fn19;
    }

    static String lambda20(Object obj) {
        NumberCompare numberCompare = Scheme.numGrt;
        if (obj instanceof Package) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit44), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callYailPrimitive(numberCompare, LList.list2(obj, Lit45), Lit47, ">") != Boolean.FALSE ? "#039855" : "#C22E00";
    }

    static Object lambda21(Object obj, Object obj2) {
        Object objSignalRuntimeError = obj2;
        boolean z = objSignalRuntimeError instanceof Package;
        boolean z2 = obj instanceof Package;
        runtime.setAndCoercePropertyAndCheck$Ex(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit49), " is not bound in the current context"), "Unbound Variable") : objSignalRuntimeError, Lit50, Lit51, runtime.callYailPrimitive(Scheme.numGrt, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit52), " is not bound in the current context"), "Unbound Variable") : obj, Lit45), Lit53, ">") != Boolean.FALSE ? Lit54 : Lit55, Lit36);
        runtime.setAndCoercePropertyAndCheck$Ex(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit49), " is not bound in the current context"), "Unbound Variable") : objSignalRuntimeError, Lit50, Lit56, runtime.callYailPrimitive(Scheme.numGrt, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit52), " is not bound in the current context"), "Unbound Variable") : obj, Lit45), Lit57, ">") != Boolean.FALSE ? Lit58 : Lit59, Lit36);
        if (z) {
            objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit49), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.setAndCoercePropertyAndCheck$Ex(objSignalRuntimeError, Lit50, Lit60, runtime.callYailPrimitive(Scheme.numGrt, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit52), " is not bound in the current context"), "Unbound Variable") : obj, Lit45), Lit61, ">") != Boolean.FALSE ? " Bullish " : " Bearish ", Lit62);
    }

    static Procedure lambda22() {
        return lambda$Fn22;
    }

    static Object lambda23(Object obj, Object obj2) {
        Object objSignalRuntimeError = obj2;
        boolean z = objSignalRuntimeError instanceof Package;
        boolean z2 = obj instanceof Package;
        runtime.setAndCoercePropertyAndCheck$Ex(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit49), " is not bound in the current context"), "Unbound Variable") : objSignalRuntimeError, Lit50, Lit51, runtime.callYailPrimitive(Scheme.numGrt, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit52), " is not bound in the current context"), "Unbound Variable") : obj, Lit45), Lit63, ">") != Boolean.FALSE ? Lit54 : Lit55, Lit36);
        runtime.setAndCoercePropertyAndCheck$Ex(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit49), " is not bound in the current context"), "Unbound Variable") : objSignalRuntimeError, Lit50, Lit56, runtime.callYailPrimitive(Scheme.numGrt, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit52), " is not bound in the current context"), "Unbound Variable") : obj, Lit45), Lit64, ">") != Boolean.FALSE ? Lit58 : Lit59, Lit36);
        if (z) {
            objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit49), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.setAndCoercePropertyAndCheck$Ex(objSignalRuntimeError, Lit50, Lit60, runtime.callYailPrimitive(Scheme.numGrt, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit52), " is not bound in the current context"), "Unbound Variable") : obj, Lit45), Lit65, ">") != Boolean.FALSE ? " Bullish " : " Bearish ", Lit62);
    }

    /* compiled from: scrFIIDII.yail */
    public class frame extends ModuleBody {
        scrFIIDII $main;

        @Override // gnu.expr.ModuleBody
        public int match3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, CallContext callContext) {
            int i = moduleMethod.selector;
            if (i == 52) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            }
            if (i == 53) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            }
            if (i == 61) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.proc = moduleMethod;
                callContext.pc = 3;
                return 0;
            }
            if (i != 62) {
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
            if (i == 20) {
                this.$main.addToComponents(obj, obj2, obj3, obj4);
                return Values.empty;
            }
            if (i == 276) {
                return this.$main.Web1$GotText(obj, obj2, obj3, obj4);
            }
            if (i == 25) {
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
            if (i != 26) {
                if (i != 58) {
                    return i != 59 ? super.apply4(moduleMethod, obj, obj2, obj3, obj4) : scrFIIDII.lambda36(obj, obj2, obj3, obj4);
                }
                return scrFIIDII.lambda33(obj, obj2, obj3, obj4);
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
        public Object apply3(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3) {
            int i = moduleMethod.selector;
            return i != 52 ? i != 53 ? i != 61 ? i != 62 ? super.apply3(moduleMethod, obj, obj2, obj3) : scrFIIDII.lambda41(obj, obj2, obj3) : scrFIIDII.lambda38(obj, obj2, obj3) : scrFIIDII.lambda29(obj, obj2, obj3) : scrFIIDII.lambda27(obj, obj2, obj3);
        }

        @Override // gnu.expr.ModuleBody
        public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) {
            int i = moduleMethod.selector;
            if (i == 14) {
                try {
                    this.$main.addToFormEnvironment((Symbol) obj, obj2);
                    return Values.empty;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "add-to-form-environment", 1, obj);
                }
            }
            if (i == 15) {
                try {
                    return this.$main.lookupInFormEnvironment((Symbol) obj, obj2);
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "lookup-in-form-environment", 1, obj);
                }
            }
            if (i == 18) {
                try {
                    this.$main.addToGlobalVarEnvironment((Symbol) obj, obj2);
                    return Values.empty;
                } catch (ClassCastException e3) {
                    throw new WrongType(e3, "add-to-global-var-environment", 1, obj);
                }
            }
            if (i == 19) {
                this.$main.addToEvents(obj, obj2);
                return Values.empty;
            }
            if (i == 21) {
                this.$main.addToGlobalVars(obj, obj2);
                return Values.empty;
            }
            if (i == 27) {
                return this.$main.lookupHandler(obj, obj2);
            }
            if (i == 46) {
                return scrFIIDII.lambda21(obj, obj2);
            }
            if (i == 47) {
                return scrFIIDII.lambda23(obj, obj2);
            }
            if (i != 70) {
                return i != 71 ? super.apply2(moduleMethod, obj, obj2) : scrFIIDII.lambda53(obj, obj2);
            }
            return scrFIIDII.lambda51(obj, obj2);
        }

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) throws Throwable {
            int i = moduleMethod.selector;
            if (i == 15) {
                try {
                    return this.$main.lookupInFormEnvironment((Symbol) obj);
                } catch (ClassCastException e) {
                    throw new WrongType(e, "lookup-in-form-environment", 1, obj);
                }
            }
            if (i == 17) {
                try {
                    return this.$main.isBoundInFormEnvironment((Symbol) obj) ? Boolean.TRUE : Boolean.FALSE;
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "is-bound-in-form-environment", 1, obj);
                }
            }
            if (i == 113) {
                return this.$main.Spinner1$AfterSelecting(obj);
            }
            if (i == 43) {
                return scrFIIDII.lambda18(obj);
            }
            if (i == 44) {
                return scrFIIDII.lambda20(obj);
            }
            if (i == 55) {
                return scrFIIDII.lambda30(obj);
            }
            if (i == 56) {
                return scrFIIDII.lambda32(obj);
            }
            if (i == 64) {
                return scrFIIDII.lambda43(obj);
            }
            if (i == 65) {
                return scrFIIDII.lambda45(obj);
            }
            if (i == 73) {
                return scrFIIDII.lambda54(obj);
            }
            if (i == 74) {
                return scrFIIDII.lambda56(obj);
            }
            if (i == 76) {
                return scrFIIDII.lambda58proc(obj);
            }
            if (i == 77) {
                return scrFIIDII.lambda59proc(obj);
            }
            if (i == 79) {
                return scrFIIDII.lambda62proc(obj);
            }
            if (i == 80) {
                return scrFIIDII.lambda63proc(obj);
            }
            switch (i) {
                case 11:
                    return this.$main.getSimpleName(obj);
                case 12:
                    try {
                        this.$main.onCreate((Bundle) obj);
                        return Values.empty;
                    } catch (ClassCastException e3) {
                        throw new WrongType(e3, "onCreate", 1, obj);
                    }
                case 13:
                    this.$main.androidLogForm(obj);
                    return Values.empty;
                default:
                    switch (i) {
                        case 22:
                            this.$main.addToFormDoAfterCreation(obj);
                            return Values.empty;
                        case 23:
                            this.$main.sendError(obj);
                            return Values.empty;
                        case 24:
                            this.$main.processException(obj);
                            return Values.empty;
                        default:
                            return super.apply1(moduleMethod, obj);
                    }
            }
        }

        @Override // gnu.expr.ModuleBody
        public Object apply0(ModuleMethod moduleMethod) throws Throwable {
            switch (moduleMethod.selector) {
                case 28:
                    return scrFIIDII.lambda2();
                case 29:
                    this.$main.$define();
                    return Values.empty;
                case 30:
                    return scrFIIDII.lambda3();
                case 31:
                    return scrFIIDII.lambda4();
                case 32:
                    return scrFIIDII.lambda5();
                case 33:
                    return scrFIIDII.lambda6();
                case 34:
                    return scrFIIDII.lambda7();
                case 35:
                    return scrFIIDII.lambda8();
                case 36:
                    return scrFIIDII.lambda9();
                case 37:
                    return scrFIIDII.lambda10();
                case 38:
                    return scrFIIDII.lambda11();
                case 39:
                    return scrFIIDII.lambda12();
                case 40:
                    return scrFIIDII.lambda13();
                case 41:
                    return scrFIIDII.lambda16();
                case 42:
                    return scrFIIDII.lambda15();
                case 43:
                case 44:
                case 46:
                case 47:
                case 52:
                case 53:
                case 55:
                case 56:
                case 58:
                case 59:
                case 61:
                case 62:
                case 64:
                case 65:
                case 70:
                case 71:
                case 73:
                case 74:
                case 76:
                case 77:
                case 79:
                case 80:
                case 113:
                case 276:
                default:
                    return super.apply0(moduleMethod);
                case 45:
                    return scrFIIDII.lambda19();
                case 48:
                    return scrFIIDII.lambda22();
                case 49:
                    return scrFIIDII.lambda24();
                case 50:
                    return scrFIIDII.lambda26();
                case 51:
                    return scrFIIDII.lambda25();
                case 54:
                    return scrFIIDII.lambda28();
                case 57:
                    return scrFIIDII.lambda31();
                case 60:
                    return scrFIIDII.lambda35();
                case 63:
                    return scrFIIDII.lambda40();
                case 66:
                    return scrFIIDII.lambda44();
                case 67:
                    return scrFIIDII.lambda46();
                case 68:
                    return scrFIIDII.lambda49();
                case 69:
                    return scrFIIDII.lambda48();
                case 72:
                    return scrFIIDII.lambda52();
                case 75:
                    return scrFIIDII.lambda55();
                case 78:
                    return scrFIIDII.lambda57();
                case 81:
                    return scrFIIDII.lambda61();
                case 82:
                    return scrFIIDII.lambda60();
                case 83:
                    return scrFIIDII.lambda64();
                case 84:
                    return this.$main.scrFIIDII$BackPressed();
                case 85:
                    return this.$main.scrFIIDII$Initialize();
                case 86:
                    return scrFIIDII.lambda65();
                case 87:
                    return scrFIIDII.lambda66();
                case 88:
                    return scrFIIDII.lambda67();
                case 89:
                    return scrFIIDII.lambda68();
                case 90:
                    return scrFIIDII.lambda69();
                case 91:
                    return scrFIIDII.lambda70();
                case 92:
                    return this.$main.btnBack$Click();
                case 93:
                    return scrFIIDII.lambda71();
                case 94:
                    return scrFIIDII.lambda72();
                case 95:
                    return scrFIIDII.lambda73();
                case 96:
                    return scrFIIDII.lambda74();
                case 97:
                    return this.$main.Button1$Click();
                case 98:
                    return scrFIIDII.lambda75();
                case 99:
                    return scrFIIDII.lambda76();
                case 100:
                    return scrFIIDII.lambda77();
                case 101:
                    return scrFIIDII.lambda78();
                case 102:
                    return scrFIIDII.lambda79();
                case 103:
                    return scrFIIDII.lambda80();
                case 104:
                    return this.$main.Horizontal_Arrangement22$Click();
                case 105:
                    return scrFIIDII.lambda81();
                case 106:
                    return scrFIIDII.lambda82();
                case 107:
                    return scrFIIDII.lambda83();
                case 108:
                    return scrFIIDII.lambda84();
                case 109:
                    return scrFIIDII.lambda85();
                case 110:
                    return scrFIIDII.lambda86();
                case 111:
                    return scrFIIDII.lambda87();
                case 112:
                    return scrFIIDII.lambda88();
                case 114:
                    return scrFIIDII.lambda89();
                case 115:
                    return scrFIIDII.lambda90();
                case 116:
                    return scrFIIDII.lambda91();
                case 117:
                    return scrFIIDII.lambda92();
                case 118:
                    return scrFIIDII.lambda93();
                case 119:
                    return scrFIIDII.lambda94();
                case 120:
                    return scrFIIDII.lambda95();
                case 121:
                    return scrFIIDII.lambda96();
                case 122:
                    return scrFIIDII.lambda97();
                case 123:
                    return scrFIIDII.lambda98();
                case 124:
                    return scrFIIDII.lambda99();
                case 125:
                    return scrFIIDII.lambda100();
                case 126:
                    return scrFIIDII.lambda101();
                case WorkQueueKt.MASK /* 127 */:
                    return scrFIIDII.lambda102();
                case 128:
                    return scrFIIDII.lambda103();
                case 129:
                    return scrFIIDII.lambda104();
                case 130:
                    return scrFIIDII.lambda105();
                case 131:
                    return scrFIIDII.lambda106();
                case 132:
                    return frame8.lambda107();
                case 133:
                    return frame8.lambda108();
                case 134:
                    return frame8.lambda109();
                case 135:
                    return this.$main.btnApplyFilter$Click();
                case 136:
                    return scrFIIDII.lambda111();
                case 137:
                    return scrFIIDII.lambda112();
                case 138:
                    return scrFIIDII.lambda113();
                case 139:
                    return scrFIIDII.lambda114();
                case 140:
                    return this.$main.cvDate$Click();
                case 141:
                    return scrFIIDII.lambda115();
                case 142:
                    return scrFIIDII.lambda116();
                case 143:
                    return scrFIIDII.lambda117();
                case 144:
                    return scrFIIDII.lambda118();
                case 145:
                    return this.$main.Date_Picker1$AfterDateSet();
                case 146:
                    return scrFIIDII.lambda119();
                case 147:
                    return scrFIIDII.lambda120();
                case 148:
                    return scrFIIDII.lambda121();
                case 149:
                    return scrFIIDII.lambda122();
                case 150:
                    return scrFIIDII.lambda123();
                case 151:
                    return scrFIIDII.lambda124();
                case 152:
                    return scrFIIDII.lambda125();
                case 153:
                    return scrFIIDII.lambda126();
                case 154:
                    return scrFIIDII.lambda127();
                case 155:
                    return scrFIIDII.lambda128();
                case 156:
                    return scrFIIDII.lambda129();
                case 157:
                    return scrFIIDII.lambda130();
                case 158:
                    return scrFIIDII.lambda131();
                case 159:
                    return scrFIIDII.lambda132();
                case ComponentConstants.TEXTBOX_PREFERRED_WIDTH /* 160 */:
                    return scrFIIDII.lambda133();
                case 161:
                    return scrFIIDII.lambda134();
                case 162:
                    return scrFIIDII.lambda135();
                case 163:
                    return scrFIIDII.lambda136();
                case 164:
                    return scrFIIDII.lambda137();
                case 165:
                    return scrFIIDII.lambda138();
                case 166:
                    return scrFIIDII.lambda139();
                case 167:
                    return scrFIIDII.lambda140();
                case 168:
                    return scrFIIDII.lambda141();
                case 169:
                    return scrFIIDII.lambda142();
                case 170:
                    return scrFIIDII.lambda143();
                case 171:
                    return scrFIIDII.lambda144();
                case 172:
                    return scrFIIDII.lambda145();
                case 173:
                    return scrFIIDII.lambda146();
                case 174:
                    return scrFIIDII.lambda147();
                case 175:
                    return scrFIIDII.lambda148();
                case 176:
                    return scrFIIDII.lambda149();
                case 177:
                    return scrFIIDII.lambda150();
                case 178:
                    return scrFIIDII.lambda151();
                case 179:
                    return scrFIIDII.lambda152();
                case 180:
                    return scrFIIDII.lambda153();
                case 181:
                    return scrFIIDII.lambda154();
                case 182:
                    return scrFIIDII.lambda155();
                case 183:
                    return scrFIIDII.lambda156();
                case 184:
                    return scrFIIDII.lambda157();
                case 185:
                    return scrFIIDII.lambda158();
                case 186:
                    return scrFIIDII.lambda159();
                case 187:
                    return scrFIIDII.lambda160();
                case 188:
                    return scrFIIDII.lambda161();
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_DIALOG_FLAG /* 189 */:
                    return scrFIIDII.lambda162();
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SEEK /* 190 */:
                    return scrFIIDII.lambda163();
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PLAY /* 191 */:
                    return scrFIIDII.lambda164();
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE /* 192 */:
                    return scrFIIDII.lambda165();
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_STOP /* 193 */:
                    return scrFIIDII.lambda166();
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SOURCE /* 194 */:
                    return this.$main.cvOITimeChart$Click();
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN /* 195 */:
                    return scrFIIDII.lambda167();
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_DURATION /* 196 */:
                    return scrFIIDII.lambda168();
                case 197:
                    return scrFIIDII.lambda169();
                case 198:
                    return scrFIIDII.lambda170();
                case 199:
                    return scrFIIDII.lambda171();
                case 200:
                    return scrFIIDII.lambda172();
                case ErrorMessages.ERROR_CAMERA_NO_IMAGE_RETURNED /* 201 */:
                    return scrFIIDII.lambda173();
                case ErrorMessages.ERROR_NO_CAMERA_PERMISSION /* 202 */:
                    return scrFIIDII.lambda174();
                case 203:
                    return scrFIIDII.lambda175();
                case 204:
                    return scrFIIDII.lambda176();
                case 205:
                    return scrFIIDII.lambda177();
                case 206:
                    return scrFIIDII.lambda178();
                case 207:
                    return scrFIIDII.lambda179();
                case 208:
                    return scrFIIDII.lambda180();
                case 209:
                    return scrFIIDII.lambda181();
                case 210:
                    return scrFIIDII.lambda182();
                case 211:
                    return scrFIIDII.lambda183();
                case 212:
                    return scrFIIDII.lambda184();
                case YaVersion.YOUNG_ANDROID_VERSION /* 213 */:
                    return scrFIIDII.lambda185();
                case 214:
                    return scrFIIDII.lambda186();
                case 215:
                    return scrFIIDII.lambda187();
                case 216:
                    return scrFIIDII.lambda188();
                case 217:
                    return scrFIIDII.lambda189();
                case 218:
                    return scrFIIDII.lambda190();
                case 219:
                    return scrFIIDII.lambda191();
                case 220:
                    return scrFIIDII.lambda192();
                case 221:
                    return scrFIIDII.lambda193();
                case 222:
                    return scrFIIDII.lambda194();
                case 223:
                    return scrFIIDII.lambda195();
                case 224:
                    return scrFIIDII.lambda196();
                case 225:
                    return scrFIIDII.lambda197();
                case 226:
                    return scrFIIDII.lambda198();
                case 227:
                    return scrFIIDII.lambda199();
                case 228:
                    return scrFIIDII.lambda200();
                case 229:
                    return scrFIIDII.lambda201();
                case 230:
                    return scrFIIDII.lambda202();
                case 231:
                    return scrFIIDII.lambda203();
                case 232:
                    return scrFIIDII.lambda204();
                case 233:
                    return scrFIIDII.lambda205();
                case 234:
                    return scrFIIDII.lambda206();
                case 235:
                    return scrFIIDII.lambda207();
                case 236:
                    return scrFIIDII.lambda208();
                case 237:
                    return scrFIIDII.lambda209();
                case 238:
                    return scrFIIDII.lambda210();
                case 239:
                    return scrFIIDII.lambda211();
                case 240:
                    return scrFIIDII.lambda212();
                case LispEscapeFormat.ESCAPE_NORMAL /* 241 */:
                    return scrFIIDII.lambda213();
                case LispEscapeFormat.ESCAPE_ALL /* 242 */:
                    return scrFIIDII.lambda214();
                case 243:
                    return scrFIIDII.lambda215();
                case 244:
                    return scrFIIDII.lambda216();
                case 245:
                    return scrFIIDII.lambda217();
                case 246:
                    return scrFIIDII.lambda218();
                case 247:
                    return scrFIIDII.lambda219();
                case 248:
                    return scrFIIDII.lambda220();
                case 249:
                    return scrFIIDII.lambda221();
                case ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                    return scrFIIDII.lambda222();
                case Telnet.WILL /* 251 */:
                    return scrFIIDII.lambda223();
                case Telnet.WONT /* 252 */:
                    return scrFIIDII.lambda224();
                case Telnet.DO /* 253 */:
                    return scrFIIDII.lambda225();
                case Telnet.DONT /* 254 */:
                    return scrFIIDII.lambda226();
                case 255:
                    return scrFIIDII.lambda227();
                case 256:
                    return scrFIIDII.lambda228();
                case 257:
                    return scrFIIDII.lambda229();
                case 258:
                    return scrFIIDII.lambda230();
                case 259:
                    return scrFIIDII.lambda231();
                case 260:
                    return scrFIIDII.lambda232();
                case 261:
                    return scrFIIDII.lambda233();
                case 262:
                    return scrFIIDII.lambda234();
                case 263:
                    return scrFIIDII.lambda235();
                case 264:
                    return scrFIIDII.lambda236();
                case 265:
                    return scrFIIDII.lambda237();
                case 266:
                    return scrFIIDII.lambda238();
                case 267:
                    return scrFIIDII.lambda239();
                case 268:
                    return scrFIIDII.lambda240();
                case 269:
                    return this.$main.cvFiiDiiTradingChart$Click();
                case 270:
                    return scrFIIDII.lambda241();
                case 271:
                    return scrFIIDII.lambda242();
                case 272:
                    return scrFIIDII.lambda243();
                case 273:
                    return scrFIIDII.lambda244();
                case 274:
                    return scrFIIDII.lambda245();
                case 275:
                    return scrFIIDII.lambda246();
                case 277:
                    return scrFIIDII.lambda248();
                case 278:
                    return scrFIIDII.lambda249();
                case 279:
                    return scrFIIDII.lambda250();
                case 280:
                    return scrFIIDII.lambda251();
            }
        }

        @Override // gnu.expr.ModuleBody
        public int match0(ModuleMethod moduleMethod, CallContext callContext) {
            switch (moduleMethod.selector) {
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
                case 44:
                case 46:
                case 47:
                case 52:
                case 53:
                case 55:
                case 56:
                case 58:
                case 59:
                case 61:
                case 62:
                case 64:
                case 65:
                case 70:
                case 71:
                case 73:
                case 74:
                case 76:
                case 77:
                case 79:
                case 80:
                case 113:
                case 276:
                default:
                    return super.match0(moduleMethod, callContext);
                case 45:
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
                case 54:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 57:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 60:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 63:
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
                case 72:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 75:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 78:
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
                case 92:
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
                case 114:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 115:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 116:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 117:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 118:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 119:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 120:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 121:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 122:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 123:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 124:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 125:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 126:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case WorkQueueKt.MASK /* 127 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 128:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 129:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 130:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 131:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 132:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 133:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 134:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 135:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 136:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 137:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 138:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 139:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 140:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 141:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 142:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 143:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 144:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 145:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 146:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 147:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 148:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 149:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 150:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 151:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 152:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 153:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 154:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 155:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 156:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 157:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 158:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 159:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case ComponentConstants.TEXTBOX_PREFERRED_WIDTH /* 160 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 161:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 162:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 163:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 164:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 165:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 166:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 167:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 168:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 169:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 170:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 171:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 172:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 173:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 174:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 175:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 176:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 177:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 178:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 179:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 180:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 181:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 182:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 183:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 184:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 185:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 186:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 187:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 188:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_DIALOG_FLAG /* 189 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SEEK /* 190 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PLAY /* 191 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE /* 192 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_STOP /* 193 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SOURCE /* 194 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN /* 195 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_DURATION /* 196 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 197:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 198:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 199:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 200:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case ErrorMessages.ERROR_CAMERA_NO_IMAGE_RETURNED /* 201 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case ErrorMessages.ERROR_NO_CAMERA_PERMISSION /* 202 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 203:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 204:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 205:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 206:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 207:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 208:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 209:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 210:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 211:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 212:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case YaVersion.YOUNG_ANDROID_VERSION /* 213 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 214:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 215:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 216:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 217:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 218:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 219:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 220:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 221:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 222:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 223:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 224:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 225:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 226:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 227:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 228:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 229:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 230:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 231:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 232:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 233:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 234:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 235:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 236:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 237:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 238:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 239:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 240:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case LispEscapeFormat.ESCAPE_NORMAL /* 241 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case LispEscapeFormat.ESCAPE_ALL /* 242 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 243:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 244:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 245:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 246:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 247:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 248:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 249:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case Telnet.WILL /* 251 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case Telnet.WONT /* 252 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case Telnet.DO /* 253 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case Telnet.DONT /* 254 */:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 255:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 256:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 257:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 258:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 259:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 260:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 261:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 262:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 263:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 264:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 265:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 266:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 267:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 268:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 269:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 270:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 271:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 272:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 273:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 274:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 275:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 277:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 278:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 279:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 280:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
            }
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            int i = moduleMethod.selector;
            if (i == 15) {
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 17) {
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 113) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 43) {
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
            if (i == 55) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 56) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 64) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 65) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 73) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 74) {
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
            if (i == 77) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 79) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            if (i == 80) {
                callContext.value1 = obj;
                callContext.proc = moduleMethod;
                callContext.pc = 1;
                return 0;
            }
            switch (i) {
                case 11:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 12:
                    if (!(obj instanceof scrFIIDII)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 13:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                default:
                    switch (i) {
                        case 22:
                            callContext.value1 = obj;
                            callContext.proc = moduleMethod;
                            callContext.pc = 1;
                            return 0;
                        case 23:
                            callContext.value1 = obj;
                            callContext.proc = moduleMethod;
                            callContext.pc = 1;
                            return 0;
                        case 24:
                            if (!(obj instanceof scrFIIDII)) {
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
        }

        @Override // gnu.expr.ModuleBody
        public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
            int i = moduleMethod.selector;
            if (i == 14) {
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i == 15) {
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i == 18) {
                if (!(obj instanceof Symbol)) {
                    return -786431;
                }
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
            if (i == 21) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i == 27) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i == 46) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i == 47) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i == 70) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.proc = moduleMethod;
                callContext.pc = 2;
                return 0;
            }
            if (i == 71) {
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
            if (i == 20) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
            }
            if (i == 276) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
            }
            if (i == 25) {
                if (!(obj instanceof scrFIIDII)) {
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
            if (i == 26) {
                if (!(obj instanceof scrFIIDII)) {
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
            if (i == 58) {
                callContext.value1 = obj;
                callContext.value2 = obj2;
                callContext.value3 = obj3;
                callContext.value4 = obj4;
                callContext.proc = moduleMethod;
                callContext.pc = 4;
                return 0;
            }
            if (i != 59) {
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
    }

    static Object lambda24() throws Throwable {
        runtime.setAndCoerceProperty$Ex(Lit67, Lit60, runtime.callComponentMethod(Lit19, Lit20, LList.list2(runtime.get$Mnproperty.apply2(Lit67, Lit68), "yyyy-MM-dd"), Lit69), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit70, Lit60, runtime.callComponentMethod(Lit19, Lit20, LList.list2(runtime.get$Mnproperty.apply2(Lit67, Lit68), "yyyy-MM-dd"), Lit71), Lit62);
        runtime.addGlobalVarToCurrentFormEnvironment(Lit4, runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list2("fii_dii_data", runtime.callComponentMethod(Lit19, Lit20, LList.list2(runtime.get$Mnproperty.apply2(Lit67, Lit68), "yyyy-MM-dd"), Lit72)), Lit73, "make a list"), runtime.callComponentMethod(Lit74, Lit75, LList.list1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit9, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit76), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), Lit77, "dictionary recursive lookup"));
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit78, "=") != Boolean.FALSE) {
            return runtime.setAndCoerceProperty$Ex(Lit79, Lit80, Boolean.FALSE, Lit81);
        }
        runtime.setAndCoerceProperty$Ex(Lit82, Lit60, runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("Outstanding OI of FII in Index options as on ", runtime.get$Mnproperty.apply2(Lit67, Lit60)), Lit83, "join"), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit84, Lit60, runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("<font color=gray>Long</font><br>", Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit85, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,long,oi_current"), Lit86, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit87, "dictionary recursive lookup"))), Lit88, "join"), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit89, Lit60, runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("<font color=gray>Short</font><br>", Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit85, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,short,oi_current"), Lit90, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit91, "dictionary recursive lookup"))), Lit92, "join"), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit93, Lit60, Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit85, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(AddOp.$Mn, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,long,oi_current"), Lit94, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit95, "dictionary recursive lookup"), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,short,oi_current"), Lit96, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit97, "dictionary recursive lookup")), Lit98, "-")), Lit62);
        Scheme.applyToArgs.apply3(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit48, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(AddOp.$Mn, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,long,oi_current"), Lit99, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit100, "dictionary recursive lookup"), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,short,oi_current"), Lit101, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit102, "dictionary recursive lookup")), Lit103, "-"), runtime.lookupInCurrentFormEnvironment(Lit104));
        runtime.setAndCoerceProperty$Ex(Lit105, Lit60, runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("<font color=gray>Long</font><br>", Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit85, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,long,oi_current"), Lit106, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit107, "dictionary recursive lookup"))), Lit108, "join"), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit109, Lit60, runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("<font color=gray>Short</font><br>", Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit85, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,short,oi_current"), Lit110, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit111, "dictionary recursive lookup"))), Lit112, "join"), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit113, Lit60, Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit85, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(AddOp.$Mn, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,long,oi_current"), Lit114, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit115, "dictionary recursive lookup"), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,short,oi_current"), Lit116, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit117, "dictionary recursive lookup")), Lit118, "-")), Lit62);
        Scheme.applyToArgs.apply3(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit48, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(AddOp.$Mn, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,short,oi_current"), Lit119, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit120, "dictionary recursive lookup"), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,long,oi_current"), Lit121, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit122, "dictionary recursive lookup")), Lit123, "-"), runtime.lookupInCurrentFormEnvironment(Lit124));
        runtime.setAndCoerceProperty$Ex(Lit125, Lit60, Scheme.applyToArgs.apply4(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit126, runtime.$Stthe$Mnnull$Mnvalue$St), Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit127, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,long,oi_change"), Lit128, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit129, "dictionary recursive lookup")), runtime.callYailPrimitive(runtime.format$Mnas$Mndecimal, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,long,oi_change_percent"), Lit130, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit131, "dictionary recursive lookup"), Lit31), Lit132, "format as decimal"), "Long"), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit133, Lit60, Scheme.applyToArgs.apply4(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit126, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,short,oi_change"), Lit134, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit135, "dictionary recursive lookup"), runtime.callYailPrimitive(runtime.format$Mnas$Mndecimal, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,short,oi_change_percent"), Lit136, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit137, "dictionary recursive lookup"), Lit31), Lit138, "format as decimal"), "Short"), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit139, Lit60, runtime.callYailPrimitive(strings.string$Mnappend, LList.list2(runtime.callYailPrimitive(AddOp.$Mn, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,long,oi_change"), Lit140, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit141, "dictionary recursive lookup"), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,short,oi_change"), Lit142, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit143, "dictionary recursive lookup")), Lit144, "-"), " Qty"), Lit145, "join"), Lit62);
        Scheme.applyToArgs.apply3(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit48, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(AddOp.$Mn, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,long,oi_current"), Lit146, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit147, "dictionary recursive lookup"), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,short,oi_current"), Lit148, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit149, "dictionary recursive lookup")), Lit150, "-"), runtime.lookupInCurrentFormEnvironment(Lit151));
        runtime.setAndCoerceProperty$Ex(Lit152, Lit60, Scheme.applyToArgs.apply4(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit126, runtime.$Stthe$Mnnull$Mnvalue$St), Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit127, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,long,oi_change"), Lit153, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit154, "dictionary recursive lookup")), runtime.callYailPrimitive(runtime.format$Mnas$Mndecimal, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,long,oi_change_percent"), Lit155, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit156, "dictionary recursive lookup"), Lit31), Lit157, "format as decimal"), "Long"), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit158, Lit60, Scheme.applyToArgs.apply4(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit126, runtime.$Stthe$Mnnull$Mnvalue$St), Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit127, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,short,oi_change"), Lit159, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit160, "dictionary recursive lookup")), runtime.callYailPrimitive(runtime.format$Mnas$Mndecimal, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,short,oi_change_percent"), Lit161, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit162, "dictionary recursive lookup"), Lit31), Lit163, "format as decimal"), "Short"), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit164, Lit60, runtime.callYailPrimitive(strings.string$Mnappend, LList.list2(runtime.callYailPrimitive(AddOp.$Mn, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,long,oi_change"), Lit165, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit166, "dictionary recursive lookup"), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,short,oi_change"), Lit167, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit168, "dictionary recursive lookup")), Lit169, "-"), " Qty"), Lit170, "join"), Lit62);
        Scheme.applyToArgs.apply3(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit48, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(AddOp.$Mn, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,short,oi_change"), Lit171, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit172, "dictionary recursive lookup"), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,long,oi_change"), Lit173, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit174, "dictionary recursive lookup")), Lit175, "-"), runtime.lookupInCurrentFormEnvironment(Lit176));
        SimpleSymbol simpleSymbol = Lit177;
        SimpleSymbol simpleSymbol2 = Lit60;
        Object objCallYailPrimitive = runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("cash,fii,buy_sell_difference"), Lit178, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit179, "dictionary recursive lookup");
        ModuleMethod moduleMethod = strings.string$Mnappend;
        Pair pairList1 = LList.list1("<font color=gray>FII</font><br><font color=");
        boolean z = objCallYailPrimitive instanceof Package;
        Object objApply2 = Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit43, runtime.$Stthe$Mnnull$Mnvalue$St), z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit180), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive);
        ApplyToArgs applyToArgs = Scheme.applyToArgs;
        Object objLookupGlobalVarInCurrentFormEnvironment = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit127, runtime.$Stthe$Mnnull$Mnvalue$St);
        if (z) {
            objCallYailPrimitive = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit180), " is not bound in the current context"), "Unbound Variable");
        }
        LList.chain4(pairList1, objApply2, ">₹ ", applyToArgs.apply2(objLookupGlobalVarInCurrentFormEnvironment, objCallYailPrimitive), " Cr </font>");
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, runtime.callYailPrimitive(moduleMethod, pairList1, Lit181, "join"), Lit62);
        SimpleSymbol simpleSymbol3 = Lit182;
        SimpleSymbol simpleSymbol4 = Lit60;
        Object objCallYailPrimitive2 = runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("cash,dii,buy_sell_difference"), Lit183, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit184, "dictionary recursive lookup");
        ModuleMethod moduleMethod2 = strings.string$Mnappend;
        Pair pairList12 = LList.list1("<font color=gray>DII</font><br><font color=");
        ApplyToArgs applyToArgs2 = Scheme.applyToArgs;
        Object objLookupGlobalVarInCurrentFormEnvironment2 = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit43, runtime.$Stthe$Mnnull$Mnvalue$St);
        boolean z2 = objCallYailPrimitive2 instanceof Package;
        if (z2) {
            objCallYailPrimitive2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit180), " is not bound in the current context"), "Unbound Variable");
        }
        LList.chain4(pairList12, applyToArgs2.apply2(objLookupGlobalVarInCurrentFormEnvironment2, objCallYailPrimitive2), ">₹ ", Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit127, runtime.$Stthe$Mnnull$Mnvalue$St), z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit180), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive2), " Cr </font>");
        runtime.setAndCoerceProperty$Ex(simpleSymbol3, simpleSymbol4, runtime.callYailPrimitive(moduleMethod2, pairList12, Lit185, "join"), Lit62);
        SimpleSymbol simpleSymbol5 = Lit186;
        SimpleSymbol simpleSymbol6 = Lit60;
        Object objCallYailPrimitive3 = runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("future,fii,buy_sell_difference"), Lit187, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit188, "dictionary recursive lookup");
        ModuleMethod moduleMethod3 = strings.string$Mnappend;
        Pair pairList13 = LList.list1("<font color=gray>FII</font><br><font color=");
        boolean z3 = objCallYailPrimitive3 instanceof Package;
        Object objApply22 = Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit43, runtime.$Stthe$Mnnull$Mnvalue$St), z3 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit180), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive3);
        ApplyToArgs applyToArgs3 = Scheme.applyToArgs;
        Object objLookupGlobalVarInCurrentFormEnvironment3 = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit127, runtime.$Stthe$Mnnull$Mnvalue$St);
        if (z3) {
            objCallYailPrimitive3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit180), " is not bound in the current context"), "Unbound Variable");
        }
        LList.chain4(pairList13, objApply22, ">₹ ", applyToArgs3.apply2(objLookupGlobalVarInCurrentFormEnvironment3, objCallYailPrimitive3), " Cr </font>");
        runtime.setAndCoerceProperty$Ex(simpleSymbol5, simpleSymbol6, runtime.callYailPrimitive(moduleMethod3, pairList13, Lit189, "join"), Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit79, Lit80, Boolean.TRUE, Lit81);
    }

    static Procedure lambda25() {
        return lambda$Fn25;
    }

    static Object lambda26() throws Throwable {
        runtime.setAndCoerceProperty$Ex(Lit67, Lit60, runtime.callComponentMethod(Lit19, Lit20, LList.list2(runtime.get$Mnproperty.apply2(Lit67, Lit68), "yyyy-MM-dd"), Lit190), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit70, Lit60, runtime.callComponentMethod(Lit19, Lit20, LList.list2(runtime.get$Mnproperty.apply2(Lit67, Lit68), "yyyy-MM-dd"), Lit191), Lit62);
        runtime.addGlobalVarToCurrentFormEnvironment(Lit4, runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list2("fii_dii_data", runtime.callComponentMethod(Lit19, Lit20, LList.list2(runtime.get$Mnproperty.apply2(Lit67, Lit68), "yyyy-MM-dd"), Lit192)), Lit193, "make a list"), runtime.callComponentMethod(Lit74, Lit75, LList.list1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit9, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit194), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), Lit195, "dictionary recursive lookup"));
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit196, "=") != Boolean.FALSE) {
            return runtime.setAndCoerceProperty$Ex(Lit79, Lit80, Boolean.FALSE, Lit81);
        }
        runtime.setAndCoerceProperty$Ex(Lit82, Lit60, runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("Outstanding OI of FII in Index options as on ", runtime.get$Mnproperty.apply2(Lit67, Lit60)), Lit197, "join"), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit84, Lit60, runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("<font color=gray>Long</font><br>", Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit85, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,long,oi_current"), Lit198, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit199, "dictionary recursive lookup"))), Lit200, "join"), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit89, Lit60, runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("<font color=gray>Short</font><br>", Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit85, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,short,oi_current"), Lit201, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit202, "dictionary recursive lookup"))), Lit203, "join"), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit93, Lit60, Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit85, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(AddOp.$Mn, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,long,oi_current"), Lit204, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit205, "dictionary recursive lookup"), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,short,oi_current"), Lit206, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit207, "dictionary recursive lookup")), Lit208, "-")), Lit62);
        Scheme.applyToArgs.apply3(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit48, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(AddOp.$Mn, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,long,oi_current"), Lit209, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit210, "dictionary recursive lookup"), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,short,oi_current"), Lit211, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit212, "dictionary recursive lookup")), Lit213, "-"), runtime.lookupInCurrentFormEnvironment(Lit104));
        runtime.setAndCoerceProperty$Ex(Lit105, Lit60, runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("<font color=gray>Long</font><br>", Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit85, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,long,oi_current"), Lit214, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit215, "dictionary recursive lookup"))), Lit216, "join"), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit109, Lit60, runtime.callYailPrimitive(strings.string$Mnappend, LList.list2("<font color=gray>Short</font><br>", Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit85, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,short,oi_current"), Lit217, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit218, "dictionary recursive lookup"))), Lit219, "join"), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit113, Lit60, Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit85, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(AddOp.$Mn, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,long,oi_current"), Lit220, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit221, "dictionary recursive lookup"), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,short,oi_current"), Lit222, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit223, "dictionary recursive lookup")), Lit224, "-")), Lit62);
        Scheme.applyToArgs.apply3(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit48, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(AddOp.$Mn, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,short,oi_current"), Lit225, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit226, "dictionary recursive lookup"), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,long,oi_current"), Lit227, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit228, "dictionary recursive lookup")), Lit229, "-"), runtime.lookupInCurrentFormEnvironment(Lit124));
        runtime.setAndCoerceProperty$Ex(Lit125, Lit60, Scheme.applyToArgs.apply4(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit126, runtime.$Stthe$Mnnull$Mnvalue$St), Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit127, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,long,oi_change"), Lit230, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit231, "dictionary recursive lookup")), runtime.callYailPrimitive(runtime.format$Mnas$Mndecimal, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,long,oi_change_percent"), Lit232, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit233, "dictionary recursive lookup"), Lit31), Lit234, "format as decimal"), "Long"), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit133, Lit60, Scheme.applyToArgs.apply4(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit126, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,short,oi_change"), Lit235, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit236, "dictionary recursive lookup"), runtime.callYailPrimitive(runtime.format$Mnas$Mndecimal, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,short,oi_change_percent"), Lit237, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit238, "dictionary recursive lookup"), Lit31), Lit239, "format as decimal"), "Short"), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit139, Lit60, runtime.callYailPrimitive(strings.string$Mnappend, LList.list2(runtime.callYailPrimitive(AddOp.$Mn, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,long,oi_change"), Lit240, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit241, "dictionary recursive lookup"), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,short,oi_change"), Lit242, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit243, "dictionary recursive lookup")), Lit244, "-"), " Qty"), Lit245, "join"), Lit62);
        Scheme.applyToArgs.apply3(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit48, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(AddOp.$Mn, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,long,oi_current"), Lit246, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit247, "dictionary recursive lookup"), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,short,oi_current"), Lit248, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit249, "dictionary recursive lookup")), Lit250, "-"), runtime.lookupInCurrentFormEnvironment(Lit151));
        runtime.setAndCoerceProperty$Ex(Lit152, Lit60, Scheme.applyToArgs.apply4(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit126, runtime.$Stthe$Mnnull$Mnvalue$St), Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit127, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,long,oi_change"), Lit251, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit252, "dictionary recursive lookup")), runtime.callYailPrimitive(runtime.format$Mnas$Mndecimal, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,long,oi_change_percent"), Lit253, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit254, "dictionary recursive lookup"), Lit31), Lit255, "format as decimal"), "Long"), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit158, Lit60, Scheme.applyToArgs.apply4(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit126, runtime.$Stthe$Mnnull$Mnvalue$St), Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit127, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,short,oi_change"), Lit256, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit257, "dictionary recursive lookup")), runtime.callYailPrimitive(runtime.format$Mnas$Mndecimal, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,short,oi_change_percent"), Lit258, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit259, "dictionary recursive lookup"), Lit31), Lit260, "format as decimal"), "Short"), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit164, Lit60, runtime.callYailPrimitive(strings.string$Mnappend, LList.list2(runtime.callYailPrimitive(AddOp.$Mn, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,long,oi_change"), Lit261, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit262, "dictionary recursive lookup"), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,short,oi_change"), Lit263, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit264, "dictionary recursive lookup")), Lit265, "-"), " Qty"), Lit266, "join"), Lit62);
        Scheme.applyToArgs.apply3(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit48, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.callYailPrimitive(AddOp.$Mn, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,short,oi_change"), Lit267, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit268, "dictionary recursive lookup"), runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,long,oi_change"), Lit269, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit270, "dictionary recursive lookup")), Lit271, "-"), runtime.lookupInCurrentFormEnvironment(Lit176));
        SimpleSymbol simpleSymbol = Lit177;
        SimpleSymbol simpleSymbol2 = Lit60;
        Object objCallYailPrimitive = runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("cash,fii,buy_sell_difference"), Lit272, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit273, "dictionary recursive lookup");
        ModuleMethod moduleMethod = strings.string$Mnappend;
        Pair pairList1 = LList.list1("<font color=gray>FII</font><br><font color=");
        boolean z = objCallYailPrimitive instanceof Package;
        Object objApply2 = Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit43, runtime.$Stthe$Mnnull$Mnvalue$St), z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit180), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive);
        ApplyToArgs applyToArgs = Scheme.applyToArgs;
        Object objLookupGlobalVarInCurrentFormEnvironment = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit127, runtime.$Stthe$Mnnull$Mnvalue$St);
        if (z) {
            objCallYailPrimitive = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit180), " is not bound in the current context"), "Unbound Variable");
        }
        LList.chain4(pairList1, objApply2, ">₹ ", applyToArgs.apply2(objLookupGlobalVarInCurrentFormEnvironment, objCallYailPrimitive), " Cr </font>");
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, runtime.callYailPrimitive(moduleMethod, pairList1, Lit274, "join"), Lit62);
        SimpleSymbol simpleSymbol3 = Lit182;
        SimpleSymbol simpleSymbol4 = Lit60;
        Object objCallYailPrimitive2 = runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("cash,dii,buy_sell_difference"), Lit275, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit276, "dictionary recursive lookup");
        ModuleMethod moduleMethod2 = strings.string$Mnappend;
        Pair pairList12 = LList.list1("<font color=gray>DII</font><br><font color=");
        ApplyToArgs applyToArgs2 = Scheme.applyToArgs;
        Object objLookupGlobalVarInCurrentFormEnvironment2 = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit43, runtime.$Stthe$Mnnull$Mnvalue$St);
        boolean z2 = objCallYailPrimitive2 instanceof Package;
        if (z2) {
            objCallYailPrimitive2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit180), " is not bound in the current context"), "Unbound Variable");
        }
        LList.chain4(pairList12, applyToArgs2.apply2(objLookupGlobalVarInCurrentFormEnvironment2, objCallYailPrimitive2), ">₹ ", Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit127, runtime.$Stthe$Mnnull$Mnvalue$St), z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit180), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive2), " Cr </font>");
        runtime.setAndCoerceProperty$Ex(simpleSymbol3, simpleSymbol4, runtime.callYailPrimitive(moduleMethod2, pairList12, Lit277, "join"), Lit62);
        SimpleSymbol simpleSymbol5 = Lit186;
        SimpleSymbol simpleSymbol6 = Lit60;
        Object objCallYailPrimitive3 = runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("future,fii,buy_sell_difference"), Lit278, "list from csv row"), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit4, runtime.$Stthe$Mnnull$Mnvalue$St), Component.CHIP_TYPE_CHOICE), Lit279, "dictionary recursive lookup");
        ModuleMethod moduleMethod3 = strings.string$Mnappend;
        Pair pairList13 = LList.list1("<font color=gray>FII</font><br><font color=");
        boolean z3 = objCallYailPrimitive3 instanceof Package;
        Object objApply22 = Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit43, runtime.$Stthe$Mnnull$Mnvalue$St), z3 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit180), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive3);
        ApplyToArgs applyToArgs3 = Scheme.applyToArgs;
        Object objLookupGlobalVarInCurrentFormEnvironment3 = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit127, runtime.$Stthe$Mnnull$Mnvalue$St);
        if (z3) {
            objCallYailPrimitive3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit180), " is not bound in the current context"), "Unbound Variable");
        }
        LList.chain4(pairList13, objApply22, ">₹ ", applyToArgs3.apply2(objLookupGlobalVarInCurrentFormEnvironment3, objCallYailPrimitive3), " Cr </font>");
        runtime.setAndCoerceProperty$Ex(simpleSymbol5, simpleSymbol6, runtime.callYailPrimitive(moduleMethod3, pairList13, Lit280, "join"), Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit79, Lit80, Boolean.TRUE, Lit81);
    }

    static Object lambda27(Object obj, Object obj2, Object obj3) {
        ModuleMethod moduleMethod = runtime.string$Mnreplace$Mnall;
        ModuleMethod moduleMethod2 = strings.string$Mnappend;
        Pair pairList1 = LList.list1("<font color=gray>{LS} OI Chg.</font><br>");
        ApplyToArgs applyToArgs = Scheme.applyToArgs;
        Object objLookupGlobalVarInCurrentFormEnvironment = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit127, runtime.$Stthe$Mnnull$Mnvalue$St);
        Object objSignalRuntimeError = obj;
        if (objSignalRuntimeError instanceof Package) {
            objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit281), " is not bound in the current context"), "Unbound Variable");
        }
        Object objSignalRuntimeError2 = obj2;
        boolean z = objSignalRuntimeError2 instanceof Package;
        Pair pairChain4 = LList.chain4(pairList1, applyToArgs.apply2(objLookupGlobalVarInCurrentFormEnvironment, objSignalRuntimeError), "<small> <font color=", Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit43, runtime.$Stthe$Mnnull$Mnvalue$St), z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit282), " is not bound in the current context"), "Unbound Variable") : objSignalRuntimeError2), ">");
        ApplyToArgs applyToArgs2 = Scheme.applyToArgs;
        Object objLookupGlobalVarInCurrentFormEnvironment2 = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit127, runtime.$Stthe$Mnnull$Mnvalue$St);
        if (z) {
            objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit282), " is not bound in the current context"), "Unbound Variable");
        }
        LList.chain1(LList.chain1(pairChain4, applyToArgs2.apply2(objLookupGlobalVarInCurrentFormEnvironment2, objSignalRuntimeError2)), "%</font></small>");
        Object objCallYailPrimitive = runtime.callYailPrimitive(moduleMethod2, pairList1, Lit283, "join");
        Object objSignalRuntimeError3 = obj3;
        if (objSignalRuntimeError3 instanceof Package) {
            objSignalRuntimeError3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit284), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callYailPrimitive(moduleMethod, LList.list3(objCallYailPrimitive, "{LS}", objSignalRuntimeError3), Lit285, "replace all");
    }

    static Procedure lambda28() {
        return lambda$Fn28;
    }

    static Object lambda29(Object obj, Object obj2, Object obj3) {
        ModuleMethod moduleMethod = runtime.string$Mnreplace$Mnall;
        ModuleMethod moduleMethod2 = strings.string$Mnappend;
        Pair pairList1 = LList.list1("<font color=gray>{LS} OI Chg.</font><br>");
        ApplyToArgs applyToArgs = Scheme.applyToArgs;
        Object objLookupGlobalVarInCurrentFormEnvironment = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit127, runtime.$Stthe$Mnnull$Mnvalue$St);
        Object objSignalRuntimeError = obj;
        if (objSignalRuntimeError instanceof Package) {
            objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit281), " is not bound in the current context"), "Unbound Variable");
        }
        Object objSignalRuntimeError2 = obj2;
        boolean z = objSignalRuntimeError2 instanceof Package;
        Pair pairChain4 = LList.chain4(pairList1, applyToArgs.apply2(objLookupGlobalVarInCurrentFormEnvironment, objSignalRuntimeError), "<small> <font color=", Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit43, runtime.$Stthe$Mnnull$Mnvalue$St), z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit282), " is not bound in the current context"), "Unbound Variable") : objSignalRuntimeError2), ">");
        ApplyToArgs applyToArgs2 = Scheme.applyToArgs;
        Object objLookupGlobalVarInCurrentFormEnvironment2 = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit127, runtime.$Stthe$Mnnull$Mnvalue$St);
        if (z) {
            objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit282), " is not bound in the current context"), "Unbound Variable");
        }
        LList.chain1(LList.chain1(pairChain4, applyToArgs2.apply2(objLookupGlobalVarInCurrentFormEnvironment2, objSignalRuntimeError2)), "%</font></small>");
        Object objCallYailPrimitive = runtime.callYailPrimitive(moduleMethod2, pairList1, Lit286, "join");
        Object objSignalRuntimeError3 = obj3;
        if (objSignalRuntimeError3 instanceof Package) {
            objSignalRuntimeError3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit284), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callYailPrimitive(moduleMethod, LList.list3(objCallYailPrimitive, "{LS}", objSignalRuntimeError3), Lit287, "replace all");
    }

    /* compiled from: scrFIIDII.yail */
    public class frame2 extends ModuleBody {
        Object $temp;
        final ModuleMethod proc$Fn33 = new ModuleMethod(this, 3, scrFIIDII.Lit308, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            return moduleMethod.selector == 3 ? lambda34proc(obj) : super.apply1(moduleMethod, obj);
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

        public Object lambda34proc(Object obj) {
            ModuleMethod moduleMethod = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
            Object objSignalRuntimeError = this.$temp;
            if (objSignalRuntimeError instanceof Package) {
                objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit300), " is not bound in the current context"), "Unbound Variable");
            }
            ModuleMethod moduleMethod2 = runtime.yail$Mnlist$Mnjoin$Mnwith$Mnseparator;
            if (obj instanceof Package) {
                obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit301), " is not bound in the current context"), "Unbound Variable");
            }
            return runtime.callYailPrimitive(moduleMethod, LList.list2(objSignalRuntimeError, runtime.callYailPrimitive(moduleMethod2, LList.list2(obj, "##"), scrFIIDII.Lit302, "join with separator")), scrFIIDII.Lit303, "add items to list");
        }
    }

    /* compiled from: scrFIIDII.yail */
    public class frame3 extends ModuleBody {
        Object $temp;
        final ModuleMethod proc$Fn36 = new ModuleMethod(this, 4, scrFIIDII.Lit308, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            return moduleMethod.selector == 4 ? lambda37proc(obj) : super.apply1(moduleMethod, obj);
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

        public Object lambda37proc(Object obj) {
            ModuleMethod moduleMethod = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
            Object objSignalRuntimeError = this.$temp;
            if (objSignalRuntimeError instanceof Package) {
                objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit300), " is not bound in the current context"), "Unbound Variable");
            }
            ModuleMethod moduleMethod2 = runtime.yail$Mnlist$Mnjoin$Mnwith$Mnseparator;
            if (obj instanceof Package) {
                obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit301), " is not bound in the current context"), "Unbound Variable");
            }
            return runtime.callYailPrimitive(moduleMethod, LList.list2(objSignalRuntimeError, runtime.callYailPrimitive(moduleMethod2, LList.list2(obj, "##"), scrFIIDII.Lit310, "join with separator")), scrFIIDII.Lit311, "add items to list");
        }
    }

    static Object lambda30(Object obj) {
        ModuleMethod moduleMethod = strings.string$Mnappend;
        ModuleMethod moduleMethod2 = runtime.format$Mnas$Mndecimal;
        ModuleMethod moduleMethod3 = runtime.yail$Mndivide;
        if (obj instanceof Package) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit24), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callYailPrimitive(moduleMethod, LList.list2(runtime.callYailPrimitive(moduleMethod2, LList.list2(runtime.callYailPrimitive(moduleMethod3, LList.list2(obj, Lit288), Lit289, "yail-divide"), Lit29), Lit290, "format as decimal"), "L"), Lit291, "join");
    }

    static Procedure lambda31() {
        return lambda$Fn31;
    }

    static Object lambda32(Object obj) {
        ModuleMethod moduleMethod = strings.string$Mnappend;
        ModuleMethod moduleMethod2 = runtime.format$Mnas$Mndecimal;
        ModuleMethod moduleMethod3 = runtime.yail$Mndivide;
        if (obj instanceof Package) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit24), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callYailPrimitive(moduleMethod, LList.list2(runtime.callYailPrimitive(moduleMethod2, LList.list2(runtime.callYailPrimitive(moduleMethod3, LList.list2(obj, Lit288), Lit292, "yail-divide"), Lit29), Lit293, "format as decimal"), "L"), Lit294, "join");
    }

    /* compiled from: scrFIIDII.yail */
    public class frame4 extends ModuleBody {
        Object $KeyList;
        Object $ValueList;
        Object $result;
        final ModuleMethod proc$Fn38 = new ModuleMethod(this, 5, scrFIIDII.Lit308, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            if (moduleMethod.selector != 5) {
                return super.apply1(moduleMethod, obj);
            }
            lambda39proc(obj);
            return Values.empty;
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

        public void lambda39proc(Object obj) {
            ModuleMethod moduleMethod = runtime.string$Mnreplace$Mnall;
            Object objSignalRuntimeError = this.$result;
            if (objSignalRuntimeError instanceof Package) {
                objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit322), " is not bound in the current context"), "Unbound Variable");
            }
            Object objSignalRuntimeError2 = obj;
            boolean z = objSignalRuntimeError2 instanceof Package;
            Object objSignalRuntimeError3 = z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit323), " is not bound in the current context"), "Unbound Variable") : objSignalRuntimeError2;
            ModuleMethod moduleMethod2 = runtime.yail$Mnlist$Mnget$Mnitem;
            Object objSignalRuntimeError4 = this.$ValueList;
            if (objSignalRuntimeError4 instanceof Package) {
                objSignalRuntimeError4 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit319), " is not bound in the current context"), "Unbound Variable");
            }
            ModuleMethod moduleMethod3 = runtime.yail$Mnlist$Mnindex;
            if (z) {
                objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit323), " is not bound in the current context"), "Unbound Variable");
            }
            Object objSignalRuntimeError5 = this.$KeyList;
            if (objSignalRuntimeError5 instanceof Package) {
                objSignalRuntimeError5 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit317), " is not bound in the current context"), "Unbound Variable");
            }
            this.$result = runtime.callYailPrimitive(moduleMethod, LList.list3(objSignalRuntimeError, objSignalRuntimeError3, runtime.callYailPrimitive(moduleMethod2, LList.list2(objSignalRuntimeError4, runtime.callYailPrimitive(moduleMethod3, LList.list2(objSignalRuntimeError2, objSignalRuntimeError5), scrFIIDII.Lit324, "index in list")), scrFIIDII.Lit325, "select list item")), scrFIIDII.Lit326, "replace all");
        }
    }

    /* compiled from: scrFIIDII.yail */
    public class frame5 extends ModuleBody {
        Object $KeyList;
        Object $ValueList;
        Object $result;
        final ModuleMethod proc$Fn41 = new ModuleMethod(this, 6, scrFIIDII.Lit308, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            if (moduleMethod.selector != 6) {
                return super.apply1(moduleMethod, obj);
            }
            lambda42proc(obj);
            return Values.empty;
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            if (moduleMethod.selector != 6) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }

        public void lambda42proc(Object obj) {
            ModuleMethod moduleMethod = runtime.string$Mnreplace$Mnall;
            Object objSignalRuntimeError = this.$result;
            if (objSignalRuntimeError instanceof Package) {
                objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit322), " is not bound in the current context"), "Unbound Variable");
            }
            Object objSignalRuntimeError2 = obj;
            boolean z = objSignalRuntimeError2 instanceof Package;
            Object objSignalRuntimeError3 = z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit323), " is not bound in the current context"), "Unbound Variable") : objSignalRuntimeError2;
            ModuleMethod moduleMethod2 = runtime.yail$Mnlist$Mnget$Mnitem;
            Object objSignalRuntimeError4 = this.$ValueList;
            if (objSignalRuntimeError4 instanceof Package) {
                objSignalRuntimeError4 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit319), " is not bound in the current context"), "Unbound Variable");
            }
            ModuleMethod moduleMethod3 = runtime.yail$Mnlist$Mnindex;
            if (z) {
                objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit323), " is not bound in the current context"), "Unbound Variable");
            }
            Object objSignalRuntimeError5 = this.$KeyList;
            if (objSignalRuntimeError5 instanceof Package) {
                objSignalRuntimeError5 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit317), " is not bound in the current context"), "Unbound Variable");
            }
            this.$result = runtime.callYailPrimitive(moduleMethod, LList.list3(objSignalRuntimeError, objSignalRuntimeError3, runtime.callYailPrimitive(moduleMethod2, LList.list2(objSignalRuntimeError4, runtime.callYailPrimitive(moduleMethod3, LList.list2(objSignalRuntimeError2, objSignalRuntimeError5), scrFIIDII.Lit330, "index in list")), scrFIIDII.Lit331, "select list item")), scrFIIDII.Lit332, "replace all");
        }
    }

    static Object lambda33(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        frame2 frame2Var = new frame2();
        ModuleMethod moduleMethod = runtime.yail$Mnlist$Mnjoin$Mnwith$Mnseparator;
        ModuleMethod moduleMethod2 = runtime.make$Mnyail$Mnlist;
        Object objSignalRuntimeError = obj;
        if (objSignalRuntimeError instanceof Package) {
            objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit296), " is not bound in the current context"), "Unbound Variable");
        }
        Object objSignalRuntimeError2 = obj2;
        if (objSignalRuntimeError2 instanceof Package) {
            objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit297), " is not bound in the current context"), "Unbound Variable");
        }
        ModuleMethod moduleMethod3 = runtime.yail$Mnlist$Mnjoin$Mnwith$Mnseparator;
        Object objSignalRuntimeError3 = obj3;
        if (objSignalRuntimeError3 instanceof Package) {
            objSignalRuntimeError3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit298), " is not bound in the current context"), "Unbound Variable");
        }
        Object objCallYailPrimitive = runtime.callYailPrimitive(moduleMethod3, LList.list2(objSignalRuntimeError3, "||"), Lit299, "join with separator");
        ModuleMethod moduleMethod4 = runtime.yail$Mnlist$Mnjoin$Mnwith$Mnseparator;
        frame2Var.$temp = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        ModuleMethod moduleMethod5 = frame2Var.proc$Fn33;
        ModuleMethod moduleMethod6 = frame2Var.proc$Fn33;
        Object objSignalRuntimeError4 = obj4;
        if (objSignalRuntimeError4 instanceof Package) {
            objSignalRuntimeError4 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit304), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.yailForEach(moduleMethod6, objSignalRuntimeError4);
        return runtime.callYailPrimitive(moduleMethod, LList.list2(runtime.callYailPrimitive(moduleMethod2, LList.list4(objSignalRuntimeError, objSignalRuntimeError2, objCallYailPrimitive, runtime.callYailPrimitive(moduleMethod4, LList.list2(frame2Var.$temp instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit300), " is not bound in the current context"), "Unbound Variable") : frame2Var.$temp, "||"), Lit305, "join with separator")), Lit306, "make a list"), "&&"), Lit307, "join with separator");
    }

    static Procedure lambda35() {
        return lambda$Fn35;
    }

    static Object lambda36(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        frame3 frame3Var = new frame3();
        ModuleMethod moduleMethod = runtime.yail$Mnlist$Mnjoin$Mnwith$Mnseparator;
        ModuleMethod moduleMethod2 = runtime.make$Mnyail$Mnlist;
        Object objSignalRuntimeError = obj;
        if (objSignalRuntimeError instanceof Package) {
            objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit296), " is not bound in the current context"), "Unbound Variable");
        }
        Object objSignalRuntimeError2 = obj2;
        if (objSignalRuntimeError2 instanceof Package) {
            objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit297), " is not bound in the current context"), "Unbound Variable");
        }
        ModuleMethod moduleMethod3 = runtime.yail$Mnlist$Mnjoin$Mnwith$Mnseparator;
        Object objSignalRuntimeError3 = obj3;
        if (objSignalRuntimeError3 instanceof Package) {
            objSignalRuntimeError3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit298), " is not bound in the current context"), "Unbound Variable");
        }
        Object objCallYailPrimitive = runtime.callYailPrimitive(moduleMethod3, LList.list2(objSignalRuntimeError3, "||"), Lit309, "join with separator");
        ModuleMethod moduleMethod4 = runtime.yail$Mnlist$Mnjoin$Mnwith$Mnseparator;
        frame3Var.$temp = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        ModuleMethod moduleMethod5 = frame3Var.proc$Fn36;
        ModuleMethod moduleMethod6 = frame3Var.proc$Fn36;
        Object objSignalRuntimeError4 = obj4;
        if (objSignalRuntimeError4 instanceof Package) {
            objSignalRuntimeError4 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit304), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.yailForEach(moduleMethod6, objSignalRuntimeError4);
        return runtime.callYailPrimitive(moduleMethod, LList.list2(runtime.callYailPrimitive(moduleMethod2, LList.list4(objSignalRuntimeError, objSignalRuntimeError2, objCallYailPrimitive, runtime.callYailPrimitive(moduleMethod4, LList.list2(frame3Var.$temp instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit300), " is not bound in the current context"), "Unbound Variable") : frame3Var.$temp, "||"), Lit312, "join with separator")), Lit313, "make a list"), "&&"), Lit314, "join with separator");
    }

    static Object lambda38(Object obj, Object obj2, Object obj3) throws Throwable {
        frame4 frame4Var = new frame4();
        frame4Var.$KeyList = obj2;
        frame4Var.$ValueList = obj3;
        if (obj instanceof Package) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit316), " is not bound in the current context"), "Unbound Variable");
        }
        frame4Var.$result = obj;
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnlength, LList.list1(frame4Var.$KeyList instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit317), " is not bound in the current context"), "Unbound Variable") : frame4Var.$KeyList), Lit318, "length of list"), runtime.callYailPrimitive(runtime.yail$Mnlist$Mnlength, LList.list1(frame4Var.$ValueList instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit319), " is not bound in the current context"), "Unbound Variable") : frame4Var.$ValueList), Lit320, "length of list")), Lit321, "=") != Boolean.FALSE) {
            ModuleMethod moduleMethod = frame4Var.proc$Fn38;
            runtime.yailForEach(frame4Var.proc$Fn38, frame4Var.$KeyList instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit317), " is not bound in the current context"), "Unbound Variable") : frame4Var.$KeyList);
        } else {
            frame4Var.$result = "Error";
        }
        return frame4Var.$result instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit322), " is not bound in the current context"), "Unbound Variable") : frame4Var.$result;
    }

    static Procedure lambda40() {
        return lambda$Fn40;
    }

    static Object lambda41(Object obj, Object obj2, Object obj3) throws Throwable {
        frame5 frame5Var = new frame5();
        frame5Var.$KeyList = obj2;
        frame5Var.$ValueList = obj3;
        if (obj instanceof Package) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit316), " is not bound in the current context"), "Unbound Variable");
        }
        frame5Var.$result = obj;
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnlength, LList.list1(frame5Var.$KeyList instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit317), " is not bound in the current context"), "Unbound Variable") : frame5Var.$KeyList), Lit327, "length of list"), runtime.callYailPrimitive(runtime.yail$Mnlist$Mnlength, LList.list1(frame5Var.$ValueList instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit319), " is not bound in the current context"), "Unbound Variable") : frame5Var.$ValueList), Lit328, "length of list")), Lit329, "=") != Boolean.FALSE) {
            ModuleMethod moduleMethod = frame5Var.proc$Fn41;
            runtime.yailForEach(frame5Var.proc$Fn41, frame5Var.$KeyList instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit317), " is not bound in the current context"), "Unbound Variable") : frame5Var.$KeyList);
        } else {
            frame5Var.$result = "Error";
        }
        return frame5Var.$result instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit322), " is not bound in the current context"), "Unbound Variable") : frame5Var.$result;
    }

    /* compiled from: scrFIIDII.yail */
    public class frame6 extends ModuleBody {
        Object $calls_oi;
        Object $dates_label;
        Object $fii_calls;
        Object $fii_fut;
        Object $fii_fut_oi;
        Object $fii_oi;
        Object $fii_puts;
        Object $puts_oi;
        final ModuleMethod proc$Fn46 = new ModuleMethod(this, 7, scrFIIDII.Lit308, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            return moduleMethod.selector == 7 ? lambda47proc(obj) : super.apply1(moduleMethod, obj);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            if (moduleMethod.selector != 7) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }

        public Object lambda47proc(Object obj) {
            ModuleMethod moduleMethod;
            Object obj2;
            Object objSignalRuntimeError;
            Object obj3;
            if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.get$Mnproperty.apply2(scrFIIDII.Lit343, scrFIIDII.Lit60), runtime.get$Mnproperty.apply2(scrFIIDII.Lit344, scrFIIDII.Lit60)), scrFIIDII.Lit345, "=") != Boolean.FALSE) {
                ModuleMethod moduleMethod2 = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
                Object objSignalRuntimeError2 = this.$calls_oi;
                if (objSignalRuntimeError2 instanceof Package) {
                    objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit346), " is not bound in the current context"), "Unbound Variable");
                }
                boolean z = obj instanceof Package;
                runtime.callYailPrimitive(moduleMethod2, LList.list2(objSignalRuntimeError2, runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,long_short_net"), scrFIIDII.Lit347, "list from csv row"), runtime.callComponentMethod(scrFIIDII.Lit74, scrFIIDII.Lit75, LList.list1(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnget$Mnitem, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable") : obj, scrFIIDII.Lit29), scrFIIDII.Lit349, "select list item")), scrFIIDII.Lit350), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), scrFIIDII.Lit351, "dictionary recursive lookup")), scrFIIDII.Lit352, "add items to list");
                ModuleMethod moduleMethod3 = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
                Object objSignalRuntimeError3 = this.$puts_oi;
                if (objSignalRuntimeError3 instanceof Package) {
                    objSignalRuntimeError3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit353), " is not bound in the current context"), "Unbound Variable");
                }
                runtime.callYailPrimitive(moduleMethod3, LList.list2(objSignalRuntimeError3, runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,long_short_net"), scrFIIDII.Lit354, "list from csv row"), runtime.callComponentMethod(scrFIIDII.Lit74, scrFIIDII.Lit75, LList.list1(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnget$Mnitem, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable") : obj, scrFIIDII.Lit29), scrFIIDII.Lit355, "select list item")), scrFIIDII.Lit356), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), scrFIIDII.Lit357, "dictionary recursive lookup")), scrFIIDII.Lit358, "add items to list");
                ModuleMethod moduleMethod4 = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
                Object objSignalRuntimeError4 = this.$fii_oi;
                if (objSignalRuntimeError4 instanceof Package) {
                    objSignalRuntimeError4 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit359), " is not bound in the current context"), "Unbound Variable");
                }
                runtime.callYailPrimitive(moduleMethod4, LList.list2(objSignalRuntimeError4, runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("future,fii,oi"), scrFIIDII.Lit360, "list from csv row"), runtime.callComponentMethod(scrFIIDII.Lit74, scrFIIDII.Lit75, LList.list1(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnget$Mnitem, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable") : obj, scrFIIDII.Lit29), scrFIIDII.Lit361, "select list item")), scrFIIDII.Lit362), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), scrFIIDII.Lit363, "dictionary recursive lookup")), scrFIIDII.Lit364, "add items to list");
                obj3 = "add items to list";
            } else {
                ModuleMethod moduleMethod5 = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
                Object objSignalRuntimeError5 = this.$calls_oi;
                if (objSignalRuntimeError5 instanceof Package) {
                    objSignalRuntimeError5 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit346), " is not bound in the current context"), "Unbound Variable");
                }
                boolean z2 = obj instanceof Package;
                runtime.callYailPrimitive(moduleMethod5, LList.list2(objSignalRuntimeError5, runtime.callYailPrimitive(runtime.format$Mnas$Mndecimal, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("cash,fii,buy_sell_difference"), scrFIIDII.Lit365, "list from csv row"), runtime.callComponentMethod(scrFIIDII.Lit74, scrFIIDII.Lit75, LList.list1(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnget$Mnitem, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable") : obj, scrFIIDII.Lit29), scrFIIDII.Lit366, "select list item")), scrFIIDII.Lit367), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), scrFIIDII.Lit368, "dictionary recursive lookup"), scrFIIDII.Lit31), scrFIIDII.Lit369, "format as decimal")), scrFIIDII.Lit370, "add items to list");
                ModuleMethod moduleMethod6 = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
                Object objSignalRuntimeError6 = this.$puts_oi;
                if (objSignalRuntimeError6 instanceof Package) {
                    objSignalRuntimeError6 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit353), " is not bound in the current context"), "Unbound Variable");
                }
                ModuleMethod moduleMethod7 = runtime.format$Mnas$Mndecimal;
                ModuleMethod moduleMethod8 = runtime.yail$Mndictionary$Mnrecursive$Mnlookup;
                Object objCallYailPrimitive = runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("cash,dii,buy_sell_difference"), scrFIIDII.Lit371, "list from csv row");
                SimpleSymbol simpleSymbol = scrFIIDII.Lit74;
                SimpleSymbol simpleSymbol2 = scrFIIDII.Lit75;
                ModuleMethod moduleMethod9 = runtime.yail$Mnlist$Mnget$Mnitem;
                if (z2) {
                    moduleMethod = moduleMethod6;
                    obj2 = "add items to list";
                    objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable");
                } else {
                    moduleMethod = moduleMethod6;
                    obj2 = "add items to list";
                    objSignalRuntimeError = obj;
                }
                Object obj4 = obj2;
                runtime.callYailPrimitive(moduleMethod, LList.list2(objSignalRuntimeError6, runtime.callYailPrimitive(moduleMethod7, LList.list2(runtime.callYailPrimitive(moduleMethod8, LList.list3(objCallYailPrimitive, runtime.callComponentMethod(simpleSymbol, simpleSymbol2, LList.list1(runtime.callYailPrimitive(moduleMethod9, LList.list2(objSignalRuntimeError, scrFIIDII.Lit29), scrFIIDII.Lit372, "select list item")), scrFIIDII.Lit373), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), scrFIIDII.Lit374, "dictionary recursive lookup"), scrFIIDII.Lit31), scrFIIDII.Lit375, "format as decimal")), scrFIIDII.Lit376, obj4);
                ModuleMethod moduleMethod10 = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
                Object objSignalRuntimeError7 = this.$fii_calls;
                if (objSignalRuntimeError7 instanceof Package) {
                    objSignalRuntimeError7 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit377), " is not bound in the current context"), "Unbound Variable");
                }
                runtime.callYailPrimitive(moduleMethod10, LList.list2(objSignalRuntimeError7, runtime.callYailPrimitive(runtime.format$Mnas$Mndecimal, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,long_short_oi_change_net"), scrFIIDII.Lit378, "list from csv row"), runtime.callComponentMethod(scrFIIDII.Lit74, scrFIIDII.Lit75, LList.list1(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnget$Mnitem, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable") : obj, scrFIIDII.Lit29), scrFIIDII.Lit379, "select list item")), scrFIIDII.Lit380), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), scrFIIDII.Lit381, "dictionary recursive lookup"), scrFIIDII.Lit31), scrFIIDII.Lit382, "format as decimal")), scrFIIDII.Lit383, obj4);
                ModuleMethod moduleMethod11 = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
                Object objSignalRuntimeError8 = this.$fii_puts;
                if (objSignalRuntimeError8 instanceof Package) {
                    objSignalRuntimeError8 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit384), " is not bound in the current context"), "Unbound Variable");
                }
                runtime.callYailPrimitive(moduleMethod11, LList.list2(objSignalRuntimeError8, runtime.callYailPrimitive(runtime.format$Mnas$Mndecimal, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,long_short_oi_change_net"), scrFIIDII.Lit385, "list from csv row"), runtime.callComponentMethod(scrFIIDII.Lit74, scrFIIDII.Lit75, LList.list1(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnget$Mnitem, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable") : obj, scrFIIDII.Lit29), scrFIIDII.Lit386, "select list item")), scrFIIDII.Lit387), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), scrFIIDII.Lit388, "dictionary recursive lookup"), scrFIIDII.Lit31), scrFIIDII.Lit389, "format as decimal")), scrFIIDII.Lit390, obj4);
                ModuleMethod moduleMethod12 = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
                Object objSignalRuntimeError9 = this.$fii_fut;
                if (objSignalRuntimeError9 instanceof Package) {
                    objSignalRuntimeError9 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit391), " is not bound in the current context"), "Unbound Variable");
                }
                runtime.callYailPrimitive(moduleMethod12, LList.list2(objSignalRuntimeError9, runtime.callYailPrimitive(runtime.format$Mnas$Mndecimal, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("future,fii,buy_sell_difference"), scrFIIDII.Lit392, "list from csv row"), runtime.callComponentMethod(scrFIIDII.Lit74, scrFIIDII.Lit75, LList.list1(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnget$Mnitem, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable") : obj, scrFIIDII.Lit29), scrFIIDII.Lit393, "select list item")), scrFIIDII.Lit394), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), scrFIIDII.Lit395, "dictionary recursive lookup"), scrFIIDII.Lit45), scrFIIDII.Lit396, "format as decimal")), scrFIIDII.Lit397, obj4);
                ModuleMethod moduleMethod13 = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
                Object objSignalRuntimeError10 = this.$fii_fut_oi;
                if (objSignalRuntimeError10 instanceof Package) {
                    objSignalRuntimeError10 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit398), " is not bound in the current context"), "Unbound Variable");
                }
                obj3 = obj4;
                runtime.callYailPrimitive(moduleMethod13, LList.list2(objSignalRuntimeError10, runtime.callYailPrimitive(runtime.format$Mnas$Mndecimal, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("future,fii,oi"), scrFIIDII.Lit399, "list from csv row"), runtime.callComponentMethod(scrFIIDII.Lit74, scrFIIDII.Lit75, LList.list1(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnget$Mnitem, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable") : obj, scrFIIDII.Lit29), scrFIIDII.Lit400, "select list item")), scrFIIDII.Lit401), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), scrFIIDII.Lit402, "dictionary recursive lookup"), scrFIIDII.Lit45), scrFIIDII.Lit403, "format as decimal")), scrFIIDII.Lit404, obj3);
            }
            ModuleMethod moduleMethod14 = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
            Object objSignalRuntimeError11 = this.$dates_label;
            if (objSignalRuntimeError11 instanceof Package) {
                objSignalRuntimeError11 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit405), " is not bound in the current context"), "Unbound Variable");
            }
            ModuleMethod moduleMethod15 = runtime.yail$Mnlist$Mnget$Mnitem;
            Object objSignalRuntimeError12 = obj;
            if (objSignalRuntimeError12 instanceof Package) {
                objSignalRuntimeError12 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable");
            }
            return runtime.callYailPrimitive(moduleMethod14, LList.list2(objSignalRuntimeError11, runtime.callYailPrimitive(moduleMethod15, LList.list2(objSignalRuntimeError12, scrFIIDII.Lit31), scrFIIDII.Lit406, "select list item")), scrFIIDII.Lit407, obj3);
        }
    }

    /* compiled from: scrFIIDII.yail */
    public class frame7 extends ModuleBody {
        Object $calls_oi;
        Object $dates_label;
        Object $fii_calls;
        Object $fii_fut;
        Object $fii_fut_oi;
        Object $fii_oi;
        Object $fii_puts;
        Object $puts_oi;
        final ModuleMethod proc$Fn49 = new ModuleMethod(this, 8, scrFIIDII.Lit308, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            return moduleMethod.selector == 8 ? lambda50proc(obj) : super.apply1(moduleMethod, obj);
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

        public Object lambda50proc(Object obj) {
            ModuleMethod moduleMethod;
            Object obj2;
            Object objSignalRuntimeError;
            Object obj3;
            if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.get$Mnproperty.apply2(scrFIIDII.Lit343, scrFIIDII.Lit60), runtime.get$Mnproperty.apply2(scrFIIDII.Lit344, scrFIIDII.Lit60)), scrFIIDII.Lit435, "=") != Boolean.FALSE) {
                ModuleMethod moduleMethod2 = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
                Object objSignalRuntimeError2 = this.$calls_oi;
                if (objSignalRuntimeError2 instanceof Package) {
                    objSignalRuntimeError2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit346), " is not bound in the current context"), "Unbound Variable");
                }
                boolean z = obj instanceof Package;
                runtime.callYailPrimitive(moduleMethod2, LList.list2(objSignalRuntimeError2, runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,long_short_net"), scrFIIDII.Lit436, "list from csv row"), runtime.callComponentMethod(scrFIIDII.Lit74, scrFIIDII.Lit75, LList.list1(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnget$Mnitem, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable") : obj, scrFIIDII.Lit29), scrFIIDII.Lit437, "select list item")), scrFIIDII.Lit438), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), scrFIIDII.Lit439, "dictionary recursive lookup")), scrFIIDII.Lit440, "add items to list");
                ModuleMethod moduleMethod3 = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
                Object objSignalRuntimeError3 = this.$puts_oi;
                if (objSignalRuntimeError3 instanceof Package) {
                    objSignalRuntimeError3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit353), " is not bound in the current context"), "Unbound Variable");
                }
                runtime.callYailPrimitive(moduleMethod3, LList.list2(objSignalRuntimeError3, runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,long_short_net"), scrFIIDII.Lit441, "list from csv row"), runtime.callComponentMethod(scrFIIDII.Lit74, scrFIIDII.Lit75, LList.list1(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnget$Mnitem, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable") : obj, scrFIIDII.Lit29), scrFIIDII.Lit442, "select list item")), scrFIIDII.Lit443), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), scrFIIDII.Lit444, "dictionary recursive lookup")), scrFIIDII.Lit445, "add items to list");
                ModuleMethod moduleMethod4 = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
                Object objSignalRuntimeError4 = this.$fii_oi;
                if (objSignalRuntimeError4 instanceof Package) {
                    objSignalRuntimeError4 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit359), " is not bound in the current context"), "Unbound Variable");
                }
                runtime.callYailPrimitive(moduleMethod4, LList.list2(objSignalRuntimeError4, runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("future,fii,oi"), scrFIIDII.Lit446, "list from csv row"), runtime.callComponentMethod(scrFIIDII.Lit74, scrFIIDII.Lit75, LList.list1(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnget$Mnitem, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable") : obj, scrFIIDII.Lit29), scrFIIDII.Lit447, "select list item")), scrFIIDII.Lit448), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), scrFIIDII.Lit449, "dictionary recursive lookup")), scrFIIDII.Lit450, "add items to list");
                obj3 = "add items to list";
            } else {
                ModuleMethod moduleMethod5 = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
                Object objSignalRuntimeError5 = this.$calls_oi;
                if (objSignalRuntimeError5 instanceof Package) {
                    objSignalRuntimeError5 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit346), " is not bound in the current context"), "Unbound Variable");
                }
                boolean z2 = obj instanceof Package;
                runtime.callYailPrimitive(moduleMethod5, LList.list2(objSignalRuntimeError5, runtime.callYailPrimitive(runtime.format$Mnas$Mndecimal, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("cash,fii,buy_sell_difference"), scrFIIDII.Lit451, "list from csv row"), runtime.callComponentMethod(scrFIIDII.Lit74, scrFIIDII.Lit75, LList.list1(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnget$Mnitem, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable") : obj, scrFIIDII.Lit29), scrFIIDII.Lit452, "select list item")), scrFIIDII.Lit453), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), scrFIIDII.Lit454, "dictionary recursive lookup"), scrFIIDII.Lit31), scrFIIDII.Lit455, "format as decimal")), scrFIIDII.Lit456, "add items to list");
                ModuleMethod moduleMethod6 = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
                Object objSignalRuntimeError6 = this.$puts_oi;
                if (objSignalRuntimeError6 instanceof Package) {
                    objSignalRuntimeError6 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit353), " is not bound in the current context"), "Unbound Variable");
                }
                ModuleMethod moduleMethod7 = runtime.format$Mnas$Mndecimal;
                ModuleMethod moduleMethod8 = runtime.yail$Mndictionary$Mnrecursive$Mnlookup;
                Object objCallYailPrimitive = runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("cash,dii,buy_sell_difference"), scrFIIDII.Lit457, "list from csv row");
                SimpleSymbol simpleSymbol = scrFIIDII.Lit74;
                SimpleSymbol simpleSymbol2 = scrFIIDII.Lit75;
                ModuleMethod moduleMethod9 = runtime.yail$Mnlist$Mnget$Mnitem;
                if (z2) {
                    moduleMethod = moduleMethod6;
                    obj2 = "add items to list";
                    objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable");
                } else {
                    moduleMethod = moduleMethod6;
                    obj2 = "add items to list";
                    objSignalRuntimeError = obj;
                }
                Object obj4 = obj2;
                runtime.callYailPrimitive(moduleMethod, LList.list2(objSignalRuntimeError6, runtime.callYailPrimitive(moduleMethod7, LList.list2(runtime.callYailPrimitive(moduleMethod8, LList.list3(objCallYailPrimitive, runtime.callComponentMethod(simpleSymbol, simpleSymbol2, LList.list1(runtime.callYailPrimitive(moduleMethod9, LList.list2(objSignalRuntimeError, scrFIIDII.Lit29), scrFIIDII.Lit458, "select list item")), scrFIIDII.Lit459), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), scrFIIDII.Lit460, "dictionary recursive lookup"), scrFIIDII.Lit31), scrFIIDII.Lit461, "format as decimal")), scrFIIDII.Lit462, obj4);
                ModuleMethod moduleMethod10 = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
                Object objSignalRuntimeError7 = this.$fii_calls;
                if (objSignalRuntimeError7 instanceof Package) {
                    objSignalRuntimeError7 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit377), " is not bound in the current context"), "Unbound Variable");
                }
                runtime.callYailPrimitive(moduleMethod10, LList.list2(objSignalRuntimeError7, runtime.callYailPrimitive(runtime.format$Mnas$Mndecimal, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,call,long_short_oi_change_net"), scrFIIDII.Lit463, "list from csv row"), runtime.callComponentMethod(scrFIIDII.Lit74, scrFIIDII.Lit75, LList.list1(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnget$Mnitem, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable") : obj, scrFIIDII.Lit29), scrFIIDII.Lit464, "select list item")), scrFIIDII.Lit465), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), scrFIIDII.Lit466, "dictionary recursive lookup"), scrFIIDII.Lit31), scrFIIDII.Lit467, "format as decimal")), scrFIIDII.Lit468, obj4);
                ModuleMethod moduleMethod11 = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
                Object objSignalRuntimeError8 = this.$fii_puts;
                if (objSignalRuntimeError8 instanceof Package) {
                    objSignalRuntimeError8 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit384), " is not bound in the current context"), "Unbound Variable");
                }
                runtime.callYailPrimitive(moduleMethod11, LList.list2(objSignalRuntimeError8, runtime.callYailPrimitive(runtime.format$Mnas$Mndecimal, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("option,fii,put,long_short_oi_change_net"), scrFIIDII.Lit469, "list from csv row"), runtime.callComponentMethod(scrFIIDII.Lit74, scrFIIDII.Lit75, LList.list1(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnget$Mnitem, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable") : obj, scrFIIDII.Lit29), scrFIIDII.Lit470, "select list item")), scrFIIDII.Lit471), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), scrFIIDII.Lit472, "dictionary recursive lookup"), scrFIIDII.Lit31), scrFIIDII.Lit473, "format as decimal")), scrFIIDII.Lit474, obj4);
                ModuleMethod moduleMethod12 = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
                Object objSignalRuntimeError9 = this.$fii_fut;
                if (objSignalRuntimeError9 instanceof Package) {
                    objSignalRuntimeError9 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit391), " is not bound in the current context"), "Unbound Variable");
                }
                runtime.callYailPrimitive(moduleMethod12, LList.list2(objSignalRuntimeError9, runtime.callYailPrimitive(runtime.format$Mnas$Mndecimal, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("future,fii,buy_sell_difference"), scrFIIDII.Lit475, "list from csv row"), runtime.callComponentMethod(scrFIIDII.Lit74, scrFIIDII.Lit75, LList.list1(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnget$Mnitem, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable") : obj, scrFIIDII.Lit29), scrFIIDII.Lit476, "select list item")), scrFIIDII.Lit477), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), scrFIIDII.Lit478, "dictionary recursive lookup"), scrFIIDII.Lit45), scrFIIDII.Lit479, "format as decimal")), scrFIIDII.Lit480, obj4);
                ModuleMethod moduleMethod13 = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
                Object objSignalRuntimeError10 = this.$fii_fut_oi;
                if (objSignalRuntimeError10 instanceof Package) {
                    objSignalRuntimeError10 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit398), " is not bound in the current context"), "Unbound Variable");
                }
                obj3 = obj4;
                runtime.callYailPrimitive(moduleMethod13, LList.list2(objSignalRuntimeError10, runtime.callYailPrimitive(runtime.format$Mnas$Mndecimal, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("future,fii,oi"), scrFIIDII.Lit481, "list from csv row"), runtime.callComponentMethod(scrFIIDII.Lit74, scrFIIDII.Lit75, LList.list1(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnget$Mnitem, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable") : obj, scrFIIDII.Lit29), scrFIIDII.Lit482, "select list item")), scrFIIDII.Lit483), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), scrFIIDII.Lit484, "dictionary recursive lookup"), scrFIIDII.Lit45), scrFIIDII.Lit485, "format as decimal")), scrFIIDII.Lit486, obj3);
            }
            ModuleMethod moduleMethod14 = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
            Object objSignalRuntimeError11 = this.$dates_label;
            if (objSignalRuntimeError11 instanceof Package) {
                objSignalRuntimeError11 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit405), " is not bound in the current context"), "Unbound Variable");
            }
            ModuleMethod moduleMethod15 = runtime.yail$Mnlist$Mnget$Mnitem;
            Object objSignalRuntimeError12 = obj;
            if (objSignalRuntimeError12 instanceof Package) {
                objSignalRuntimeError12 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable");
            }
            return runtime.callYailPrimitive(moduleMethod14, LList.list2(objSignalRuntimeError11, runtime.callYailPrimitive(moduleMethod15, LList.list2(objSignalRuntimeError12, scrFIIDII.Lit31), scrFIIDII.Lit487, "select list item")), scrFIIDII.Lit488, obj3);
        }
    }

    static Object lambda43(Object obj) {
        boolean z = obj instanceof Package;
        if (runtime.callYailPrimitive(Scheme.numGrt, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit44), " is not bound in the current context"), "Unbound Variable") : obj, Lit45), Lit333, ">") == Boolean.FALSE) {
            ModuleMethod moduleMethod = runtime.format$Mnas$Mndecimal;
            if (z) {
                obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit44), " is not bound in the current context"), "Unbound Variable");
            }
            return runtime.callYailPrimitive(moduleMethod, LList.list2(obj, Lit31), Lit336, "format as decimal");
        }
        ModuleMethod moduleMethod2 = strings.string$Mnappend;
        ModuleMethod moduleMethod3 = runtime.format$Mnas$Mndecimal;
        if (z) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit44), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callYailPrimitive(moduleMethod2, LList.list2("+", runtime.callYailPrimitive(moduleMethod3, LList.list2(obj, Lit31), Lit334, "format as decimal")), Lit335, "join");
    }

    static Procedure lambda44() {
        return lambda$Fn44;
    }

    static Object lambda45(Object obj) {
        boolean z = obj instanceof Package;
        if (runtime.callYailPrimitive(Scheme.numGrt, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit44), " is not bound in the current context"), "Unbound Variable") : obj, Lit45), Lit337, ">") == Boolean.FALSE) {
            ModuleMethod moduleMethod = runtime.format$Mnas$Mndecimal;
            if (z) {
                obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit44), " is not bound in the current context"), "Unbound Variable");
            }
            return runtime.callYailPrimitive(moduleMethod, LList.list2(obj, Lit31), Lit340, "format as decimal");
        }
        ModuleMethod moduleMethod2 = strings.string$Mnappend;
        ModuleMethod moduleMethod3 = runtime.format$Mnas$Mndecimal;
        if (z) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit44), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.callYailPrimitive(moduleMethod2, LList.list2("+", runtime.callYailPrimitive(moduleMethod3, LList.list2(obj, Lit31), Lit338, "format as decimal")), Lit339, "join");
    }

    static Object lambda46() throws Throwable {
        frame6 frame6Var = new frame6();
        Object objCallYailPrimitive = runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mntable, LList.list1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit3, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit342, "list from csv table");
        Object objCallYailPrimitive2 = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        Object objCallYailPrimitive3 = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        Object objCallYailPrimitive4 = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        Object objCallYailPrimitive5 = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        Object objCallYailPrimitive6 = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        Object objCallYailPrimitive7 = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        Object objCallYailPrimitive8 = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        frame6Var.$dates_label = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        frame6Var.$fii_fut_oi = objCallYailPrimitive8;
        frame6Var.$fii_fut = objCallYailPrimitive7;
        frame6Var.$fii_puts = objCallYailPrimitive6;
        frame6Var.$fii_calls = objCallYailPrimitive5;
        frame6Var.$fii_oi = objCallYailPrimitive4;
        frame6Var.$puts_oi = objCallYailPrimitive3;
        frame6Var.$calls_oi = objCallYailPrimitive2;
        ModuleMethod moduleMethod = frame6Var.proc$Fn46;
        ModuleMethod moduleMethod2 = frame6Var.proc$Fn46;
        if (objCallYailPrimitive instanceof Package) {
            objCallYailPrimitive = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit408), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.yailForEach(moduleMethod2, objCallYailPrimitive);
        Object objCallYailPrimitive9 = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        Object objCallYailPrimitive10 = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        boolean z = objCallYailPrimitive10 instanceof Package;
        runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit409), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive10, "Label"), Lit410, "add items to list");
        if (runtime.callYailPrimitive(runtime.yail$Mnlist$Mnmember$Qu, LList.list2(runtime.get$Mnproperty.apply2(Lit411, Lit60), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit10, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit412, "is in list?") != Boolean.FALSE) {
            boolean z2 = objCallYailPrimitive9 instanceof Package;
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit49), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive9, "FII Call"), Lit413, "add items to list");
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit49), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive9, "FII Put"), Lit414, "add items to list");
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit409), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive10, frame6Var.$fii_calls instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit377), " is not bound in the current context"), "Unbound Variable") : frame6Var.$fii_calls), Lit415, "add items to list");
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit409), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive10, frame6Var.$fii_puts instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit384), " is not bound in the current context"), "Unbound Variable") : frame6Var.$fii_puts), Lit416, "add items to list");
        }
        if (runtime.callYailPrimitive(runtime.yail$Mnlist$Mnmember$Qu, LList.list2(runtime.get$Mnproperty.apply2(Lit417, Lit60), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit10, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit418, "is in list?") != Boolean.FALSE) {
            boolean z3 = objCallYailPrimitive9 instanceof Package;
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z3 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit49), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive9, "FII Future"), Lit419, "add items to list");
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z3 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit49), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive9, "FII Future OI"), Lit420, "add items to list");
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit409), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive10, frame6Var.$fii_fut instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit391), " is not bound in the current context"), "Unbound Variable") : frame6Var.$fii_fut), Lit421, "add items to list");
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit409), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive10, frame6Var.$fii_fut_oi instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit398), " is not bound in the current context"), "Unbound Variable") : frame6Var.$fii_fut_oi), Lit422, "add items to list");
        }
        if (runtime.callYailPrimitive(runtime.yail$Mnlist$Mnmember$Qu, LList.list2(runtime.get$Mnproperty.apply2(Lit423, Lit60), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit10, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit424, "is in list?") != Boolean.FALSE) {
            boolean z4 = objCallYailPrimitive9 instanceof Package;
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z4 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit49), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive9, "FII Cash"), Lit425, "add items to list");
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z4 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit49), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive9, "DII Cash"), Lit426, "add items to list");
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit409), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive10, frame6Var.$calls_oi instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit346), " is not bound in the current context"), "Unbound Variable") : frame6Var.$calls_oi), Lit427, "add items to list");
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit409), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive10, frame6Var.$puts_oi instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit353), " is not bound in the current context"), "Unbound Variable") : frame6Var.$puts_oi), Lit428, "add items to list");
        }
        ModuleMethod moduleMethod3 = runtime.yail$Mnlist$Mnset$Mnitem$Ex;
        Object objSignalRuntimeError = z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit409), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive10;
        IntNum intNum = Lit31;
        if (objCallYailPrimitive9 instanceof Package) {
            objCallYailPrimitive9 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit49), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.callYailPrimitive(moduleMethod3, LList.list3(objSignalRuntimeError, intNum, objCallYailPrimitive9), Lit429, "replace list item");
        ApplyToArgs applyToArgs = Scheme.applyToArgs;
        Object objLookupGlobalVarInCurrentFormEnvironment = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit430, runtime.$Stthe$Mnnull$Mnvalue$St);
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.get$Mnproperty.apply2(Lit343, Lit60), runtime.get$Mnproperty.apply2(Lit344, Lit60)), Lit431, "=") != Boolean.FALSE) {
            objCallYailPrimitive10 = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list4(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("Put,Call,FII"), Lit432, "list from csv row"), frame6Var.$puts_oi instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit353), " is not bound in the current context"), "Unbound Variable") : frame6Var.$puts_oi, frame6Var.$calls_oi instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit346), " is not bound in the current context"), "Unbound Variable") : frame6Var.$calls_oi, frame6Var.$fii_oi instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit359), " is not bound in the current context"), "Unbound Variable") : frame6Var.$fii_oi), Lit433, "make a list");
        } else if (z) {
            objCallYailPrimitive10 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit409), " is not bound in the current context"), "Unbound Variable");
        }
        return applyToArgs.apply3(objLookupGlobalVarInCurrentFormEnvironment, objCallYailPrimitive10, frame6Var.$dates_label instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit405), " is not bound in the current context"), "Unbound Variable") : frame6Var.$dates_label);
    }

    static Procedure lambda48() {
        return lambda$Fn48;
    }

    static Object lambda49() throws Throwable {
        frame7 frame7Var = new frame7();
        Object objCallYailPrimitive = runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mntable, LList.list1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit3, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit434, "list from csv table");
        Object objCallYailPrimitive2 = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        Object objCallYailPrimitive3 = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        Object objCallYailPrimitive4 = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        Object objCallYailPrimitive5 = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        Object objCallYailPrimitive6 = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        Object objCallYailPrimitive7 = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        Object objCallYailPrimitive8 = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        frame7Var.$dates_label = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        frame7Var.$fii_fut_oi = objCallYailPrimitive8;
        frame7Var.$fii_fut = objCallYailPrimitive7;
        frame7Var.$fii_puts = objCallYailPrimitive6;
        frame7Var.$fii_calls = objCallYailPrimitive5;
        frame7Var.$fii_oi = objCallYailPrimitive4;
        frame7Var.$puts_oi = objCallYailPrimitive3;
        frame7Var.$calls_oi = objCallYailPrimitive2;
        ModuleMethod moduleMethod = frame7Var.proc$Fn49;
        ModuleMethod moduleMethod2 = frame7Var.proc$Fn49;
        if (objCallYailPrimitive instanceof Package) {
            objCallYailPrimitive = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit408), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.yailForEach(moduleMethod2, objCallYailPrimitive);
        Object objCallYailPrimitive9 = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        Object objCallYailPrimitive10 = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        boolean z = objCallYailPrimitive10 instanceof Package;
        runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit409), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive10, "Label"), Lit489, "add items to list");
        if (runtime.callYailPrimitive(runtime.yail$Mnlist$Mnmember$Qu, LList.list2(runtime.get$Mnproperty.apply2(Lit411, Lit60), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit10, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit490, "is in list?") != Boolean.FALSE) {
            boolean z2 = objCallYailPrimitive9 instanceof Package;
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit49), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive9, "FII Call"), Lit491, "add items to list");
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z2 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit49), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive9, "FII Put"), Lit492, "add items to list");
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit409), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive10, frame7Var.$fii_calls instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit377), " is not bound in the current context"), "Unbound Variable") : frame7Var.$fii_calls), Lit493, "add items to list");
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit409), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive10, frame7Var.$fii_puts instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit384), " is not bound in the current context"), "Unbound Variable") : frame7Var.$fii_puts), Lit494, "add items to list");
        }
        if (runtime.callYailPrimitive(runtime.yail$Mnlist$Mnmember$Qu, LList.list2(runtime.get$Mnproperty.apply2(Lit417, Lit60), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit10, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit495, "is in list?") != Boolean.FALSE) {
            boolean z3 = objCallYailPrimitive9 instanceof Package;
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z3 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit49), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive9, "FII Future"), Lit496, "add items to list");
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z3 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit49), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive9, "FII Future OI"), Lit497, "add items to list");
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit409), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive10, frame7Var.$fii_fut instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit391), " is not bound in the current context"), "Unbound Variable") : frame7Var.$fii_fut), Lit498, "add items to list");
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit409), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive10, frame7Var.$fii_fut_oi instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit398), " is not bound in the current context"), "Unbound Variable") : frame7Var.$fii_fut_oi), Lit499, "add items to list");
        }
        if (runtime.callYailPrimitive(runtime.yail$Mnlist$Mnmember$Qu, LList.list2(runtime.get$Mnproperty.apply2(Lit423, Lit60), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit10, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit500, "is in list?") != Boolean.FALSE) {
            boolean z4 = objCallYailPrimitive9 instanceof Package;
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z4 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit49), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive9, "FII Cash"), Lit501, "add items to list");
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z4 ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit49), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive9, "DII Cash"), Lit502, "add items to list");
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit409), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive10, frame7Var.$calls_oi instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit346), " is not bound in the current context"), "Unbound Variable") : frame7Var.$calls_oi), Lit503, "add items to list");
            runtime.callYailPrimitive(runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit409), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive10, frame7Var.$puts_oi instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit353), " is not bound in the current context"), "Unbound Variable") : frame7Var.$puts_oi), Lit504, "add items to list");
        }
        ModuleMethod moduleMethod3 = runtime.yail$Mnlist$Mnset$Mnitem$Ex;
        Object objSignalRuntimeError = z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit409), " is not bound in the current context"), "Unbound Variable") : objCallYailPrimitive10;
        IntNum intNum = Lit31;
        if (objCallYailPrimitive9 instanceof Package) {
            objCallYailPrimitive9 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit49), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.callYailPrimitive(moduleMethod3, LList.list3(objSignalRuntimeError, intNum, objCallYailPrimitive9), Lit505, "replace list item");
        ApplyToArgs applyToArgs = Scheme.applyToArgs;
        Object objLookupGlobalVarInCurrentFormEnvironment = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit430, runtime.$Stthe$Mnnull$Mnvalue$St);
        if (runtime.callYailPrimitive(runtime.yail$Mnequal$Qu, LList.list2(runtime.get$Mnproperty.apply2(Lit343, Lit60), runtime.get$Mnproperty.apply2(Lit344, Lit60)), Lit506, "=") != Boolean.FALSE) {
            objCallYailPrimitive10 = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list4(runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("Put,Call,FII"), Lit507, "list from csv row"), frame7Var.$puts_oi instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit353), " is not bound in the current context"), "Unbound Variable") : frame7Var.$puts_oi, frame7Var.$calls_oi instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit346), " is not bound in the current context"), "Unbound Variable") : frame7Var.$calls_oi, frame7Var.$fii_oi instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit359), " is not bound in the current context"), "Unbound Variable") : frame7Var.$fii_oi), Lit508, "make a list");
        } else if (z) {
            objCallYailPrimitive10 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit409), " is not bound in the current context"), "Unbound Variable");
        }
        return applyToArgs.apply3(objLookupGlobalVarInCurrentFormEnvironment, objCallYailPrimitive10, frame7Var.$dates_label instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit405), " is not bound in the current context"), "Unbound Variable") : frame7Var.$dates_label);
    }

    static Object lambda51(Object obj, Object obj2) throws Throwable {
        runtime.addGlobalVarToCurrentFormEnvironment(Lit7, "horizontalBar");
        runtime.addGlobalVarToCurrentFormEnvironment(Lit6, "");
        SimpleSymbol simpleSymbol = Lit14;
        if (obj2 instanceof Package) {
            obj2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit509), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, obj2);
        SimpleSymbol simpleSymbol2 = Lit8;
        if (obj instanceof Package) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit510), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol2, obj);
        runtime.callComponentMethod(Lit511, Lit512, LList.list2(runtime.lookupInCurrentFormEnvironment(Lit513), Lit31), Lit514);
        runtime.callComponentMethod(Lit511, Lit515, LList.list1(Lit31), Lit516);
        return runtime.callComponentMethod(Lit511, Lit517, LList.list1(Scheme.applyToArgs.apply4(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit315, runtime.$Stthe$Mnnull$Mnvalue$St), "<!DOCTYPE html PUBLIC \"-//W3C//DTD XHTML 1.0 Transitional//EN\" \"http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd\"> <html xmlns=\"http://www.w3.org/1999/xhtml\">  <head>   <title> new document </title>   <meta name=\"generator\" content=\"editplus\" />   <meta name=\"author\" content=\"\" />   <meta name=\"keywords\" content=\"\" />   <meta name=\"description\" content=\"\" />   <meta content=\"width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=0;\" name=\"viewport\" />   <script src=\"https://cdnjs.cloudflare.com/ajax/libs/Chart.js/2.7.2/Chart.bundle.js\"></script>  </head>   <body style=\"background-color:{BGCLR};\">  <div class=\"center\" align='center'>   <canvas id=\"myChart\" height=\"500\" ></canvas>   </div>   <div id=div1></div> <script>    window.onload=function(){  \tvar obj='{data}'; \tobj=obj.split(\"&&\");  \t \tvar type = obj[0]; \tvar title = obj[1]; \tvar labels = obj[2].split(\"||\"); \tvar set = obj[3].split(\"||\"); \tvar sublabels=set[0].split(\"##\");  \tvar data=[]; \tfor (i=1;i<set.length;i++ ){ \t\tdata.push(set[i].split(\"##\")); \t} \t   \tvar bgcolor=[ \t\t\t\t\t\t\"rgba(221,75,57 ,1)\", \t\t\t\t\t\t\"rgba(0,132,255 ,1)\", \t\t\t\t\t\t\"rgba(245,125,0 ,1)\", \t\t\t\t\t\t\"rgba(65,0,147 ,1)\", \t\t\t\t\t\t\"rgba(9,184,62 ,1)\", \t\t\t\t\t\t\"rgba(249,72,119 ,1)\", \t\t\t\t\t\t\"rgba(255,252,0 ,1)\", \t\t\t\t\t\t\"rgba(0,195,0 ,1)\", \t\t\t\t\t\t\"rgba(0,175,240 ,1)\", \t\t\t\t\t\t\"rgba(185,43,39 ,1)\", \t\t\t\t\t\t\"rgba(2,184,117 ,1)\", \t\t\t\t\t\t\"rgba(255,0,132 ,1)\"]; \t    \tvar ctx = document.getElementById(\"myChart\");  \tif (type==\"bar\" || type==\"horizontalBar\")\t{\t\t  \t\t \t\tvar datasets=[]; \t\tfor (i=0;i<data.length ;i++ ) \t\t{ \t\t\t\tvar sets={}; \t\t\t\tsets[\"label\"]=sublabels[i]; \t\t\t\tsets[\"data\"]=data[i]; \t\t\t\tsets[\"backgroundColor\"]=bgcolor[i]; \t\t\t\tdatasets.push(sets); \t\t}  \t\tvar myChart = new Chart(ctx, { \t\t\ttype: type, \t\t\tdata: { \t\t\t\tlabels: labels, \t\t\t\tdatasets: datasets, \t\t\t}, \t\t\toptions: { \t\t\t\tscales: {             xAxes: [{                 ticks: {                   beginAtZero: true                 }             }],             yAxes: [{                stacked: false             }]         }\t \t\t\t} \t\t}); \t}\t  \telse if (type==\"stackedBar\")\t{\t\t  \t\t \t\tvar datasets=[]; \t\tfor (i=0;i<data.length ;i++ ) \t\t{ \t\t\t\tvar sets={}; \t\t\t\tsets[\"label\"]=sublabels[i]; \t\t\t\tsets[\"data\"]=data[i]; \t\t\t\tsets[\"backgroundColor\"]=bgcolor[i]; \t\t\t\tdatasets.push(sets); \t\t}   \t\tvar myChart = new Chart(ctx, { \t\t\ttype: \"bar\", \t\t\tdata: { \t\t\t\tlabels: labels, \t\t\t\tdatasets: datasets, \t\t\t}, \t\t\toptions: { \t\t\t\tresponsive: true, \t\t\t\ttitle: { \t\t\t\t\tdisplay: true, \t\t\t\t\ttext: title, \t\t\t\t},\t \t\t\t\tscales: { \t\t\t\t\t\txAxes: [{ \t\t\t\t\t\t\tstacked: true, \t\t\t\t\t\t}], \t\t\t\t\t\tyAxes: [{ \t\t\t\t\t\t\tstacked: true \t\t\t\t\t\t}] \t\t\t\t\t} \t\t\t} \t\t}); \t}\t \t \telse if (type==\"pie\" || type==\"doughnut\" || type==\"polarArea\")\t{ \t\tvar myChart = new Chart(ctx, { \t\t\ttype: type, \t\t\tdata: { \t\t\t\tlabels: labels, \t\t\t\tdatasets: [{ \t\t\t\t\tlabel: sublabels[0], \t\t\t\t\tdata: data[0], \t\t\t\t\tbackgroundColor:bgcolor,  \t\t\t\t}] \t\t\t}, \t\t\toptions: { \t\t\t\ttitle: { \t\t\t\t\tdisplay: true, \t\t\t\t\ttext: title, \t\t\t\t},\t \t\t\t\t \t\t\t} \t\t}); \t}  \telse if (type==\"line\") \t{ \t\tvar datasets=[]; \t\tfor (i=0;i<data.length ;i++ ) \t\t{ \t\t\t\tvar sets={}; \t\t\t\tsets[\"label\"]=sublabels[i]; \t\t\t\tsets[\"data\"]=data[i]; \t\t\t\tsets[\"backgroundColor\"]=bgcolor[i]; \t\t\t\tsets[\"borderColor\"]=bgcolor[i]; \t\t\t\tsets[\"lineTension\"]=0.1; \t\t\t\tsets[\"fill\"]=false; \t\t\t\tdatasets.push(sets); \t\t}    \t\tvar myChart = new Chart(ctx,{ \t\t\ttype: type, \t\t\tdata:{ \t\t\t\tlabels:labels, \t\t\t\tdatasets:datasets, \t\t\t}, \t\t\toptions: { \t\t\t\ttitle: { \t\t\t\t\tdisplay: true, \t\t\t\t\ttext: title, \t\t\t\t},\t \t\t\t} \t\t\t \t\t}); \t} \telse if (type==\"radar\") \t{ \t\tvar datasets=[]; \t\tfor (i=0;i<data.length ;i++ ) \t\t{ \t\t\t\tvar sets={}; \t\t\t\tsets[\"label\"]=sublabels[i]; \t\t\t\tsets[\"data\"]=data[i]; \t\t\t\tsets[\"backgroundColor\"]=bgcolor[i]; \t\t\t\tsets[\"borderColor\"]=bgcolor[i]; \t\t\t\tsets[\"lineTension\"]=0.1; \t\t\t\tsets[\"fill\"]=false; \t\t\t\tdatasets.push(sets); \t\t} \t\tvar myChart = new Chart(ctx,{ \t\t\ttype: type, \t\t\tdata:{ \t\t\t\tlabels:labels, \t\t\t\tdatasets:datasets, \t\t\t}, \t\t\toptions: { \t\t\t\tmaintainAspectRatio: true, \t\t\t\tspanGaps: false, \t\t\t\telements: { \t\t\t\t\tline: { \t\t\t\t\t\ttension: 0.000001 \t\t\t\t\t} \t\t\t\t}, \t\t\t\ttitle: { \t\t\t\t\tdisplay: true, \t\t\t\t\ttext: title, \t\t\t\t}, \t\t\t\t \t\t\t} \t\t\t \t\t}); \t} \telse if (type==\"polarArea\") \t{ \t\tvar datasets=[]; \t\tfor (i=0;i<data.length ;i++ ) \t\t{ \t\t\t\tvar sets={}; \t\t\t\tsets[\"label\"]=sublabels[i]; \t\t\t\tsets[\"data\"]=data[i]; \t\t\t\tsets[\"backgroundColor\"]=bgcolor[i]; \t\t\t\tsets[\"borderColor\"]=bgcolor[i]; \t\t\t\tsets[\"lineTension\"]=0.1; \t\t\t\tsets[\"fill\"]=1; \t\t\t\tdatasets.push(sets); \t\t} \t\tvar myChart = new Chart(ctx,{ \t\t\ttype: type, \t\t\tdata:{ \t\t\t\tlabels:labels, \t\t\t\tdatasets:datasets, \t\t\t}, \t\t\toptions: { \t\t\t\tmaintainAspectRatio: true, \t\t\t\tspanGaps: false, \t\t\t\telements: { \t\t\t\t\tline: { \t\t\t\t\t\ttension: 0.000001 \t\t\t\t\t} \t\t\t\t}, \t\t\t\ttitle: { \t\t\t\t\tdisplay: true, \t\t\t\t\ttext: title, \t\t\t\t}, \t\t\t\t \t\t\t} \t\t\t \t\t}); \t}      }     </script>  </body> </html>", runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("{BGCLR},{data}"), Lit518, "list from csv row"), runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list2(runtime.callComponentMethod(Lit519, Lit520, LList.list2("WVBG", "white"), Lit521), Scheme.applyToArgs.applyN(new Object[]{runtime.lookupGlobalVarInCurrentFormEnvironment(Lit295, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit7, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit6, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit14, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit8, runtime.$Stthe$Mnnull$Mnvalue$St)})), Lit522, "make a list"))), Lit523);
    }

    static Procedure lambda52() {
        return lambda$Fn52;
    }

    static Object lambda53(Object obj, Object obj2) throws Throwable {
        runtime.addGlobalVarToCurrentFormEnvironment(Lit7, "horizontalBar");
        runtime.addGlobalVarToCurrentFormEnvironment(Lit6, "");
        SimpleSymbol simpleSymbol = Lit14;
        if (obj2 instanceof Package) {
            obj2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit509), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, obj2);
        SimpleSymbol simpleSymbol2 = Lit8;
        if (obj instanceof Package) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit510), " is not bound in the current context"), "Unbound Variable");
        }
        runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol2, obj);
        runtime.callComponentMethod(Lit511, Lit512, LList.list2(runtime.lookupInCurrentFormEnvironment(Lit513), Lit31), Lit524);
        runtime.callComponentMethod(Lit511, Lit515, LList.list1(Lit31), Lit525);
        return runtime.callComponentMethod(Lit511, Lit517, LList.list1(Scheme.applyToArgs.apply4(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit315, runtime.$Stthe$Mnnull$Mnvalue$St), "<!DOCTYPE html PUBLIC \"-//W3C//DTD XHTML 1.0 Transitional//EN\" \"http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd\"> <html xmlns=\"http://www.w3.org/1999/xhtml\">  <head>   <title> new document </title>   <meta name=\"generator\" content=\"editplus\" />   <meta name=\"author\" content=\"\" />   <meta name=\"keywords\" content=\"\" />   <meta name=\"description\" content=\"\" />   <meta content=\"width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=0;\" name=\"viewport\" />   <script src=\"https://cdnjs.cloudflare.com/ajax/libs/Chart.js/2.7.2/Chart.bundle.js\"></script>  </head>   <body style=\"background-color:{BGCLR};\">  <div class=\"center\" align='center'>   <canvas id=\"myChart\" height=\"500\" ></canvas>   </div>   <div id=div1></div> <script>    window.onload=function(){  \tvar obj='{data}'; \tobj=obj.split(\"&&\");  \t \tvar type = obj[0]; \tvar title = obj[1]; \tvar labels = obj[2].split(\"||\"); \tvar set = obj[3].split(\"||\"); \tvar sublabels=set[0].split(\"##\");  \tvar data=[]; \tfor (i=1;i<set.length;i++ ){ \t\tdata.push(set[i].split(\"##\")); \t} \t   \tvar bgcolor=[ \t\t\t\t\t\t\"rgba(221,75,57 ,1)\", \t\t\t\t\t\t\"rgba(0,132,255 ,1)\", \t\t\t\t\t\t\"rgba(245,125,0 ,1)\", \t\t\t\t\t\t\"rgba(65,0,147 ,1)\", \t\t\t\t\t\t\"rgba(9,184,62 ,1)\", \t\t\t\t\t\t\"rgba(249,72,119 ,1)\", \t\t\t\t\t\t\"rgba(255,252,0 ,1)\", \t\t\t\t\t\t\"rgba(0,195,0 ,1)\", \t\t\t\t\t\t\"rgba(0,175,240 ,1)\", \t\t\t\t\t\t\"rgba(185,43,39 ,1)\", \t\t\t\t\t\t\"rgba(2,184,117 ,1)\", \t\t\t\t\t\t\"rgba(255,0,132 ,1)\"]; \t    \tvar ctx = document.getElementById(\"myChart\");  \tif (type==\"bar\" || type==\"horizontalBar\")\t{\t\t  \t\t \t\tvar datasets=[]; \t\tfor (i=0;i<data.length ;i++ ) \t\t{ \t\t\t\tvar sets={}; \t\t\t\tsets[\"label\"]=sublabels[i]; \t\t\t\tsets[\"data\"]=data[i]; \t\t\t\tsets[\"backgroundColor\"]=bgcolor[i]; \t\t\t\tdatasets.push(sets); \t\t}  \t\tvar myChart = new Chart(ctx, { \t\t\ttype: type, \t\t\tdata: { \t\t\t\tlabels: labels, \t\t\t\tdatasets: datasets, \t\t\t}, \t\t\toptions: { \t\t\t\tscales: {             xAxes: [{                 ticks: {                   beginAtZero: true                 }             }],             yAxes: [{                stacked: false             }]         }\t \t\t\t} \t\t}); \t}\t  \telse if (type==\"stackedBar\")\t{\t\t  \t\t \t\tvar datasets=[]; \t\tfor (i=0;i<data.length ;i++ ) \t\t{ \t\t\t\tvar sets={}; \t\t\t\tsets[\"label\"]=sublabels[i]; \t\t\t\tsets[\"data\"]=data[i]; \t\t\t\tsets[\"backgroundColor\"]=bgcolor[i]; \t\t\t\tdatasets.push(sets); \t\t}   \t\tvar myChart = new Chart(ctx, { \t\t\ttype: \"bar\", \t\t\tdata: { \t\t\t\tlabels: labels, \t\t\t\tdatasets: datasets, \t\t\t}, \t\t\toptions: { \t\t\t\tresponsive: true, \t\t\t\ttitle: { \t\t\t\t\tdisplay: true, \t\t\t\t\ttext: title, \t\t\t\t},\t \t\t\t\tscales: { \t\t\t\t\t\txAxes: [{ \t\t\t\t\t\t\tstacked: true, \t\t\t\t\t\t}], \t\t\t\t\t\tyAxes: [{ \t\t\t\t\t\t\tstacked: true \t\t\t\t\t\t}] \t\t\t\t\t} \t\t\t} \t\t}); \t}\t \t \telse if (type==\"pie\" || type==\"doughnut\" || type==\"polarArea\")\t{ \t\tvar myChart = new Chart(ctx, { \t\t\ttype: type, \t\t\tdata: { \t\t\t\tlabels: labels, \t\t\t\tdatasets: [{ \t\t\t\t\tlabel: sublabels[0], \t\t\t\t\tdata: data[0], \t\t\t\t\tbackgroundColor:bgcolor,  \t\t\t\t}] \t\t\t}, \t\t\toptions: { \t\t\t\ttitle: { \t\t\t\t\tdisplay: true, \t\t\t\t\ttext: title, \t\t\t\t},\t \t\t\t\t \t\t\t} \t\t}); \t}  \telse if (type==\"line\") \t{ \t\tvar datasets=[]; \t\tfor (i=0;i<data.length ;i++ ) \t\t{ \t\t\t\tvar sets={}; \t\t\t\tsets[\"label\"]=sublabels[i]; \t\t\t\tsets[\"data\"]=data[i]; \t\t\t\tsets[\"backgroundColor\"]=bgcolor[i]; \t\t\t\tsets[\"borderColor\"]=bgcolor[i]; \t\t\t\tsets[\"lineTension\"]=0.1; \t\t\t\tsets[\"fill\"]=false; \t\t\t\tdatasets.push(sets); \t\t}    \t\tvar myChart = new Chart(ctx,{ \t\t\ttype: type, \t\t\tdata:{ \t\t\t\tlabels:labels, \t\t\t\tdatasets:datasets, \t\t\t}, \t\t\toptions: { \t\t\t\ttitle: { \t\t\t\t\tdisplay: true, \t\t\t\t\ttext: title, \t\t\t\t},\t \t\t\t} \t\t\t \t\t}); \t} \telse if (type==\"radar\") \t{ \t\tvar datasets=[]; \t\tfor (i=0;i<data.length ;i++ ) \t\t{ \t\t\t\tvar sets={}; \t\t\t\tsets[\"label\"]=sublabels[i]; \t\t\t\tsets[\"data\"]=data[i]; \t\t\t\tsets[\"backgroundColor\"]=bgcolor[i]; \t\t\t\tsets[\"borderColor\"]=bgcolor[i]; \t\t\t\tsets[\"lineTension\"]=0.1; \t\t\t\tsets[\"fill\"]=false; \t\t\t\tdatasets.push(sets); \t\t} \t\tvar myChart = new Chart(ctx,{ \t\t\ttype: type, \t\t\tdata:{ \t\t\t\tlabels:labels, \t\t\t\tdatasets:datasets, \t\t\t}, \t\t\toptions: { \t\t\t\tmaintainAspectRatio: true, \t\t\t\tspanGaps: false, \t\t\t\telements: { \t\t\t\t\tline: { \t\t\t\t\t\ttension: 0.000001 \t\t\t\t\t} \t\t\t\t}, \t\t\t\ttitle: { \t\t\t\t\tdisplay: true, \t\t\t\t\ttext: title, \t\t\t\t}, \t\t\t\t \t\t\t} \t\t\t \t\t}); \t} \telse if (type==\"polarArea\") \t{ \t\tvar datasets=[]; \t\tfor (i=0;i<data.length ;i++ ) \t\t{ \t\t\t\tvar sets={}; \t\t\t\tsets[\"label\"]=sublabels[i]; \t\t\t\tsets[\"data\"]=data[i]; \t\t\t\tsets[\"backgroundColor\"]=bgcolor[i]; \t\t\t\tsets[\"borderColor\"]=bgcolor[i]; \t\t\t\tsets[\"lineTension\"]=0.1; \t\t\t\tsets[\"fill\"]=1; \t\t\t\tdatasets.push(sets); \t\t} \t\tvar myChart = new Chart(ctx,{ \t\t\ttype: type, \t\t\tdata:{ \t\t\t\tlabels:labels, \t\t\t\tdatasets:datasets, \t\t\t}, \t\t\toptions: { \t\t\t\tmaintainAspectRatio: true, \t\t\t\tspanGaps: false, \t\t\t\telements: { \t\t\t\t\tline: { \t\t\t\t\t\ttension: 0.000001 \t\t\t\t\t} \t\t\t\t}, \t\t\t\ttitle: { \t\t\t\t\tdisplay: true, \t\t\t\t\ttext: title, \t\t\t\t}, \t\t\t\t \t\t\t} \t\t\t \t\t}); \t}      }     </script>  </body> </html>", runtime.callYailPrimitive(runtime.yail$Mnlist$Mnfrom$Mncsv$Mnrow, LList.list1("{BGCLR},{data}"), Lit526, "list from csv row"), runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list2(runtime.callComponentMethod(Lit519, Lit520, LList.list2("WVBG", "white"), Lit527), Scheme.applyToArgs.applyN(new Object[]{runtime.lookupGlobalVarInCurrentFormEnvironment(Lit295, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit7, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit6, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit14, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit8, runtime.$Stthe$Mnnull$Mnvalue$St)})), Lit528, "make a list"))), Lit529);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x042d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static java.lang.Object lambda54(java.lang.Object r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1072
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niotron.tmk_june.vt118.scrFIIDII.lambda54(java.lang.Object):java.lang.Object");
    }

    static Procedure lambda55() {
        return lambda$Fn55;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x042d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static java.lang.Object lambda56(java.lang.Object r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1072
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niotron.tmk_june.vt118.scrFIIDII.lambda56(java.lang.Object):java.lang.Object");
    }

    static Object lambda57() throws Throwable {
        runtime.setAndCoerceProperty$Ex(Lit0, Lit51, runtime.callComponentMethod(Lit519, Lit520, LList.list2("Level1BG", Lit23), Lit614), Lit36);
        runtime.setAndCoerceProperty$Ex(Lit615, Lit51, runtime.callComponentMethod(Lit519, Lit520, LList.list2("Level2BG", Lit23), Lit616), Lit36);
        runtime.setAndCoerceProperty$Ex(Lit70, Lit56, runtime.callComponentMethod(Lit519, Lit520, LList.list2("LightText", Lit617), Lit618), Lit36);
        runtime.setAndCoerceProperty$Ex(Lit619, Lit51, runtime.callComponentMethod(Lit519, Lit520, LList.list2("Level4BG", Lit23), Lit620), Lit36);
        runtime.setAndCoerceProperty$Ex(Lit621, Lit51, runtime.callComponentMethod(Lit519, Lit520, LList.list2("Level3BG", Lit23), Lit622), Lit36);
        runtime.setAndCoerceProperty$Ex(Lit411, Lit56, runtime.callComponentMethod(Lit519, Lit520, LList.list2("LightText", Lit623), Lit624), Lit36);
        runtime.setAndCoerceProperty$Ex(Lit417, Lit56, runtime.callComponentMethod(Lit519, Lit520, LList.list2("LightText", Lit625), Lit626), Lit36);
        runtime.setAndCoerceProperty$Ex(Lit423, Lit56, runtime.callComponentMethod(Lit519, Lit520, LList.list2("LightText", Lit627), Lit628), Lit36);
        ModuleMethod moduleMethod = proc$Fn57;
        ModuleMethod moduleMethod2 = runtime.make$Mnyail$Mnlist;
        Pair pairList1 = LList.list1(runtime.lookupInCurrentFormEnvironment(Lit631));
        LList.chain1(LList.chain4(LList.chain4(pairList1, runtime.lookupInCurrentFormEnvironment(Lit632), runtime.lookupInCurrentFormEnvironment(Lit633), runtime.lookupInCurrentFormEnvironment(Lit634), runtime.lookupInCurrentFormEnvironment(Lit635)), runtime.lookupInCurrentFormEnvironment(Lit636), runtime.lookupInCurrentFormEnvironment(Lit637), runtime.lookupInCurrentFormEnvironment(Lit615), runtime.lookupInCurrentFormEnvironment(Lit638)), runtime.lookupInCurrentFormEnvironment(Lit639));
        runtime.yailForEach(moduleMethod, runtime.callYailPrimitive(moduleMethod2, pairList1, Lit640, "make a list"));
        ModuleMethod moduleMethod3 = proc$Fn58;
        ModuleMethod moduleMethod4 = runtime.make$Mnyail$Mnlist;
        Pair pairList12 = LList.list1(runtime.lookupInCurrentFormEnvironment(Lit643));
        LList.chain4(LList.chain4(LList.chain4(LList.chain4(LList.chain4(pairList12, runtime.lookupInCurrentFormEnvironment(Lit644), runtime.lookupInCurrentFormEnvironment(Lit645), runtime.lookupInCurrentFormEnvironment(Lit646), runtime.lookupInCurrentFormEnvironment(Lit164)), runtime.lookupInCurrentFormEnvironment(Lit647), runtime.lookupInCurrentFormEnvironment(Lit133), runtime.lookupInCurrentFormEnvironment(Lit648), runtime.lookupInCurrentFormEnvironment(Lit649)), runtime.lookupInCurrentFormEnvironment(Lit139), runtime.lookupInCurrentFormEnvironment(Lit125), runtime.lookupInCurrentFormEnvironment(Lit650), runtime.lookupInCurrentFormEnvironment(Lit651)), runtime.lookupInCurrentFormEnvironment(Lit93), runtime.lookupInCurrentFormEnvironment(Lit652), runtime.lookupInCurrentFormEnvironment(Lit653), runtime.lookupInCurrentFormEnvironment(Lit113)), runtime.lookupInCurrentFormEnvironment(Lit84), runtime.lookupInCurrentFormEnvironment(Lit89), runtime.lookupInCurrentFormEnvironment(Lit105), runtime.lookupInCurrentFormEnvironment(Lit109));
        return runtime.yailForEach(moduleMethod3, runtime.callYailPrimitive(moduleMethod4, pairList12, Lit654, "make a list"));
    }

    public static Object lambda58proc(Object obj) {
        if (obj instanceof Package) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit348), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.setAndCoercePropertyAndCheck$Ex(obj, Lit629, Lit51, runtime.callComponentMethod(Lit519, Lit520, LList.list2("Level2BG", Lit23), Lit630), Lit36);
    }

    public static Object lambda59proc(Object obj) {
        if (obj instanceof Package) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit348), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.setAndCoercePropertyAndCheck$Ex(obj, Lit50, Lit56, runtime.callComponentMethod(Lit519, Lit520, LList.list2("LightText", Lit641), Lit642), Lit36);
    }

    static Procedure lambda60() {
        return lambda$Fn60;
    }

    static Object lambda61() throws Throwable {
        runtime.setAndCoerceProperty$Ex(Lit0, Lit51, runtime.callComponentMethod(Lit519, Lit520, LList.list2("Level1BG", Lit23), Lit655), Lit36);
        runtime.setAndCoerceProperty$Ex(Lit615, Lit51, runtime.callComponentMethod(Lit519, Lit520, LList.list2("Level2BG", Lit23), Lit656), Lit36);
        runtime.setAndCoerceProperty$Ex(Lit70, Lit56, runtime.callComponentMethod(Lit519, Lit520, LList.list2("LightText", Lit617), Lit657), Lit36);
        runtime.setAndCoerceProperty$Ex(Lit619, Lit51, runtime.callComponentMethod(Lit519, Lit520, LList.list2("Level4BG", Lit23), Lit658), Lit36);
        runtime.setAndCoerceProperty$Ex(Lit621, Lit51, runtime.callComponentMethod(Lit519, Lit520, LList.list2("Level3BG", Lit23), Lit659), Lit36);
        runtime.setAndCoerceProperty$Ex(Lit411, Lit56, runtime.callComponentMethod(Lit519, Lit520, LList.list2("LightText", Lit623), Lit660), Lit36);
        runtime.setAndCoerceProperty$Ex(Lit417, Lit56, runtime.callComponentMethod(Lit519, Lit520, LList.list2("LightText", Lit625), Lit661), Lit36);
        runtime.setAndCoerceProperty$Ex(Lit423, Lit56, runtime.callComponentMethod(Lit519, Lit520, LList.list2("LightText", Lit627), Lit662), Lit36);
        ModuleMethod moduleMethod = proc$Fn61;
        ModuleMethod moduleMethod2 = runtime.make$Mnyail$Mnlist;
        Pair pairList1 = LList.list1(runtime.lookupInCurrentFormEnvironment(Lit631));
        LList.chain1(LList.chain4(LList.chain4(pairList1, runtime.lookupInCurrentFormEnvironment(Lit632), runtime.lookupInCurrentFormEnvironment(Lit633), runtime.lookupInCurrentFormEnvironment(Lit634), runtime.lookupInCurrentFormEnvironment(Lit635)), runtime.lookupInCurrentFormEnvironment(Lit636), runtime.lookupInCurrentFormEnvironment(Lit637), runtime.lookupInCurrentFormEnvironment(Lit615), runtime.lookupInCurrentFormEnvironment(Lit638)), runtime.lookupInCurrentFormEnvironment(Lit639));
        runtime.yailForEach(moduleMethod, runtime.callYailPrimitive(moduleMethod2, pairList1, Lit664, "make a list"));
        ModuleMethod moduleMethod3 = proc$Fn62;
        ModuleMethod moduleMethod4 = runtime.make$Mnyail$Mnlist;
        Pair pairList12 = LList.list1(runtime.lookupInCurrentFormEnvironment(Lit643));
        LList.chain4(LList.chain4(LList.chain4(LList.chain4(LList.chain4(pairList12, runtime.lookupInCurrentFormEnvironment(Lit644), runtime.lookupInCurrentFormEnvironment(Lit645), runtime.lookupInCurrentFormEnvironment(Lit646), runtime.lookupInCurrentFormEnvironment(Lit164)), runtime.lookupInCurrentFormEnvironment(Lit647), runtime.lookupInCurrentFormEnvironment(Lit133), runtime.lookupInCurrentFormEnvironment(Lit648), runtime.lookupInCurrentFormEnvironment(Lit649)), runtime.lookupInCurrentFormEnvironment(Lit139), runtime.lookupInCurrentFormEnvironment(Lit125), runtime.lookupInCurrentFormEnvironment(Lit650), runtime.lookupInCurrentFormEnvironment(Lit651)), runtime.lookupInCurrentFormEnvironment(Lit93), runtime.lookupInCurrentFormEnvironment(Lit652), runtime.lookupInCurrentFormEnvironment(Lit653), runtime.lookupInCurrentFormEnvironment(Lit113)), runtime.lookupInCurrentFormEnvironment(Lit84), runtime.lookupInCurrentFormEnvironment(Lit89), runtime.lookupInCurrentFormEnvironment(Lit105), runtime.lookupInCurrentFormEnvironment(Lit109));
        return runtime.yailForEach(moduleMethod3, runtime.callYailPrimitive(moduleMethod4, pairList12, Lit666, "make a list"));
    }

    public static Object lambda62proc(Object obj) {
        if (obj instanceof Package) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit348), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.setAndCoercePropertyAndCheck$Ex(obj, Lit629, Lit51, runtime.callComponentMethod(Lit519, Lit520, LList.list2("Level2BG", Lit23), Lit663), Lit36);
    }

    public static Object lambda63proc(Object obj) {
        if (obj instanceof Package) {
            obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit348), " is not bound in the current context"), "Unbound Variable");
        }
        return runtime.setAndCoercePropertyAndCheck$Ex(obj, Lit50, Lit56, runtime.callComponentMethod(Lit519, Lit520, LList.list2("LightText", Lit641), Lit665), Lit36);
    }

    static Object lambda64() {
        runtime.setAndCoerceProperty$Ex(Lit0, Lit667, Lit668, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit669, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit670, "vt17_3", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit671, "VirtualTrading_icon.png", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit672, Lit673, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit674, Lit675, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit676, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit677, Boolean.FALSE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit678, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit679, Boolean.FALSE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit680, Boolean.FALSE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit681, Boolean.FALSE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit682, "Responsive", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit683, "vt_splash.png", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit0, Lit684, "scrFIIDII", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit0, Lit685, Boolean.FALSE, Lit81);
    }

    public Object scrFIIDII$BackPressed() {
        runtime.setThisForm();
        if (runtime.get$Mnproperty.apply2(Lit686, Lit80) == Boolean.FALSE) {
            return runtime.get$Mnproperty.apply2(Lit687, Lit80) != Boolean.FALSE ? runtime.callYailPrimitive(runtime.close$Mnscreen, LList.Empty, LList.Empty, "close screen") : Values.empty;
        }
        runtime.setAndCoerceProperty$Ex(Lit686, Lit80, Boolean.FALSE, Lit81);
        return runtime.setAndCoerceProperty$Ex(Lit687, Lit80, Boolean.TRUE, Lit81);
    }

    public Object scrFIIDII$Initialize() throws Throwable {
        runtime.setThisForm();
        runtime.setAndCoerceProperty$Ex(Lit0, Lit676, Boolean.FALSE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit74, Lit569, runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("!(,\"#vi{ $9t+!\u0010\u001f\u0010\u000e\u001d\u000e\fR\u0015\u000b\u001cK\u0016[G\u0012\u0007\u00156\u0018\u0011\u001b/\b\u0003\u0000\u0000\u001d\u001c\tG", "dpsxydar"), Lit690, "deobfuscate text"), Lit62);
        runtime.callComponentMethod(Lit74, Lit576, LList.Empty, LList.Empty);
        runtime.setAndCoerceProperty$Ex(Lit691, Lit80, runtime.callYailPrimitive(runtime.yail$Mnnot, LList.list1(runtime.callComponentMethod(Lit519, Lit520, LList.list2("PRO", Boolean.FALSE), Lit692)), Lit693, "not"), Lit81);
        runtime.callComponentMethod(Lit691, Lit694, LList.list2("501783923220874_4391005817631979", FacebookBannerSize.StandardBanner), Lit695);
        return Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit613, runtime.$Stthe$Mnnull$Mnvalue$St));
    }

    static Object lambda65() {
        runtime.setAndCoerceProperty$Ex(Lit686, Lit699, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit686, Lit700, Lit701, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit686, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit686, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit686, Lit80, Boolean.FALSE, Lit81);
        return runtime.setAndCoerceProperty$Ex(Lit686, Lit704, Lit701, Lit36);
    }

    static Object lambda66() {
        runtime.setAndCoerceProperty$Ex(Lit686, Lit699, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit686, Lit700, Lit701, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit686, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit686, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit686, Lit80, Boolean.FALSE, Lit81);
        return runtime.setAndCoerceProperty$Ex(Lit686, Lit704, Lit701, Lit36);
    }

    static Object lambda67() {
        runtime.setAndCoerceProperty$Ex(Lit707, Lit708, Lit29, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit707, Lit700, Lit709, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit707, Lit702, "10,5,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit707, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit707, Lit704, Lit701, Lit36);
    }

    static Object lambda68() {
        runtime.setAndCoerceProperty$Ex(Lit707, Lit708, Lit29, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit707, Lit700, Lit709, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit707, Lit702, "10,5,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit707, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit707, Lit704, Lit701, Lit36);
    }

    static Object lambda69() {
        runtime.setAndCoerceProperty$Ex(Lit712, Lit713, Lit714, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit712, Lit715, Lit30, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit712, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit712, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit712, Lit60, "arrow_back", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit712, Lit56, Lit716, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit712, Lit704, Lit717, Lit36);
    }

    static Object lambda70() {
        runtime.setAndCoerceProperty$Ex(Lit712, Lit713, Lit714, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit712, Lit715, Lit30, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit712, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit712, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit712, Lit60, "arrow_back", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit712, Lit56, Lit716, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit712, Lit704, Lit717, Lit36);
    }

    public Object btnBack$Click() {
        runtime.setThisForm();
        runtime.setAndCoerceProperty$Ex(Lit687, Lit80, Boolean.TRUE, Lit81);
        return runtime.setAndCoerceProperty$Ex(Lit686, Lit80, Boolean.FALSE, Lit81);
    }

    static Object lambda71() {
        runtime.setAndCoerceProperty$Ex(Lit343, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit343, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit343, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit343, Lit60, "\tOI / Time Char", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit343, Lit56, Lit723, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit343, Lit704, Lit701, Lit36);
    }

    static Object lambda72() {
        runtime.setAndCoerceProperty$Ex(Lit343, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit343, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit343, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit343, Lit60, "\tOI / Time Char", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit343, Lit56, Lit723, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit343, Lit704, Lit701, Lit36);
    }

    static Object lambda73() {
        runtime.setAndCoerceProperty$Ex(Lit726, Lit51, Lit727, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit726, Lit713, Lit714, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit726, Lit715, Lit30, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit726, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit726, Lit60, "filter_list", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit726, Lit56, Lit728, Lit36);
    }

    static Object lambda74() {
        runtime.setAndCoerceProperty$Ex(Lit726, Lit51, Lit727, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit726, Lit713, Lit714, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit726, Lit715, Lit30, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit726, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit726, Lit60, "filter_list", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit726, Lit56, Lit728, Lit36);
    }

    public Object Button1$Click() throws Throwable {
        runtime.setThisForm();
        runtime.setAndCoerceProperty$Ex(Lit411, Lit730, runtime.callYailPrimitive(runtime.yail$Mnlist$Mnmember$Qu, LList.list2(runtime.get$Mnproperty.apply2(Lit411, Lit60), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit10, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit731, "is in list?"), Lit81);
        runtime.setAndCoerceProperty$Ex(Lit417, Lit730, runtime.callYailPrimitive(runtime.yail$Mnlist$Mnmember$Qu, LList.list2(runtime.get$Mnproperty.apply2(Lit417, Lit60), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit10, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit732, "is in list?"), Lit81);
        runtime.setAndCoerceProperty$Ex(Lit423, Lit730, runtime.callYailPrimitive(runtime.yail$Mnlist$Mnmember$Qu, LList.list2(runtime.get$Mnproperty.apply2(Lit423, Lit60), runtime.lookupGlobalVarInCurrentFormEnvironment(Lit10, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit733, "is in list?"), Lit81);
        runtime.setAndCoerceProperty$Ex(Lit734, Lit735, Boolean.TRUE, Lit81);
        runtime.callComponentMethod(Lit734, Lit736, LList.list2(runtime.lookupInCurrentFormEnvironment(Lit631), Boolean.TRUE), Lit737);
        return runtime.callComponentMethod(Lit734, Lit738, LList.Empty, LList.Empty);
    }

    static Object lambda75() {
        runtime.setAndCoerceProperty$Ex(Lit741, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit741, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit741, Lit704, Lit742, Lit36);
    }

    static Object lambda76() {
        runtime.setAndCoerceProperty$Ex(Lit741, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit741, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit741, Lit704, Lit742, Lit36);
    }

    static Object lambda77() {
        runtime.setAndCoerceProperty$Ex(Lit745, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit745, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit745, Lit60, "Duration", Lit62);
    }

    static Object lambda78() {
        runtime.setAndCoerceProperty$Ex(Lit745, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit745, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit745, Lit60, "Duration", Lit62);
    }

    static Object lambda79() {
        runtime.setAndCoerceProperty$Ex(Lit748, Lit708, Lit29, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit748, Lit749, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit748, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit748, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit748, Lit704, Lit701, Lit36);
    }

    static Object lambda80() {
        runtime.setAndCoerceProperty$Ex(Lit748, Lit708, Lit29, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit748, Lit749, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit748, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit748, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit748, Lit704, Lit701, Lit36);
    }

    public Object Horizontal_Arrangement22$Click() {
        runtime.setThisForm();
        return runtime.callComponentMethod(Lit32, Lit751, LList.Empty, LList.Empty);
    }

    static Object lambda81() {
        runtime.setAndCoerceProperty$Ex(Lit754, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit754, Lit702, "15,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit754, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit754, Lit56, Lit755, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit754, Lit704, Lit701, Lit36);
    }

    static Object lambda82() {
        runtime.setAndCoerceProperty$Ex(Lit754, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit754, Lit702, "15,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit754, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit754, Lit56, Lit755, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit754, Lit704, Lit701, Lit36);
    }

    static Object lambda83() {
        runtime.setAndCoerceProperty$Ex(Lit758, Lit713, Lit759, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit758, Lit715, Lit30, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit758, Lit702, "0,15,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit758, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit758, Lit60, "arrow_drop_down", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit758, Lit56, Lit760, Lit36);
    }

    static Object lambda84() {
        runtime.setAndCoerceProperty$Ex(Lit758, Lit713, Lit759, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit758, Lit715, Lit30, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit758, Lit702, "0,15,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit758, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit758, Lit60, "arrow_drop_down", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit758, Lit56, Lit760, Lit36);
    }

    static Object lambda85() {
        runtime.setAndCoerceProperty$Ex(Lit763, Lit700, Lit45, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit763, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit763, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit763, Lit704, Lit45, Lit36);
    }

    static Object lambda86() {
        runtime.setAndCoerceProperty$Ex(Lit763, Lit700, Lit45, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit763, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit763, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit763, Lit704, Lit45, Lit36);
    }

    static Object lambda87() {
        runtime.setAndCoerceProperty$Ex(Lit32, Lit766, "Last 7 Days,This Month,Last Month,Select Month", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit32, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit32, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit32, Lit767, "Select", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit32, Lit704, Lit701, Lit36);
    }

    static Object lambda88() {
        runtime.setAndCoerceProperty$Ex(Lit32, Lit766, "Last 7 Days,This Month,Last Month,Select Month", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit32, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit32, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit32, Lit767, "Select", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit32, Lit704, Lit701, Lit36);
    }

    public Object Spinner1$AfterSelecting(Object obj) {
        Object objSanitizeComponentData = runtime.sanitizeComponentData(obj);
        runtime.setThisForm();
        boolean z = objSanitizeComponentData instanceof Package;
        runtime.setAndCoerceProperty$Ex(Lit754, Lit60, z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit531), " is not bound in the current context"), "Unbound Variable") : objSanitizeComponentData, Lit62);
        ApplyToArgs applyToArgs = Scheme.applyToArgs;
        Object objLookupGlobalVarInCurrentFormEnvironment = runtime.lookupGlobalVarInCurrentFormEnvironment(Lit530, runtime.$Stthe$Mnnull$Mnvalue$St);
        if (z) {
            objSanitizeComponentData = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit531), " is not bound in the current context"), "Unbound Variable");
        }
        return applyToArgs.apply2(objLookupGlobalVarInCurrentFormEnvironment, objSanitizeComponentData);
    }

    static Object lambda89() {
        runtime.setAndCoerceProperty$Ex(Lit772, Lit51, Lit773, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit772, Lit700, Lit29, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit772, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit772, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit772, Lit704, Lit701, Lit36);
    }

    static Object lambda90() {
        runtime.setAndCoerceProperty$Ex(Lit772, Lit51, Lit773, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit772, Lit700, Lit29, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit772, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit772, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit772, Lit704, Lit701, Lit36);
    }

    static Object lambda91() {
        runtime.setAndCoerceProperty$Ex(Lit513, Lit700, Lit701, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit513, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit513, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit513, Lit704, Lit701, Lit36);
    }

    static Object lambda92() {
        runtime.setAndCoerceProperty$Ex(Lit513, Lit700, Lit701, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit513, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit513, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit513, Lit704, Lit701, Lit36);
    }

    static Object lambda93() {
        runtime.setAndCoerceProperty$Ex(Lit631, Lit699, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit631, Lit778, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit631, Lit700, Lit701, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit631, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit631, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit631, Lit779, Lit780, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit631, Lit80, Boolean.FALSE, Lit81);
        return runtime.setAndCoerceProperty$Ex(Lit631, Lit704, Lit701, Lit36);
    }

    static Object lambda94() {
        runtime.setAndCoerceProperty$Ex(Lit631, Lit699, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit631, Lit778, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit631, Lit700, Lit701, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit631, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit631, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit631, Lit779, Lit780, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit631, Lit80, Boolean.FALSE, Lit81);
        return runtime.setAndCoerceProperty$Ex(Lit631, Lit704, Lit701, Lit36);
    }

    static Object lambda95() {
        runtime.setAndCoerceProperty$Ex(Lit643, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit643, Lit713, Lit780, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit643, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit643, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit643, Lit60, "Filter Data", Lit62);
    }

    static Object lambda96() {
        runtime.setAndCoerceProperty$Ex(Lit643, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit643, Lit713, Lit780, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit643, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit643, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit643, Lit60, "Filter Data", Lit62);
    }

    static Object lambda97() {
        runtime.setAndCoerceProperty$Ex(Lit621, Lit51, Lit786, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit621, Lit702, "20,20,10,10", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit621, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit621, Lit704, Lit787, Lit36);
    }

    static Object lambda98() {
        runtime.setAndCoerceProperty$Ex(Lit621, Lit51, Lit786, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit621, Lit702, "20,20,10,10", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit621, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit621, Lit704, Lit787, Lit36);
    }

    static Object lambda100() {
        runtime.setAndCoerceProperty$Ex(Lit411, Lit700, Lit790, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit411, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit411, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit411, Lit60, "FII Calls/Puts", Lit62);
    }

    static Object lambda99() {
        runtime.setAndCoerceProperty$Ex(Lit411, Lit700, Lit790, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit411, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit411, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit411, Lit60, "FII Calls/Puts", Lit62);
    }

    static Object lambda101() {
        runtime.setAndCoerceProperty$Ex(Lit417, Lit700, Lit790, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit417, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit417, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit417, Lit60, "FII Futures/OI", Lit62);
    }

    static Object lambda102() {
        runtime.setAndCoerceProperty$Ex(Lit417, Lit700, Lit790, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit417, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit417, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit417, Lit60, "FII Futures/OI", Lit62);
    }

    static Object lambda103() {
        runtime.setAndCoerceProperty$Ex(Lit423, Lit700, Lit790, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit423, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit423, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit423, Lit60, "FII/DII Cash", Lit62);
    }

    static Object lambda104() {
        runtime.setAndCoerceProperty$Ex(Lit423, Lit700, Lit790, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit423, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit423, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit423, Lit60, "FII/DII Cash", Lit62);
    }

    static Object lambda105() {
        runtime.setAndCoerceProperty$Ex(Lit619, Lit700, Lit717, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit619, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit619, Lit60, "Apply", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit619, Lit704, Lit797, Lit36);
    }

    static Object lambda106() {
        runtime.setAndCoerceProperty$Ex(Lit619, Lit700, Lit717, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit619, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit619, Lit60, "Apply", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit619, Lit704, Lit797, Lit36);
    }

    /* compiled from: scrFIIDII.yail */
    public class frame8 extends ModuleBody {
        Object $name;
        final ModuleMethod proc$Fn109 = new ModuleMethod(this, 9, scrFIIDII.Lit308, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            return moduleMethod.selector == 9 ? lambda110proc(obj) : super.apply1(moduleMethod, obj);
        }

        @Override // gnu.expr.ModuleBody
        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            if (moduleMethod.selector != 9) {
                return super.match1(moduleMethod, obj, callContext);
            }
            callContext.value1 = obj;
            callContext.proc = moduleMethod;
            callContext.pc = 1;
            return 0;
        }

        static Object lambda107() {
            return runtime.get$Mnproperty.apply2(scrFIIDII.Lit411, scrFIIDII.Lit730);
        }

        static Object lambda108() {
            return runtime.get$Mnproperty.apply2(scrFIIDII.Lit417, scrFIIDII.Lit730);
        }

        static Object lambda109() {
            return runtime.get$Mnproperty.apply2(scrFIIDII.Lit423, scrFIIDII.Lit730);
        }

        public Object lambda110proc(Object obj) {
            boolean z = obj instanceof Package;
            if (runtime.getPropertyAndCheck(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable") : obj, scrFIIDII.Lit799, scrFIIDII.Lit730) == Boolean.FALSE) {
                return Values.empty;
            }
            ModuleMethod moduleMethod = runtime.yail$Mnlist$Mnadd$Mnto$Mnlist$Ex;
            Object objSignalRuntimeError = this.$name;
            if (objSignalRuntimeError instanceof Package) {
                objSignalRuntimeError = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit800), " is not bound in the current context"), "Unbound Variable");
            }
            if (z) {
                obj = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit348), " is not bound in the current context"), "Unbound Variable");
            }
            return runtime.callYailPrimitive(moduleMethod, LList.list2(objSignalRuntimeError, runtime.getPropertyAndCheck(obj, scrFIIDII.Lit799, scrFIIDII.Lit60)), scrFIIDII.Lit801, "add items to list");
        }
    }

    public Object btnApplyFilter$Click() throws Throwable {
        frame8 frame8Var = new frame8();
        runtime.setThisForm();
        if (runtime.processOrDelayed$V(new Object[]{lambda$Fn106, lambda$Fn107, lambda$Fn108}) == Boolean.FALSE) {
            return runtime.callComponentMethod(Lit804, Lit805, LList.list1("Please select atleast one option"), Lit806);
        }
        frame8Var.$name = runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.Empty, LList.Empty, "make a list");
        ModuleMethod moduleMethod = frame8Var.proc$Fn109;
        runtime.yailForEach(frame8Var.proc$Fn109, runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list3(runtime.lookupInCurrentFormEnvironment(Lit411), runtime.lookupInCurrentFormEnvironment(Lit417), runtime.lookupInCurrentFormEnvironment(Lit423)), Lit802, "make a list"));
        runtime.addGlobalVarToCurrentFormEnvironment(Lit10, frame8Var.$name instanceof Package ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit800), " is not bound in the current context"), "Unbound Variable") : frame8Var.$name);
        runtime.callComponentMethod(Lit734, Lit803, LList.Empty, LList.Empty);
        return Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit341, runtime.$Stthe$Mnnull$Mnvalue$St));
    }

    static Object lambda111() {
        runtime.setAndCoerceProperty$Ex(Lit687, Lit699, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit687, Lit700, Lit701, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit687, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit687, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit687, Lit704, Lit701, Lit36);
    }

    static Object lambda112() {
        runtime.setAndCoerceProperty$Ex(Lit687, Lit699, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit687, Lit700, Lit701, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit687, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit687, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit687, Lit704, Lit701, Lit36);
    }

    static Object lambda113() {
        runtime.setAndCoerceProperty$Ex(Lit615, Lit699, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit615, Lit708, Lit29, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit615, Lit778, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit615, Lit811, Lit812, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit615, Lit749, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit615, Lit700, Lit813, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit615, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit615, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit615, Lit779, Lit759, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit615, Lit704, Lit814, Lit36);
    }

    static Object lambda114() {
        runtime.setAndCoerceProperty$Ex(Lit615, Lit699, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit615, Lit708, Lit29, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit615, Lit778, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit615, Lit811, Lit812, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit615, Lit749, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit615, Lit700, Lit813, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit615, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit615, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit615, Lit779, Lit759, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit615, Lit704, Lit814, Lit36);
    }

    public Object cvDate$Click() {
        runtime.setThisForm();
        return runtime.callComponentMethod(Lit67, Lit816, LList.Empty, LList.Empty);
    }

    static Object lambda115() {
        runtime.setAndCoerceProperty$Ex(Lit70, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit70, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit70, Lit60, "Select Fii Dii Date", Lit62);
    }

    static Object lambda116() {
        runtime.setAndCoerceProperty$Ex(Lit70, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit70, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit70, Lit60, "Select Fii Dii Date", Lit62);
    }

    static Object lambda117() {
        runtime.setAndCoerceProperty$Ex(Lit67, Lit51, Lit821, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit67, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit67, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit67, Lit822, Boolean.FALSE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit67, Lit60, "Select Fii Dii Date", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit67, Lit80, Boolean.FALSE, Lit81);
    }

    static Object lambda118() {
        runtime.setAndCoerceProperty$Ex(Lit67, Lit51, Lit821, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit67, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit67, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit67, Lit822, Boolean.FALSE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit67, Lit60, "Select Fii Dii Date", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit67, Lit80, Boolean.FALSE, Lit81);
    }

    public Object Date_Picker1$AfterDateSet() throws Throwable {
        runtime.setThisForm();
        runtime.callComponentMethod(Lit67, Lit824, LList.list3(runtime.get$Mnproperty.apply2(Lit67, Lit825), runtime.get$Mnproperty.apply2(Lit67, Lit826), runtime.get$Mnproperty.apply2(Lit67, Lit827)), Lit828);
        return Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit66, runtime.$Stthe$Mnnull$Mnvalue$St));
    }

    static Object lambda119() {
        runtime.setAndCoerceProperty$Ex(Lit79, Lit699, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit79, Lit700, Lit701, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit79, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit79, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit79, Lit832, Boolean.FALSE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit79, Lit80, Boolean.FALSE, Lit81);
        return runtime.setAndCoerceProperty$Ex(Lit79, Lit704, Lit833, Lit36);
    }

    static Object lambda120() {
        runtime.setAndCoerceProperty$Ex(Lit79, Lit699, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit79, Lit700, Lit701, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit79, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit79, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit79, Lit832, Boolean.FALSE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit79, Lit80, Boolean.FALSE, Lit81);
        return runtime.setAndCoerceProperty$Ex(Lit79, Lit704, Lit833, Lit36);
    }

    static Object lambda121() {
        runtime.setAndCoerceProperty$Ex(Lit691, Lit702, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit691, Lit703, "0,0,0,0", Lit62);
    }

    static Object lambda122() {
        runtime.setAndCoerceProperty$Ex(Lit691, Lit702, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit691, Lit703, "0,0,0,0", Lit62);
    }

    static Object lambda123() {
        runtime.setAndCoerceProperty$Ex(Lit82, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit82, Lit713, Lit780, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit82, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit82, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit82, Lit60, "Outstanding OI of FII in Index options as on", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit82, Lit838, Lit31, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit82, Lit56, Lit839, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit82, Lit704, Lit840, Lit36);
    }

    static Object lambda124() {
        runtime.setAndCoerceProperty$Ex(Lit82, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit82, Lit713, Lit780, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit82, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit82, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit82, Lit60, "Outstanding OI of FII in Index options as on", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit82, Lit838, Lit31, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit82, Lit56, Lit839, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit82, Lit704, Lit840, Lit36);
    }

    static Object lambda125() {
        runtime.setAndCoerceProperty$Ex(Lit632, Lit778, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit632, Lit843, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit632, Lit811, Lit812, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit632, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit632, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit632, Lit779, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit632, Lit845, Boolean.FALSE, Lit81);
        return runtime.setAndCoerceProperty$Ex(Lit632, Lit704, Lit701, Lit36);
    }

    static Object lambda126() {
        runtime.setAndCoerceProperty$Ex(Lit632, Lit778, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit632, Lit843, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit632, Lit811, Lit812, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit632, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit632, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit632, Lit779, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit632, Lit845, Boolean.FALSE, Lit81);
        return runtime.setAndCoerceProperty$Ex(Lit632, Lit704, Lit701, Lit36);
    }

    static Object lambda127() {
        runtime.setAndCoerceProperty$Ex(Lit848, Lit708, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit848, Lit702, "0,0,10,10", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit848, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit848, Lit704, Lit701, Lit36);
    }

    static Object lambda128() {
        runtime.setAndCoerceProperty$Ex(Lit848, Lit708, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit848, Lit702, "0,0,10,10", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit848, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit848, Lit704, Lit701, Lit36);
    }

    static Object lambda129() {
        runtime.setAndCoerceProperty$Ex(Lit650, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit650, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit650, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit650, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit650, Lit60, "Calls", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit650, Lit704, Lit701, Lit36);
    }

    static Object lambda130() {
        runtime.setAndCoerceProperty$Ex(Lit650, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit650, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit650, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit650, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit650, Lit60, "Calls", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit650, Lit704, Lit701, Lit36);
    }

    static Object lambda131() {
        runtime.setAndCoerceProperty$Ex(Lit853, Lit708, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit853, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit853, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit853, Lit704, Lit701, Lit36);
    }

    static Object lambda132() {
        runtime.setAndCoerceProperty$Ex(Lit853, Lit708, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit853, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit853, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit853, Lit704, Lit701, Lit36);
    }

    static Object lambda133() {
        runtime.setAndCoerceProperty$Ex(Lit651, Lit713, Lit856, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit651, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit651, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit651, Lit60, "Net. ", Lit62);
    }

    static Object lambda134() {
        runtime.setAndCoerceProperty$Ex(Lit651, Lit713, Lit856, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit651, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit651, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit651, Lit60, "Net. ", Lit62);
    }

    static Object lambda135() {
        runtime.setAndCoerceProperty$Ex(Lit93, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit93, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit93, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit93, Lit60, "1.19L Qty", Lit62);
    }

    static Object lambda136() {
        runtime.setAndCoerceProperty$Ex(Lit93, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit93, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit93, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit93, Lit60, "1.19L Qty", Lit62);
    }

    static Object lambda137() {
        runtime.setAndCoerceProperty$Ex(Lit104, Lit51, Lit861, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit104, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit104, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit104, Lit60, "Bullish ", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit104, Lit56, Lit862, Lit36);
    }

    static Object lambda138() {
        runtime.setAndCoerceProperty$Ex(Lit104, Lit51, Lit861, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit104, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit104, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit104, Lit60, "Bullish ", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit104, Lit56, Lit862, Lit36);
    }

    static Object lambda139() {
        runtime.setAndCoerceProperty$Ex(Lit865, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit865, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit865, Lit704, Lit701, Lit36);
    }

    static Object lambda140() {
        runtime.setAndCoerceProperty$Ex(Lit865, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit865, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit865, Lit704, Lit701, Lit36);
    }

    static Object lambda141() {
        runtime.setAndCoerceProperty$Ex(Lit84, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit84, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit84, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit84, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit84, Lit60, "<font color=gray>Long</font><br>4.14L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit84, Lit704, Lit701, Lit36);
    }

    static Object lambda142() {
        runtime.setAndCoerceProperty$Ex(Lit84, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit84, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit84, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit84, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit84, Lit60, "<font color=gray>Long</font><br>4.14L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit84, Lit704, Lit701, Lit36);
    }

    static Object lambda143() {
        runtime.setAndCoerceProperty$Ex(Lit89, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit89, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit89, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit89, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit89, Lit60, "Short\n2.95L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit89, Lit704, Lit701, Lit36);
    }

    static Object lambda144() {
        runtime.setAndCoerceProperty$Ex(Lit89, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit89, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit89, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit89, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit89, Lit60, "Short\n2.95L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit89, Lit704, Lit701, Lit36);
    }

    static Object lambda145() {
        runtime.setAndCoerceProperty$Ex(Lit633, Lit778, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit633, Lit843, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit633, Lit811, Lit812, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit633, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit633, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit633, Lit779, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit633, Lit845, Boolean.FALSE, Lit81);
        return runtime.setAndCoerceProperty$Ex(Lit633, Lit704, Lit701, Lit36);
    }

    static Object lambda146() {
        runtime.setAndCoerceProperty$Ex(Lit633, Lit778, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit633, Lit843, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit633, Lit811, Lit812, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit633, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit633, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit633, Lit779, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit633, Lit845, Boolean.FALSE, Lit81);
        return runtime.setAndCoerceProperty$Ex(Lit633, Lit704, Lit701, Lit36);
    }

    static Object lambda147() {
        runtime.setAndCoerceProperty$Ex(Lit876, Lit708, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit876, Lit702, "0,0,10,10", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit876, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit876, Lit704, Lit701, Lit36);
    }

    static Object lambda148() {
        runtime.setAndCoerceProperty$Ex(Lit876, Lit708, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit876, Lit702, "0,0,10,10", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit876, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit876, Lit704, Lit701, Lit36);
    }

    static Object lambda149() {
        runtime.setAndCoerceProperty$Ex(Lit652, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit652, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit652, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit652, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit652, Lit60, "Puts", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit652, Lit704, Lit701, Lit36);
    }

    static Object lambda150() {
        runtime.setAndCoerceProperty$Ex(Lit652, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit652, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit652, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit652, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit652, Lit60, "Puts", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit652, Lit704, Lit701, Lit36);
    }

    static Object lambda151() {
        runtime.setAndCoerceProperty$Ex(Lit881, Lit708, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit881, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit881, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit881, Lit704, Lit701, Lit36);
    }

    static Object lambda152() {
        runtime.setAndCoerceProperty$Ex(Lit881, Lit708, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit881, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit881, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit881, Lit704, Lit701, Lit36);
    }

    static Object lambda153() {
        runtime.setAndCoerceProperty$Ex(Lit653, Lit713, Lit856, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit653, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit653, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit653, Lit60, "Net. ", Lit62);
    }

    static Object lambda154() {
        runtime.setAndCoerceProperty$Ex(Lit653, Lit713, Lit856, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit653, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit653, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit653, Lit60, "Net. ", Lit62);
    }

    static Object lambda155() {
        runtime.setAndCoerceProperty$Ex(Lit113, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit113, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit113, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit113, Lit60, "1.19L Qty", Lit62);
    }

    static Object lambda156() {
        runtime.setAndCoerceProperty$Ex(Lit113, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit113, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit113, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit113, Lit60, "1.19L Qty", Lit62);
    }

    static Object lambda157() {
        runtime.setAndCoerceProperty$Ex(Lit124, Lit51, Lit888, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit124, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit124, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit124, Lit60, "Bullish ", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit124, Lit56, Lit889, Lit36);
    }

    static Object lambda158() {
        runtime.setAndCoerceProperty$Ex(Lit124, Lit51, Lit888, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit124, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit124, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit124, Lit60, "Bullish ", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit124, Lit56, Lit889, Lit36);
    }

    static Object lambda159() {
        runtime.setAndCoerceProperty$Ex(Lit892, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit892, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit892, Lit704, Lit701, Lit36);
    }

    static Object lambda160() {
        runtime.setAndCoerceProperty$Ex(Lit892, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit892, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit892, Lit704, Lit701, Lit36);
    }

    static Object lambda161() {
        runtime.setAndCoerceProperty$Ex(Lit105, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit105, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit105, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit105, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit105, Lit60, "<font color=gray>Long</font><br>4.14L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit105, Lit704, Lit701, Lit36);
    }

    static Object lambda162() {
        runtime.setAndCoerceProperty$Ex(Lit105, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit105, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit105, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit105, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit105, Lit60, "<font color=gray>Long</font><br>4.14L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit105, Lit704, Lit701, Lit36);
    }

    static Object lambda163() {
        runtime.setAndCoerceProperty$Ex(Lit109, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit109, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit109, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit109, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit109, Lit60, "Short\n2.95L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit109, Lit704, Lit701, Lit36);
    }

    static Object lambda164() {
        runtime.setAndCoerceProperty$Ex(Lit109, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit109, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit109, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit109, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit109, Lit60, "Short\n2.95L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit109, Lit704, Lit701, Lit36);
    }

    static Object lambda165() {
        runtime.setAndCoerceProperty$Ex(Lit638, Lit778, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit638, Lit811, Lit812, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit638, Lit749, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit638, Lit700, Lit813, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit638, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit638, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit638, Lit779, Lit844, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit638, Lit704, Lit701, Lit36);
    }

    static Object lambda166() {
        runtime.setAndCoerceProperty$Ex(Lit638, Lit778, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit638, Lit811, Lit812, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit638, Lit749, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit638, Lit700, Lit813, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit638, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit638, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit638, Lit779, Lit844, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit638, Lit704, Lit701, Lit36);
    }

    public Object cvOITimeChart$Click() throws Throwable {
        runtime.setThisForm();
        runtime.setAndCoerceProperty$Ex(Lit687, Lit80, Boolean.FALSE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit686, Lit80, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit343, Lit60, runtime.get$Mnproperty.apply2(Lit344, Lit60), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit32, Lit767, "Last 7 Days", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit726, Lit80, Boolean.FALSE, Lit81);
        Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit15, runtime.$Stthe$Mnnull$Mnvalue$St));
        return Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit530, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.get$Mnproperty.apply2(Lit32, Lit767));
    }

    static Object lambda167() {
        runtime.setAndCoerceProperty$Ex(Lit902, Lit708, Lit29, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit902, Lit700, Lit701, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit902, Lit702, "0,10,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit902, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit902, Lit704, Lit701, Lit36);
    }

    static Object lambda168() {
        runtime.setAndCoerceProperty$Ex(Lit902, Lit708, Lit29, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit902, Lit700, Lit701, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit902, Lit702, "0,10,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit902, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit902, Lit704, Lit701, Lit36);
    }

    static Object lambda169() {
        runtime.setAndCoerceProperty$Ex(Lit344, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit344, Lit713, Lit780, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit344, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit344, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit344, Lit60, "\tOI / Time Chart", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit344, Lit56, Lit905, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit344, Lit704, Lit701, Lit36);
    }

    static Object lambda170() {
        runtime.setAndCoerceProperty$Ex(Lit344, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit344, Lit713, Lit780, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit344, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit344, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit344, Lit60, "\tOI / Time Chart", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit344, Lit56, Lit905, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit344, Lit704, Lit701, Lit36);
    }

    static Object lambda171() {
        runtime.setAndCoerceProperty$Ex(Lit908, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit908, Lit713, Lit780, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit908, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit908, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit908, Lit60, ">", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit908, Lit56, Lit909, Lit36);
    }

    static Object lambda172() {
        runtime.setAndCoerceProperty$Ex(Lit908, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit908, Lit713, Lit780, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit908, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit908, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit908, Lit60, ">", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit908, Lit56, Lit909, Lit36);
    }

    static Object lambda173() {
        runtime.setAndCoerceProperty$Ex(Lit912, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit912, Lit713, Lit780, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit912, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit912, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit912, Lit60, "FII activity - Index options ", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit912, Lit838, Lit31, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit912, Lit56, Lit913, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit912, Lit704, Lit914, Lit36);
    }

    static Object lambda174() {
        runtime.setAndCoerceProperty$Ex(Lit912, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit912, Lit713, Lit780, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit912, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit912, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit912, Lit60, "FII activity - Index options ", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit912, Lit838, Lit31, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit912, Lit56, Lit913, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit912, Lit704, Lit914, Lit36);
    }

    static Object lambda175() {
        runtime.setAndCoerceProperty$Ex(Lit634, Lit778, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit634, Lit843, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit634, Lit811, Lit812, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit634, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit634, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit634, Lit779, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit634, Lit845, Boolean.FALSE, Lit81);
        return runtime.setAndCoerceProperty$Ex(Lit634, Lit704, Lit701, Lit36);
    }

    static Object lambda176() {
        runtime.setAndCoerceProperty$Ex(Lit634, Lit778, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit634, Lit843, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit634, Lit811, Lit812, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit634, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit634, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit634, Lit779, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit634, Lit845, Boolean.FALSE, Lit81);
        return runtime.setAndCoerceProperty$Ex(Lit634, Lit704, Lit701, Lit36);
    }

    static Object lambda177() {
        runtime.setAndCoerceProperty$Ex(Lit919, Lit708, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit919, Lit702, "0,0,10,10", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit919, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit919, Lit704, Lit701, Lit36);
    }

    static Object lambda178() {
        runtime.setAndCoerceProperty$Ex(Lit919, Lit708, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit919, Lit702, "0,0,10,10", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit919, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit919, Lit704, Lit701, Lit36);
    }

    static Object lambda179() {
        runtime.setAndCoerceProperty$Ex(Lit648, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit648, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit648, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit648, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit648, Lit60, "Calls", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit648, Lit704, Lit701, Lit36);
    }

    static Object lambda180() {
        runtime.setAndCoerceProperty$Ex(Lit648, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit648, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit648, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit648, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit648, Lit60, "Calls", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit648, Lit704, Lit701, Lit36);
    }

    static Object lambda181() {
        runtime.setAndCoerceProperty$Ex(Lit924, Lit708, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit924, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit924, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit924, Lit704, Lit701, Lit36);
    }

    static Object lambda182() {
        runtime.setAndCoerceProperty$Ex(Lit924, Lit708, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit924, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit924, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit924, Lit704, Lit701, Lit36);
    }

    static Object lambda183() {
        runtime.setAndCoerceProperty$Ex(Lit649, Lit713, Lit856, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit649, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit649, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit649, Lit60, "Net. ", Lit62);
    }

    static Object lambda184() {
        runtime.setAndCoerceProperty$Ex(Lit649, Lit713, Lit856, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit649, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit649, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit649, Lit60, "Net. ", Lit62);
    }

    static Object lambda185() {
        runtime.setAndCoerceProperty$Ex(Lit139, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit139, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit139, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit139, Lit60, "1.19L Qty", Lit62);
    }

    static Object lambda186() {
        runtime.setAndCoerceProperty$Ex(Lit139, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit139, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit139, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit139, Lit60, "1.19L Qty", Lit62);
    }

    static Object lambda187() {
        runtime.setAndCoerceProperty$Ex(Lit151, Lit51, Lit931, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit151, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit151, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit151, Lit60, "Bullish ", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit151, Lit56, Lit932, Lit36);
    }

    static Object lambda188() {
        runtime.setAndCoerceProperty$Ex(Lit151, Lit51, Lit931, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit151, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit151, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit151, Lit60, "Bullish ", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit151, Lit56, Lit932, Lit36);
    }

    static Object lambda189() {
        runtime.setAndCoerceProperty$Ex(Lit935, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit935, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit935, Lit704, Lit701, Lit36);
    }

    static Object lambda190() {
        runtime.setAndCoerceProperty$Ex(Lit935, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit935, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit935, Lit704, Lit701, Lit36);
    }

    static Object lambda191() {
        runtime.setAndCoerceProperty$Ex(Lit125, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit125, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit125, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit125, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit125, Lit60, "<font color=gray>Long</font><br>4.14L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit125, Lit704, Lit701, Lit36);
    }

    static Object lambda192() {
        runtime.setAndCoerceProperty$Ex(Lit125, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit125, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit125, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit125, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit125, Lit60, "<font color=gray>Long</font><br>4.14L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit125, Lit704, Lit701, Lit36);
    }

    static Object lambda193() {
        runtime.setAndCoerceProperty$Ex(Lit133, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit133, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit133, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit133, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit133, Lit60, "Short\n2.95L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit133, Lit704, Lit701, Lit36);
    }

    static Object lambda194() {
        runtime.setAndCoerceProperty$Ex(Lit133, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit133, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit133, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit133, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit133, Lit60, "Short\n2.95L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit133, Lit704, Lit701, Lit36);
    }

    static Object lambda195() {
        runtime.setAndCoerceProperty$Ex(Lit635, Lit778, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit635, Lit843, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit635, Lit811, Lit812, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit635, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit635, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit635, Lit779, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit635, Lit845, Boolean.FALSE, Lit81);
        return runtime.setAndCoerceProperty$Ex(Lit635, Lit704, Lit701, Lit36);
    }

    static Object lambda196() {
        runtime.setAndCoerceProperty$Ex(Lit635, Lit778, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit635, Lit843, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit635, Lit811, Lit812, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit635, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit635, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit635, Lit779, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit635, Lit845, Boolean.FALSE, Lit81);
        return runtime.setAndCoerceProperty$Ex(Lit635, Lit704, Lit701, Lit36);
    }

    static Object lambda197() {
        runtime.setAndCoerceProperty$Ex(Lit944, Lit708, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit944, Lit702, "0,0,10,10", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit944, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit944, Lit704, Lit701, Lit36);
    }

    static Object lambda198() {
        runtime.setAndCoerceProperty$Ex(Lit944, Lit708, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit944, Lit702, "0,0,10,10", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit944, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit944, Lit704, Lit701, Lit36);
    }

    static Object lambda199() {
        runtime.setAndCoerceProperty$Ex(Lit645, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit645, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit645, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit645, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit645, Lit60, "Puts", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit645, Lit704, Lit701, Lit36);
    }

    static Object lambda200() {
        runtime.setAndCoerceProperty$Ex(Lit645, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit645, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit645, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit645, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit645, Lit60, "Puts", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit645, Lit704, Lit701, Lit36);
    }

    static Object lambda201() {
        runtime.setAndCoerceProperty$Ex(Lit949, Lit708, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit949, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit949, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit949, Lit704, Lit701, Lit36);
    }

    static Object lambda202() {
        runtime.setAndCoerceProperty$Ex(Lit949, Lit708, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit949, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit949, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit949, Lit704, Lit701, Lit36);
    }

    static Object lambda203() {
        runtime.setAndCoerceProperty$Ex(Lit646, Lit713, Lit856, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit646, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit646, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit646, Lit60, "Net. ", Lit62);
    }

    static Object lambda204() {
        runtime.setAndCoerceProperty$Ex(Lit646, Lit713, Lit856, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit646, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit646, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit646, Lit60, "Net. ", Lit62);
    }

    static Object lambda205() {
        runtime.setAndCoerceProperty$Ex(Lit164, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit164, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit164, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit164, Lit60, "1.19L Qty", Lit62);
    }

    static Object lambda206() {
        runtime.setAndCoerceProperty$Ex(Lit164, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit164, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit164, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit164, Lit60, "1.19L Qty", Lit62);
    }

    static Object lambda207() {
        runtime.setAndCoerceProperty$Ex(Lit176, Lit51, Lit956, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit176, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit176, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit176, Lit60, "Bullish ", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit176, Lit56, Lit957, Lit36);
    }

    static Object lambda208() {
        runtime.setAndCoerceProperty$Ex(Lit176, Lit51, Lit956, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit176, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit176, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit176, Lit60, "Bullish ", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit176, Lit56, Lit957, Lit36);
    }

    static Object lambda209() {
        runtime.setAndCoerceProperty$Ex(Lit960, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit960, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit960, Lit704, Lit701, Lit36);
    }

    static Object lambda210() {
        runtime.setAndCoerceProperty$Ex(Lit960, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit960, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit960, Lit704, Lit701, Lit36);
    }

    static Object lambda211() {
        runtime.setAndCoerceProperty$Ex(Lit152, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit152, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit152, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit152, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit152, Lit60, "<font color=gray>Long</font><br>4.14L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit152, Lit704, Lit701, Lit36);
    }

    static Object lambda212() {
        runtime.setAndCoerceProperty$Ex(Lit152, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit152, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit152, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit152, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit152, Lit60, "<font color=gray>Long</font><br>4.14L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit152, Lit704, Lit701, Lit36);
    }

    static Object lambda213() {
        runtime.setAndCoerceProperty$Ex(Lit158, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit158, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit158, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit158, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit158, Lit60, "Short\n2.95L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit158, Lit704, Lit701, Lit36);
    }

    static Object lambda214() {
        runtime.setAndCoerceProperty$Ex(Lit158, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit158, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit158, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit158, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit158, Lit60, "Short\n2.95L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit158, Lit704, Lit701, Lit36);
    }

    static Object lambda215() {
        runtime.setAndCoerceProperty$Ex(Lit967, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit967, Lit713, Lit780, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit967, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit967, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit967, Lit60, "Buy Sell activity", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit967, Lit838, Lit31, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit967, Lit56, Lit968, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit967, Lit704, Lit969, Lit36);
    }

    static Object lambda216() {
        runtime.setAndCoerceProperty$Ex(Lit967, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit967, Lit713, Lit780, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit967, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit967, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit967, Lit60, "Buy Sell activity", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit967, Lit838, Lit31, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit967, Lit56, Lit968, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit967, Lit704, Lit969, Lit36);
    }

    static Object lambda217() {
        runtime.setAndCoerceProperty$Ex(Lit636, Lit778, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit636, Lit843, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit636, Lit811, Lit812, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit636, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit636, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit636, Lit779, Lit844, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit636, Lit704, Lit701, Lit36);
    }

    static Object lambda218() {
        runtime.setAndCoerceProperty$Ex(Lit636, Lit778, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit636, Lit843, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit636, Lit811, Lit812, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit636, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit636, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit636, Lit779, Lit844, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit636, Lit704, Lit701, Lit36);
    }

    static Object lambda219() {
        runtime.setAndCoerceProperty$Ex(Lit974, Lit708, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit974, Lit702, "0,0,10,10", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit974, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit974, Lit704, Lit701, Lit36);
    }

    static Object lambda220() {
        runtime.setAndCoerceProperty$Ex(Lit974, Lit708, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit974, Lit702, "0,0,10,10", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit974, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit974, Lit704, Lit701, Lit36);
    }

    static Object lambda221() {
        runtime.setAndCoerceProperty$Ex(Lit647, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit647, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit647, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit647, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit647, Lit60, "Stocks", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit647, Lit704, Lit701, Lit36);
    }

    static Object lambda222() {
        runtime.setAndCoerceProperty$Ex(Lit647, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit647, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit647, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit647, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit647, Lit60, "Stocks", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit647, Lit704, Lit701, Lit36);
    }

    static Object lambda223() {
        runtime.setAndCoerceProperty$Ex(Lit979, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit979, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit979, Lit704, Lit701, Lit36);
    }

    static Object lambda224() {
        runtime.setAndCoerceProperty$Ex(Lit979, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit979, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit979, Lit704, Lit701, Lit36);
    }

    static Object lambda225() {
        runtime.setAndCoerceProperty$Ex(Lit177, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit177, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit177, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit177, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit177, Lit60, "<font color=gray>Long</font><br>4.14L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit177, Lit704, Lit701, Lit36);
    }

    static Object lambda226() {
        runtime.setAndCoerceProperty$Ex(Lit177, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit177, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit177, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit177, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit177, Lit60, "<font color=gray>Long</font><br>4.14L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit177, Lit704, Lit701, Lit36);
    }

    static Object lambda227() {
        runtime.setAndCoerceProperty$Ex(Lit182, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit182, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit182, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit182, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit182, Lit60, "Short\n2.95L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit182, Lit704, Lit701, Lit36);
    }

    static Object lambda228() {
        runtime.setAndCoerceProperty$Ex(Lit182, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit182, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit182, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit182, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit182, Lit60, "Short\n2.95L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit182, Lit704, Lit701, Lit36);
    }

    static Object lambda229() {
        runtime.setAndCoerceProperty$Ex(Lit637, Lit778, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit637, Lit843, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit637, Lit811, Lit812, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit637, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit637, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit637, Lit779, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit637, Lit845, Boolean.FALSE, Lit81);
        return runtime.setAndCoerceProperty$Ex(Lit637, Lit704, Lit701, Lit36);
    }

    static Object lambda230() {
        runtime.setAndCoerceProperty$Ex(Lit637, Lit778, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit637, Lit843, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit637, Lit811, Lit812, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit637, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit637, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit637, Lit779, Lit844, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit637, Lit845, Boolean.FALSE, Lit81);
        return runtime.setAndCoerceProperty$Ex(Lit637, Lit704, Lit701, Lit36);
    }

    static Object lambda231() {
        runtime.setAndCoerceProperty$Ex(Lit988, Lit708, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit988, Lit702, "0,0,10,10", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit988, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit988, Lit704, Lit701, Lit36);
    }

    static Object lambda232() {
        runtime.setAndCoerceProperty$Ex(Lit988, Lit708, Lit557, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit988, Lit702, "0,0,10,10", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit988, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit988, Lit704, Lit701, Lit36);
    }

    static Object lambda233() {
        runtime.setAndCoerceProperty$Ex(Lit644, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit644, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit644, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit644, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit644, Lit60, "Index Futures", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit644, Lit704, Lit701, Lit36);
    }

    static Object lambda234() {
        runtime.setAndCoerceProperty$Ex(Lit644, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit644, Lit713, Lit722, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit644, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit644, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit644, Lit60, "Index Futures", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit644, Lit704, Lit701, Lit36);
    }

    static Object lambda235() {
        runtime.setAndCoerceProperty$Ex(Lit993, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit993, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit993, Lit704, Lit701, Lit36);
    }

    static Object lambda236() {
        runtime.setAndCoerceProperty$Ex(Lit993, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit993, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit993, Lit704, Lit701, Lit36);
    }

    static Object lambda237() {
        runtime.setAndCoerceProperty$Ex(Lit186, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit186, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit186, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit186, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit186, Lit60, "<font color=gray>Long</font><br>4.14L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit186, Lit704, Lit701, Lit36);
    }

    static Object lambda238() {
        runtime.setAndCoerceProperty$Ex(Lit186, Lit713, Lit868, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit186, Lit869, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit186, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit186, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit186, Lit60, "<font color=gray>Long</font><br>4.14L", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit186, Lit704, Lit701, Lit36);
    }

    static Object lambda239() {
        runtime.setAndCoerceProperty$Ex(Lit639, Lit778, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit639, Lit811, Lit812, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit639, Lit749, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit639, Lit700, Lit813, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit639, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit639, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit639, Lit779, Lit844, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit639, Lit704, Lit701, Lit36);
    }

    static Object lambda240() {
        runtime.setAndCoerceProperty$Ex(Lit639, Lit778, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit639, Lit811, Lit812, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit639, Lit749, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit639, Lit700, Lit813, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit639, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit639, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit639, Lit779, Lit844, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit639, Lit704, Lit701, Lit36);
    }

    public Object cvFiiDiiTradingChart$Click() throws Throwable {
        runtime.setThisForm();
        runtime.setAndCoerceProperty$Ex(Lit687, Lit80, Boolean.FALSE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit686, Lit80, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit343, Lit60, runtime.get$Mnproperty.apply2(Lit999, Lit60), Lit62);
        runtime.setAndCoerceProperty$Ex(Lit32, Lit767, "Last 7 Days", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit726, Lit80, Boolean.TRUE, Lit81);
        Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit15, runtime.$Stthe$Mnnull$Mnvalue$St));
        return Scheme.applyToArgs.apply2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit530, runtime.$Stthe$Mnnull$Mnvalue$St), runtime.get$Mnproperty.apply2(Lit32, Lit767));
    }

    static Object lambda241() {
        runtime.setAndCoerceProperty$Ex(Lit1002, Lit708, Lit29, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit1002, Lit700, Lit701, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit1002, Lit702, "0,10,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit1002, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit1002, Lit704, Lit701, Lit36);
    }

    static Object lambda242() {
        runtime.setAndCoerceProperty$Ex(Lit1002, Lit708, Lit29, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit1002, Lit700, Lit701, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit1002, Lit702, "0,10,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit1002, Lit703, "0,0,0,0", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit1002, Lit704, Lit701, Lit36);
    }

    static Object lambda243() {
        runtime.setAndCoerceProperty$Ex(Lit999, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit999, Lit713, Lit780, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit999, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit999, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit999, Lit60, "\tFII & DII trading activity", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit999, Lit56, Lit1005, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit999, Lit704, Lit701, Lit36);
    }

    static Object lambda244() {
        runtime.setAndCoerceProperty$Ex(Lit999, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit999, Lit713, Lit780, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit999, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit999, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit999, Lit60, "\tFII & DII trading activity", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit999, Lit56, Lit1005, Lit36);
        return runtime.setAndCoerceProperty$Ex(Lit999, Lit704, Lit701, Lit36);
    }

    static Object lambda245() {
        runtime.setAndCoerceProperty$Ex(Lit1008, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit1008, Lit713, Lit780, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit1008, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit1008, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit1008, Lit60, ">", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit1008, Lit56, Lit1009, Lit36);
    }

    static Object lambda246() {
        runtime.setAndCoerceProperty$Ex(Lit1008, Lit783, Boolean.TRUE, Lit81);
        runtime.setAndCoerceProperty$Ex(Lit1008, Lit713, Lit780, Lit36);
        runtime.setAndCoerceProperty$Ex(Lit1008, Lit702, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit1008, Lit703, "0,0,0,0", Lit62);
        runtime.setAndCoerceProperty$Ex(Lit1008, Lit60, ">", Lit62);
        return runtime.setAndCoerceProperty$Ex(Lit1008, Lit56, Lit1009, Lit36);
    }

    /* compiled from: scrFIIDII.yail */
    public class frame9 extends ModuleBody {
        Continuation $Styail$Mnbreak$St;
        final ModuleMethod lambda$Fn246 = new ModuleMethod(this, 10, null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);

        @Override // gnu.expr.ModuleBody
        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            return moduleMethod.selector == 10 ? lambda247(obj) : super.apply1(moduleMethod, obj);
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

        Object lambda247(Object obj) throws Throwable {
            boolean z = obj instanceof Package;
            if (runtime.callYailPrimitive(runtime.yail$Mnnot$Mnequal$Qu, LList.list2(runtime.callYailPrimitive(runtime.yail$Mndictionary$Mnrecursive$Mnlookup, LList.list3(runtime.callYailPrimitive(runtime.make$Mnyail$Mnlist, LList.list2("fii_dii_data", runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit20, LList.list2(runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit533, LList.list2(runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit22, LList.Empty, LList.Empty), runtime.callYailPrimitive(MultiplyOp.$St, LList.list2(scrFIIDII.Lit23, z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit24), " is not bound in the current context"), "Unbound Variable") : obj), scrFIIDII.Lit1019, "*")), scrFIIDII.Lit1020), "yyyy-MM-dd"), scrFIIDII.Lit1021)), scrFIIDII.Lit1022, "make a list"), runtime.callComponentMethod(scrFIIDII.Lit74, scrFIIDII.Lit75, LList.list1(runtime.lookupGlobalVarInCurrentFormEnvironment(scrFIIDII.Lit9, runtime.$Stthe$Mnnull$Mnvalue$St)), scrFIIDII.Lit1023), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), scrFIIDII.Lit1024, "dictionary recursive lookup"), runtime.callYailPrimitive(runtime.make$Mnyail$Mndictionary, LList.Empty, LList.Empty, "make a dictionary")), scrFIIDII.Lit1025, "not =") == Boolean.FALSE) {
                return Values.empty;
            }
            runtime.callComponentMethod(scrFIIDII.Lit67, scrFIIDII.Lit824, LList.list3(runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit825, LList.list1(runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit533, LList.list2(runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit22, LList.Empty, LList.Empty), runtime.callYailPrimitive(MultiplyOp.$St, LList.list2(scrFIIDII.Lit23, z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit24), " is not bound in the current context"), "Unbound Variable") : obj), scrFIIDII.Lit1026, "*")), scrFIIDII.Lit1027)), scrFIIDII.Lit1028), runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit826, LList.list1(runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit533, LList.list2(runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit22, LList.Empty, LList.Empty), runtime.callYailPrimitive(MultiplyOp.$St, LList.list2(scrFIIDII.Lit23, z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit24), " is not bound in the current context"), "Unbound Variable") : obj), scrFIIDII.Lit1029, "*")), scrFIIDII.Lit1030)), scrFIIDII.Lit1031), runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit1032, LList.list1(runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit533, LList.list2(runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit22, LList.Empty, LList.Empty), runtime.callYailPrimitive(MultiplyOp.$St, LList.list2(scrFIIDII.Lit23, z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit24), " is not bound in the current context"), "Unbound Variable") : obj), scrFIIDII.Lit1033, "*")), scrFIIDII.Lit1034)), scrFIIDII.Lit1035)), scrFIIDII.Lit1036);
            runtime.setAndCoerceProperty$Ex(scrFIIDII.Lit67, scrFIIDII.Lit60, runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit20, LList.list2(runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit533, LList.list2(runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit22, LList.Empty, LList.Empty), runtime.callYailPrimitive(MultiplyOp.$St, LList.list2(scrFIIDII.Lit23, z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit24), " is not bound in the current context"), "Unbound Variable") : obj), scrFIIDII.Lit1037, "*")), scrFIIDII.Lit1038), "yyyy-MM-dd"), scrFIIDII.Lit1039), scrFIIDII.Lit62);
            runtime.setAndCoerceProperty$Ex(scrFIIDII.Lit70, scrFIIDII.Lit60, runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit20, LList.list2(runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit533, LList.list2(runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit22, LList.Empty, LList.Empty), runtime.callYailPrimitive(MultiplyOp.$St, LList.list2(scrFIIDII.Lit23, z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit24), " is not bound in the current context"), "Unbound Variable") : obj), scrFIIDII.Lit1040, "*")), scrFIIDII.Lit1041), "yyyy-MM-dd"), scrFIIDII.Lit1042), scrFIIDII.Lit62);
            Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(scrFIIDII.Lit66, runtime.$Stthe$Mnnull$Mnvalue$St));
            runtime.addGlobalVarToCurrentFormEnvironment(scrFIIDII.Lit5, runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit533, LList.list2(runtime.callComponentMethod(scrFIIDII.Lit19, scrFIIDII.Lit22, LList.Empty, LList.Empty), runtime.callYailPrimitive(MultiplyOp.$St, LList.list2(scrFIIDII.Lit23, z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(scrFIIDII.Lit24), " is not bound in the current context"), "Unbound Variable") : obj), scrFIIDII.Lit1043, "*")), scrFIIDII.Lit1044));
            return this.$Styail$Mnbreak$St.apply1(Boolean.FALSE);
        }
    }

    public Object Web1$GotText(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        Object objSanitizeComponentData = runtime.sanitizeComponentData(obj);
        Object objSanitizeComponentData2 = runtime.sanitizeComponentData(obj2);
        runtime.sanitizeComponentData(obj3);
        Object objSanitizeComponentData3 = runtime.sanitizeComponentData(obj4);
        runtime.setThisForm();
        ModuleMethod moduleMethod = runtime.yail$Mnequal$Qu;
        if (objSanitizeComponentData2 instanceof Package) {
            objSanitizeComponentData2 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit1013), " is not bound in the current context"), "Unbound Variable");
        }
        if (runtime.callYailPrimitive(moduleMethod, LList.list2(objSanitizeComponentData2, Lit797), Lit1014, "=") != Boolean.FALSE) {
            boolean z = objSanitizeComponentData instanceof Package;
            if (runtime.callYailPrimitive(runtime.string$Mncontains, LList.list2(z ? runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit1015), " is not bound in the current context"), "Unbound Variable") : objSanitizeComponentData, runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("\u0010\u000f\u00171\u001e\u000e\u0019?\u0010\u0001\u0000\b\u0013\u0006\u0001", "yhsbqm"), Lit1016, "deobfuscate text")), Lit1017, "string contains") != Boolean.FALSE) {
                SimpleSymbol simpleSymbol = Lit9;
                if (objSanitizeComponentData3 instanceof Package) {
                    objSanitizeComponentData3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit1018), " is not bound in the current context"), "Unbound Variable");
                }
                runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, objSanitizeComponentData3);
                Continuation continuation = new Continuation(CallContext.getInstance());
                try {
                    frame9 frame9Var = new frame9();
                    frame9Var.$Styail$Mnbreak$St = continuation;
                    Object objYailForRange = runtime.yailForRange(frame9Var.lambda$Fn246, Lit45, Lit812, Lit31);
                    continuation.invoked = true;
                    return objYailForRange;
                } catch (Throwable th) {
                    return Continuation.handleException(th, continuation);
                }
            }
            ModuleMethod moduleMethod2 = runtime.string$Mncontains;
            if (z) {
                objSanitizeComponentData = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit1015), " is not bound in the current context"), "Unbound Variable");
            }
            if (runtime.callYailPrimitive(moduleMethod2, LList.list2(objSanitizeComponentData, runtime.callYailPrimitive(runtime.text$Mndeobfuscate, LList.list2("o-&\r5\u001f\u0000\u0001!(\f\bd\u0016&\u0019)\u0010\u0012\u0004\u0004\nVB\u000b6\u0005<9)\u001f_M8[\u0002,\u0015)Q3\n05", "rqaeppuc"), Lit1045, "deobfuscate text")), Lit1046, "string contains") != Boolean.FALSE) {
                SimpleSymbol simpleSymbol2 = Lit3;
                if (objSanitizeComponentData3 instanceof Package) {
                    objSanitizeComponentData3 = runtime.signalRuntimeError(strings.stringAppend("The variable ", runtime.getDisplayRepresentation(Lit1018), " is not bound in the current context"), "Unbound Variable");
                }
                runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol2, objSanitizeComponentData3);
                return Scheme.applyToArgs.apply1(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit341, runtime.$Stthe$Mnnull$Mnvalue$St));
            }
        }
        return Values.empty;
    }

    static Object lambda248() {
        return runtime.setAndCoerceProperty$Ex(Lit19, Lit1050, Boolean.FALSE, Lit81);
    }

    static Object lambda249() {
        return runtime.setAndCoerceProperty$Ex(Lit19, Lit1050, Boolean.FALSE, Lit81);
    }

    static Object lambda250() {
        return runtime.setAndCoerceProperty$Ex(Lit519, Lit1059, "TinyDBLogin", Lit62);
    }

    static Object lambda251() {
        return runtime.setAndCoerceProperty$Ex(Lit519, Lit1059, "TinyDBLogin", Lit62);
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
        scrFIIDII = this;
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
