package com.google.firebase.auth.api.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.firebase_auth.zzfy;
import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.EmailAuthCredential;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.UserProfileChangeRequest;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* compiled from: com.google.firebase:firebase-auth@@19.3.0 */
/* loaded from: classes2.dex */
public abstract class zzes extends com.google.android.gms.internal.firebase_auth.zza implements zzep {
    public zzes() {
        super("com.google.firebase.auth.api.internal.IFirebaseAuthService");
    }

    @Override // com.google.android.gms.internal.firebase_auth.zza
    protected final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        zzeo zzeqVar = null;
        switch (i) {
            case 1:
                String string = parcel.readString();
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface;
                    } else {
                        zzeqVar = new zzeq(strongBinder);
                    }
                }
                zza(string, zzeqVar);
                break;
            case 2:
                String string2 = parcel.readString();
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface2 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface2;
                    } else {
                        zzeqVar = new zzeq(strongBinder2);
                    }
                }
                zzb(string2, zzeqVar);
                break;
            case 3:
                zzfy zzfyVar = (zzfy) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, zzfy.CREATOR);
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface3 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface3;
                    } else {
                        zzeqVar = new zzeq(strongBinder3);
                    }
                }
                zza(zzfyVar, zzeqVar);
                break;
            case 4:
                String string3 = parcel.readString();
                UserProfileChangeRequest userProfileChangeRequest = (UserProfileChangeRequest) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, UserProfileChangeRequest.CREATOR);
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface4 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface4;
                    } else {
                        zzeqVar = new zzeq(strongBinder4);
                    }
                }
                zza(string3, userProfileChangeRequest, zzeqVar);
                break;
            case 5:
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface5 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface5;
                    } else {
                        zzeqVar = new zzeq(strongBinder5);
                    }
                }
                zza(string4, string5, zzeqVar);
                break;
            case 6:
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface6 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface6;
                    } else {
                        zzeqVar = new zzeq(strongBinder6);
                    }
                }
                zzb(string6, string7, zzeqVar);
                break;
            case 7:
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface7 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface7;
                    } else {
                        zzeqVar = new zzeq(strongBinder7);
                    }
                }
                zzc(string8, string9, zzeqVar);
                break;
            case 8:
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface8 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface8;
                    } else {
                        zzeqVar = new zzeq(strongBinder8);
                    }
                }
                zzd(string10, string11, zzeqVar);
                break;
            case 9:
                String string12 = parcel.readString();
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface9 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface9;
                    } else {
                        zzeqVar = new zzeq(strongBinder9);
                    }
                }
                zzc(string12, zzeqVar);
                break;
            case 10:
                String string13 = parcel.readString();
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface10 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface10;
                    } else {
                        zzeqVar = new zzeq(strongBinder10);
                    }
                }
                zzd(string13, zzeqVar);
                break;
            case 11:
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface11 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface11;
                    } else {
                        zzeqVar = new zzeq(strongBinder11);
                    }
                }
                zza(string14, string15, string16, zzeqVar);
                break;
            case 12:
                String string17 = parcel.readString();
                zzfy zzfyVar2 = (zzfy) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, zzfy.CREATOR);
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface12 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface12;
                    } else {
                        zzeqVar = new zzeq(strongBinder12);
                    }
                }
                zza(string17, zzfyVar2, zzeqVar);
                break;
            case 13:
                String string18 = parcel.readString();
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface13 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface13;
                    } else {
                        zzeqVar = new zzeq(strongBinder13);
                    }
                }
                zze(string18, zzeqVar);
                break;
            case 14:
                String string19 = parcel.readString();
                String string20 = parcel.readString();
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface14 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface14;
                    } else {
                        zzeqVar = new zzeq(strongBinder14);
                    }
                }
                zze(string19, string20, zzeqVar);
                break;
            case 15:
                String string21 = parcel.readString();
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface15 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface15;
                    } else {
                        zzeqVar = new zzeq(strongBinder15);
                    }
                }
                zzf(string21, zzeqVar);
                break;
            case 16:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface16 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface16;
                    } else {
                        zzeqVar = new zzeq(strongBinder16);
                    }
                }
                zza(zzeqVar);
                break;
            case 17:
                String string22 = parcel.readString();
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface17 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface17;
                    } else {
                        zzeqVar = new zzeq(strongBinder17);
                    }
                }
                zzg(string22, zzeqVar);
                break;
            case 18:
                String string23 = parcel.readString();
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface18 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface18;
                    } else {
                        zzeqVar = new zzeq(strongBinder18);
                    }
                }
                zzh(string23, zzeqVar);
                break;
            case 19:
                String string24 = parcel.readString();
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface19 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface19;
                    } else {
                        zzeqVar = new zzeq(strongBinder19);
                    }
                }
                zzi(string24, zzeqVar);
                break;
            case 20:
                String string25 = parcel.readString();
                IBinder strongBinder20 = parcel.readStrongBinder();
                if (strongBinder20 != null) {
                    IInterface iInterfaceQueryLocalInterface20 = strongBinder20.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface20 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface20;
                    } else {
                        zzeqVar = new zzeq(strongBinder20);
                    }
                }
                zzj(string25, zzeqVar);
                break;
            case 21:
                String string26 = parcel.readString();
                String string27 = parcel.readString();
                IBinder strongBinder21 = parcel.readStrongBinder();
                if (strongBinder21 != null) {
                    IInterface iInterfaceQueryLocalInterface21 = strongBinder21.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface21 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface21;
                    } else {
                        zzeqVar = new zzeq(strongBinder21);
                    }
                }
                zzf(string26, string27, zzeqVar);
                break;
            case 22:
                com.google.android.gms.internal.firebase_auth.zzfr zzfrVar = (com.google.android.gms.internal.firebase_auth.zzfr) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzfr.CREATOR);
                IBinder strongBinder22 = parcel.readStrongBinder();
                if (strongBinder22 != null) {
                    IInterface iInterfaceQueryLocalInterface22 = strongBinder22.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface22 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface22;
                    } else {
                        zzeqVar = new zzeq(strongBinder22);
                    }
                }
                zza(zzfrVar, zzeqVar);
                break;
            case 23:
                PhoneAuthCredential phoneAuthCredential = (PhoneAuthCredential) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, PhoneAuthCredential.CREATOR);
                IBinder strongBinder23 = parcel.readStrongBinder();
                if (strongBinder23 != null) {
                    IInterface iInterfaceQueryLocalInterface23 = strongBinder23.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface23 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface23;
                    } else {
                        zzeqVar = new zzeq(strongBinder23);
                    }
                }
                zza(phoneAuthCredential, zzeqVar);
                break;
            case 24:
                String string28 = parcel.readString();
                PhoneAuthCredential phoneAuthCredential2 = (PhoneAuthCredential) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, PhoneAuthCredential.CREATOR);
                IBinder strongBinder24 = parcel.readStrongBinder();
                if (strongBinder24 != null) {
                    IInterface iInterfaceQueryLocalInterface24 = strongBinder24.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface24 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface24;
                    } else {
                        zzeqVar = new zzeq(strongBinder24);
                    }
                }
                zza(string28, phoneAuthCredential2, zzeqVar);
                break;
            case 25:
                String string29 = parcel.readString();
                ActionCodeSettings actionCodeSettings = (ActionCodeSettings) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, ActionCodeSettings.CREATOR);
                IBinder strongBinder25 = parcel.readStrongBinder();
                if (strongBinder25 != null) {
                    IInterface iInterfaceQueryLocalInterface25 = strongBinder25.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface25 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface25;
                    } else {
                        zzeqVar = new zzeq(strongBinder25);
                    }
                }
                zza(string29, actionCodeSettings, zzeqVar);
                break;
            case 26:
                String string30 = parcel.readString();
                ActionCodeSettings actionCodeSettings2 = (ActionCodeSettings) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, ActionCodeSettings.CREATOR);
                IBinder strongBinder26 = parcel.readStrongBinder();
                if (strongBinder26 != null) {
                    IInterface iInterfaceQueryLocalInterface26 = strongBinder26.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface26 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface26;
                    } else {
                        zzeqVar = new zzeq(strongBinder26);
                    }
                }
                zzb(string30, actionCodeSettings2, zzeqVar);
                break;
            case 27:
                String string31 = parcel.readString();
                IBinder strongBinder27 = parcel.readStrongBinder();
                if (strongBinder27 != null) {
                    IInterface iInterfaceQueryLocalInterface27 = strongBinder27.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface27 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface27;
                    } else {
                        zzeqVar = new zzeq(strongBinder27);
                    }
                }
                zzk(string31, zzeqVar);
                break;
            case 28:
                String string32 = parcel.readString();
                ActionCodeSettings actionCodeSettings3 = (ActionCodeSettings) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, ActionCodeSettings.CREATOR);
                IBinder strongBinder28 = parcel.readStrongBinder();
                if (strongBinder28 != null) {
                    IInterface iInterfaceQueryLocalInterface28 = strongBinder28.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface28 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface28;
                    } else {
                        zzeqVar = new zzeq(strongBinder28);
                    }
                }
                zzc(string32, actionCodeSettings3, zzeqVar);
                break;
            case 29:
                EmailAuthCredential emailAuthCredential = (EmailAuthCredential) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, EmailAuthCredential.CREATOR);
                IBinder strongBinder29 = parcel.readStrongBinder();
                if (strongBinder29 != null) {
                    IInterface iInterfaceQueryLocalInterface29 = strongBinder29.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                    if (iInterfaceQueryLocalInterface29 instanceof zzeo) {
                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface29;
                    } else {
                        zzeqVar = new zzeq(strongBinder29);
                    }
                }
                zza(emailAuthCredential, zzeqVar);
                break;
            default:
                switch (i) {
                    case 101:
                        com.google.android.gms.internal.firebase_auth.zzcn zzcnVar = (com.google.android.gms.internal.firebase_auth.zzcn) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzcn.CREATOR);
                        IBinder strongBinder30 = parcel.readStrongBinder();
                        if (strongBinder30 != null) {
                            IInterface iInterfaceQueryLocalInterface30 = strongBinder30.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                            if (iInterfaceQueryLocalInterface30 instanceof zzeo) {
                                zzeqVar = (zzeo) iInterfaceQueryLocalInterface30;
                            } else {
                                zzeqVar = new zzeq(strongBinder30);
                            }
                        }
                        zza(zzcnVar, zzeqVar);
                        break;
                    case 102:
                        com.google.android.gms.internal.firebase_auth.zzdl zzdlVar = (com.google.android.gms.internal.firebase_auth.zzdl) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdl.CREATOR);
                        IBinder strongBinder31 = parcel.readStrongBinder();
                        if (strongBinder31 != null) {
                            IInterface iInterfaceQueryLocalInterface31 = strongBinder31.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                            if (iInterfaceQueryLocalInterface31 instanceof zzeo) {
                                zzeqVar = (zzeo) iInterfaceQueryLocalInterface31;
                            } else {
                                zzeqVar = new zzeq(strongBinder31);
                            }
                        }
                        zza(zzdlVar, zzeqVar);
                        break;
                    case 103:
                        com.google.android.gms.internal.firebase_auth.zzdj zzdjVar = (com.google.android.gms.internal.firebase_auth.zzdj) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdj.CREATOR);
                        IBinder strongBinder32 = parcel.readStrongBinder();
                        if (strongBinder32 != null) {
                            IInterface iInterfaceQueryLocalInterface32 = strongBinder32.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                            if (iInterfaceQueryLocalInterface32 instanceof zzeo) {
                                zzeqVar = (zzeo) iInterfaceQueryLocalInterface32;
                            } else {
                                zzeqVar = new zzeq(strongBinder32);
                            }
                        }
                        zza(zzdjVar, zzeqVar);
                        break;
                    case 104:
                        com.google.android.gms.internal.firebase_auth.zzed zzedVar = (com.google.android.gms.internal.firebase_auth.zzed) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzed.CREATOR);
                        IBinder strongBinder33 = parcel.readStrongBinder();
                        if (strongBinder33 != null) {
                            IInterface iInterfaceQueryLocalInterface33 = strongBinder33.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                            if (iInterfaceQueryLocalInterface33 instanceof zzeo) {
                                zzeqVar = (zzeo) iInterfaceQueryLocalInterface33;
                            } else {
                                zzeqVar = new zzeq(strongBinder33);
                            }
                        }
                        zza(zzedVar, zzeqVar);
                        break;
                    case 105:
                        com.google.android.gms.internal.firebase_auth.zzbx zzbxVar = (com.google.android.gms.internal.firebase_auth.zzbx) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzbx.CREATOR);
                        IBinder strongBinder34 = parcel.readStrongBinder();
                        if (strongBinder34 != null) {
                            IInterface iInterfaceQueryLocalInterface34 = strongBinder34.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                            if (iInterfaceQueryLocalInterface34 instanceof zzeo) {
                                zzeqVar = (zzeo) iInterfaceQueryLocalInterface34;
                            } else {
                                zzeqVar = new zzeq(strongBinder34);
                            }
                        }
                        zza(zzbxVar, zzeqVar);
                        break;
                    case 106:
                        com.google.android.gms.internal.firebase_auth.zzbz zzbzVar = (com.google.android.gms.internal.firebase_auth.zzbz) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzbz.CREATOR);
                        IBinder strongBinder35 = parcel.readStrongBinder();
                        if (strongBinder35 != null) {
                            IInterface iInterfaceQueryLocalInterface35 = strongBinder35.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                            if (iInterfaceQueryLocalInterface35 instanceof zzeo) {
                                zzeqVar = (zzeo) iInterfaceQueryLocalInterface35;
                            } else {
                                zzeqVar = new zzeq(strongBinder35);
                            }
                        }
                        zza(zzbzVar, zzeqVar);
                        break;
                    case 107:
                        com.google.android.gms.internal.firebase_auth.zzcf zzcfVar = (com.google.android.gms.internal.firebase_auth.zzcf) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzcf.CREATOR);
                        IBinder strongBinder36 = parcel.readStrongBinder();
                        if (strongBinder36 != null) {
                            IInterface iInterfaceQueryLocalInterface36 = strongBinder36.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                            if (iInterfaceQueryLocalInterface36 instanceof zzeo) {
                                zzeqVar = (zzeo) iInterfaceQueryLocalInterface36;
                            } else {
                                zzeqVar = new zzeq(strongBinder36);
                            }
                        }
                        zza(zzcfVar, zzeqVar);
                        break;
                    case 108:
                        com.google.android.gms.internal.firebase_auth.zzdn zzdnVar = (com.google.android.gms.internal.firebase_auth.zzdn) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdn.CREATOR);
                        IBinder strongBinder37 = parcel.readStrongBinder();
                        if (strongBinder37 != null) {
                            IInterface iInterfaceQueryLocalInterface37 = strongBinder37.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                            if (iInterfaceQueryLocalInterface37 instanceof zzeo) {
                                zzeqVar = (zzeo) iInterfaceQueryLocalInterface37;
                            } else {
                                zzeqVar = new zzeq(strongBinder37);
                            }
                        }
                        zza(zzdnVar, zzeqVar);
                        break;
                    case 109:
                        com.google.android.gms.internal.firebase_auth.zzcp zzcpVar = (com.google.android.gms.internal.firebase_auth.zzcp) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzcp.CREATOR);
                        IBinder strongBinder38 = parcel.readStrongBinder();
                        if (strongBinder38 != null) {
                            IInterface iInterfaceQueryLocalInterface38 = strongBinder38.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                            if (iInterfaceQueryLocalInterface38 instanceof zzeo) {
                                zzeqVar = (zzeo) iInterfaceQueryLocalInterface38;
                            } else {
                                zzeqVar = new zzeq(strongBinder38);
                            }
                        }
                        zza(zzcpVar, zzeqVar);
                        break;
                    default:
                        switch (i) {
                            case 111:
                                com.google.android.gms.internal.firebase_auth.zzcr zzcrVar = (com.google.android.gms.internal.firebase_auth.zzcr) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzcr.CREATOR);
                                IBinder strongBinder39 = parcel.readStrongBinder();
                                if (strongBinder39 != null) {
                                    IInterface iInterfaceQueryLocalInterface39 = strongBinder39.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                    if (iInterfaceQueryLocalInterface39 instanceof zzeo) {
                                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface39;
                                    } else {
                                        zzeqVar = new zzeq(strongBinder39);
                                    }
                                }
                                zza(zzcrVar, zzeqVar);
                                break;
                            case 112:
                                com.google.android.gms.internal.firebase_auth.zzct zzctVar = (com.google.android.gms.internal.firebase_auth.zzct) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzct.CREATOR);
                                IBinder strongBinder40 = parcel.readStrongBinder();
                                if (strongBinder40 != null) {
                                    IInterface iInterfaceQueryLocalInterface40 = strongBinder40.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                    if (iInterfaceQueryLocalInterface40 instanceof zzeo) {
                                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface40;
                                    } else {
                                        zzeqVar = new zzeq(strongBinder40);
                                    }
                                }
                                zza(zzctVar, zzeqVar);
                                break;
                            case 113:
                                com.google.android.gms.internal.firebase_auth.zzdz zzdzVar = (com.google.android.gms.internal.firebase_auth.zzdz) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdz.CREATOR);
                                IBinder strongBinder41 = parcel.readStrongBinder();
                                if (strongBinder41 != null) {
                                    IInterface iInterfaceQueryLocalInterface41 = strongBinder41.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                    if (iInterfaceQueryLocalInterface41 instanceof zzeo) {
                                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface41;
                                    } else {
                                        zzeqVar = new zzeq(strongBinder41);
                                    }
                                }
                                zza(zzdzVar, zzeqVar);
                                break;
                            case 114:
                                com.google.android.gms.internal.firebase_auth.zzeb zzebVar = (com.google.android.gms.internal.firebase_auth.zzeb) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzeb.CREATOR);
                                IBinder strongBinder42 = parcel.readStrongBinder();
                                if (strongBinder42 != null) {
                                    IInterface iInterfaceQueryLocalInterface42 = strongBinder42.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                    if (iInterfaceQueryLocalInterface42 instanceof zzeo) {
                                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface42;
                                    } else {
                                        zzeqVar = new zzeq(strongBinder42);
                                    }
                                }
                                zza(zzebVar, zzeqVar);
                                break;
                            case 115:
                                com.google.android.gms.internal.firebase_auth.zzcx zzcxVar = (com.google.android.gms.internal.firebase_auth.zzcx) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzcx.CREATOR);
                                IBinder strongBinder43 = parcel.readStrongBinder();
                                if (strongBinder43 != null) {
                                    IInterface iInterfaceQueryLocalInterface43 = strongBinder43.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                    if (iInterfaceQueryLocalInterface43 instanceof zzeo) {
                                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface43;
                                    } else {
                                        zzeqVar = new zzeq(strongBinder43);
                                    }
                                }
                                zza(zzcxVar, zzeqVar);
                                break;
                            case 116:
                                com.google.android.gms.internal.firebase_auth.zzdh zzdhVar = (com.google.android.gms.internal.firebase_auth.zzdh) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdh.CREATOR);
                                IBinder strongBinder44 = parcel.readStrongBinder();
                                if (strongBinder44 != null) {
                                    IInterface iInterfaceQueryLocalInterface44 = strongBinder44.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                    if (iInterfaceQueryLocalInterface44 instanceof zzeo) {
                                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface44;
                                    } else {
                                        zzeqVar = new zzeq(strongBinder44);
                                    }
                                }
                                zza(zzdhVar, zzeqVar);
                                break;
                            case 117:
                                com.google.android.gms.internal.firebase_auth.zzch zzchVar = (com.google.android.gms.internal.firebase_auth.zzch) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzch.CREATOR);
                                IBinder strongBinder45 = parcel.readStrongBinder();
                                if (strongBinder45 != null) {
                                    IInterface iInterfaceQueryLocalInterface45 = strongBinder45.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                    if (iInterfaceQueryLocalInterface45 instanceof zzeo) {
                                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface45;
                                    } else {
                                        zzeqVar = new zzeq(strongBinder45);
                                    }
                                }
                                zza(zzchVar, zzeqVar);
                                break;
                            default:
                                switch (i) {
                                    case 119:
                                        com.google.android.gms.internal.firebase_auth.zzcb zzcbVar = (com.google.android.gms.internal.firebase_auth.zzcb) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzcb.CREATOR);
                                        IBinder strongBinder46 = parcel.readStrongBinder();
                                        if (strongBinder46 != null) {
                                            IInterface iInterfaceQueryLocalInterface46 = strongBinder46.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                            if (iInterfaceQueryLocalInterface46 instanceof zzeo) {
                                                zzeqVar = (zzeo) iInterfaceQueryLocalInterface46;
                                            } else {
                                                zzeqVar = new zzeq(strongBinder46);
                                            }
                                        }
                                        zza(zzcbVar, zzeqVar);
                                        break;
                                    case 120:
                                        com.google.android.gms.internal.firebase_auth.zzbw zzbwVar = (com.google.android.gms.internal.firebase_auth.zzbw) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzbw.CREATOR);
                                        IBinder strongBinder47 = parcel.readStrongBinder();
                                        if (strongBinder47 != null) {
                                            IInterface iInterfaceQueryLocalInterface47 = strongBinder47.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                            if (iInterfaceQueryLocalInterface47 instanceof zzeo) {
                                                zzeqVar = (zzeo) iInterfaceQueryLocalInterface47;
                                            } else {
                                                zzeqVar = new zzeq(strongBinder47);
                                            }
                                        }
                                        zza(zzbwVar, zzeqVar);
                                        break;
                                    case 121:
                                        com.google.android.gms.internal.firebase_auth.zzcd zzcdVar = (com.google.android.gms.internal.firebase_auth.zzcd) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzcd.CREATOR);
                                        IBinder strongBinder48 = parcel.readStrongBinder();
                                        if (strongBinder48 != null) {
                                            IInterface iInterfaceQueryLocalInterface48 = strongBinder48.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                            if (iInterfaceQueryLocalInterface48 instanceof zzeo) {
                                                zzeqVar = (zzeo) iInterfaceQueryLocalInterface48;
                                            } else {
                                                zzeqVar = new zzeq(strongBinder48);
                                            }
                                        }
                                        zza(zzcdVar, zzeqVar);
                                        break;
                                    case 122:
                                        com.google.android.gms.internal.firebase_auth.zzdd zzddVar = (com.google.android.gms.internal.firebase_auth.zzdd) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdd.CREATOR);
                                        IBinder strongBinder49 = parcel.readStrongBinder();
                                        if (strongBinder49 != null) {
                                            IInterface iInterfaceQueryLocalInterface49 = strongBinder49.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                            if (iInterfaceQueryLocalInterface49 instanceof zzeo) {
                                                zzeqVar = (zzeo) iInterfaceQueryLocalInterface49;
                                            } else {
                                                zzeqVar = new zzeq(strongBinder49);
                                            }
                                        }
                                        zza(zzddVar, zzeqVar);
                                        break;
                                    case 123:
                                        com.google.android.gms.internal.firebase_auth.zzdr zzdrVar = (com.google.android.gms.internal.firebase_auth.zzdr) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdr.CREATOR);
                                        IBinder strongBinder50 = parcel.readStrongBinder();
                                        if (strongBinder50 != null) {
                                            IInterface iInterfaceQueryLocalInterface50 = strongBinder50.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                            if (iInterfaceQueryLocalInterface50 instanceof zzeo) {
                                                zzeqVar = (zzeo) iInterfaceQueryLocalInterface50;
                                            } else {
                                                zzeqVar = new zzeq(strongBinder50);
                                            }
                                        }
                                        zza(zzdrVar, zzeqVar);
                                        break;
                                    case 124:
                                        com.google.android.gms.internal.firebase_auth.zzcv zzcvVar = (com.google.android.gms.internal.firebase_auth.zzcv) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzcv.CREATOR);
                                        IBinder strongBinder51 = parcel.readStrongBinder();
                                        if (strongBinder51 != null) {
                                            IInterface iInterfaceQueryLocalInterface51 = strongBinder51.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                            if (iInterfaceQueryLocalInterface51 instanceof zzeo) {
                                                zzeqVar = (zzeo) iInterfaceQueryLocalInterface51;
                                            } else {
                                                zzeqVar = new zzeq(strongBinder51);
                                            }
                                        }
                                        zza(zzcvVar, zzeqVar);
                                        break;
                                    default:
                                        switch (i) {
                                            case 126:
                                                com.google.android.gms.internal.firebase_auth.zzcz zzczVar = (com.google.android.gms.internal.firebase_auth.zzcz) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzcz.CREATOR);
                                                IBinder strongBinder52 = parcel.readStrongBinder();
                                                if (strongBinder52 != null) {
                                                    IInterface iInterfaceQueryLocalInterface52 = strongBinder52.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                                    if (iInterfaceQueryLocalInterface52 instanceof zzeo) {
                                                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface52;
                                                    } else {
                                                        zzeqVar = new zzeq(strongBinder52);
                                                    }
                                                }
                                                zza(zzczVar, zzeqVar);
                                                break;
                                            case WorkQueueKt.MASK /* 127 */:
                                                com.google.android.gms.internal.firebase_auth.zzdf zzdfVar = (com.google.android.gms.internal.firebase_auth.zzdf) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdf.CREATOR);
                                                IBinder strongBinder53 = parcel.readStrongBinder();
                                                if (strongBinder53 != null) {
                                                    IInterface iInterfaceQueryLocalInterface53 = strongBinder53.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                                    if (iInterfaceQueryLocalInterface53 instanceof zzeo) {
                                                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface53;
                                                    } else {
                                                        zzeqVar = new zzeq(strongBinder53);
                                                    }
                                                }
                                                zza(zzdfVar, zzeqVar);
                                                break;
                                            case 128:
                                                com.google.android.gms.internal.firebase_auth.zzdb zzdbVar = (com.google.android.gms.internal.firebase_auth.zzdb) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdb.CREATOR);
                                                IBinder strongBinder54 = parcel.readStrongBinder();
                                                if (strongBinder54 != null) {
                                                    IInterface iInterfaceQueryLocalInterface54 = strongBinder54.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                                    if (iInterfaceQueryLocalInterface54 instanceof zzeo) {
                                                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface54;
                                                    } else {
                                                        zzeqVar = new zzeq(strongBinder54);
                                                    }
                                                }
                                                zza(zzdbVar, zzeqVar);
                                                break;
                                            case 129:
                                                com.google.android.gms.internal.firebase_auth.zzdp zzdpVar = (com.google.android.gms.internal.firebase_auth.zzdp) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdp.CREATOR);
                                                IBinder strongBinder55 = parcel.readStrongBinder();
                                                if (strongBinder55 != null) {
                                                    IInterface iInterfaceQueryLocalInterface55 = strongBinder55.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                                    if (iInterfaceQueryLocalInterface55 instanceof zzeo) {
                                                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface55;
                                                    } else {
                                                        zzeqVar = new zzeq(strongBinder55);
                                                    }
                                                }
                                                zza(zzdpVar, zzeqVar);
                                                break;
                                            case 130:
                                                com.google.android.gms.internal.firebase_auth.zzdt zzdtVar = (com.google.android.gms.internal.firebase_auth.zzdt) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdt.CREATOR);
                                                IBinder strongBinder56 = parcel.readStrongBinder();
                                                if (strongBinder56 != null) {
                                                    IInterface iInterfaceQueryLocalInterface56 = strongBinder56.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                                    if (iInterfaceQueryLocalInterface56 instanceof zzeo) {
                                                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface56;
                                                    } else {
                                                        zzeqVar = new zzeq(strongBinder56);
                                                    }
                                                }
                                                zza(zzdtVar, zzeqVar);
                                                break;
                                            case 131:
                                                com.google.android.gms.internal.firebase_auth.zzdx zzdxVar = (com.google.android.gms.internal.firebase_auth.zzdx) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdx.CREATOR);
                                                IBinder strongBinder57 = parcel.readStrongBinder();
                                                if (strongBinder57 != null) {
                                                    IInterface iInterfaceQueryLocalInterface57 = strongBinder57.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                                    if (iInterfaceQueryLocalInterface57 instanceof zzeo) {
                                                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface57;
                                                    } else {
                                                        zzeqVar = new zzeq(strongBinder57);
                                                    }
                                                }
                                                zza(zzdxVar, zzeqVar);
                                                break;
                                            case 132:
                                                com.google.android.gms.internal.firebase_auth.zzcj zzcjVar = (com.google.android.gms.internal.firebase_auth.zzcj) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzcj.CREATOR);
                                                IBinder strongBinder58 = parcel.readStrongBinder();
                                                if (strongBinder58 != null) {
                                                    IInterface iInterfaceQueryLocalInterface58 = strongBinder58.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                                    if (iInterfaceQueryLocalInterface58 instanceof zzeo) {
                                                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface58;
                                                    } else {
                                                        zzeqVar = new zzeq(strongBinder58);
                                                    }
                                                }
                                                zza(zzcjVar, zzeqVar);
                                                break;
                                            case 133:
                                                com.google.android.gms.internal.firebase_auth.zzdv zzdvVar = (com.google.android.gms.internal.firebase_auth.zzdv) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzdv.CREATOR);
                                                IBinder strongBinder59 = parcel.readStrongBinder();
                                                if (strongBinder59 != null) {
                                                    IInterface iInterfaceQueryLocalInterface59 = strongBinder59.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                                    if (iInterfaceQueryLocalInterface59 instanceof zzeo) {
                                                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface59;
                                                    } else {
                                                        zzeqVar = new zzeq(strongBinder59);
                                                    }
                                                }
                                                zza(zzdvVar, zzeqVar);
                                                break;
                                            case 134:
                                                com.google.android.gms.internal.firebase_auth.zzcl zzclVar = (com.google.android.gms.internal.firebase_auth.zzcl) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzcl.CREATOR);
                                                IBinder strongBinder60 = parcel.readStrongBinder();
                                                if (strongBinder60 != null) {
                                                    IInterface iInterfaceQueryLocalInterface60 = strongBinder60.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                                    if (iInterfaceQueryLocalInterface60 instanceof zzeo) {
                                                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface60;
                                                    } else {
                                                        zzeqVar = new zzeq(strongBinder60);
                                                    }
                                                }
                                                zza(zzclVar, zzeqVar);
                                                break;
                                            case 135:
                                                com.google.android.gms.internal.firebase_auth.zzef zzefVar = (com.google.android.gms.internal.firebase_auth.zzef) com.google.android.gms.internal.firebase_auth.zzd.zza(parcel, com.google.android.gms.internal.firebase_auth.zzef.CREATOR);
                                                IBinder strongBinder61 = parcel.readStrongBinder();
                                                if (strongBinder61 != null) {
                                                    IInterface iInterfaceQueryLocalInterface61 = strongBinder61.queryLocalInterface("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
                                                    if (iInterfaceQueryLocalInterface61 instanceof zzeo) {
                                                        zzeqVar = (zzeo) iInterfaceQueryLocalInterface61;
                                                    } else {
                                                        zzeqVar = new zzeq(strongBinder61);
                                                    }
                                                }
                                                zza(zzefVar, zzeqVar);
                                                break;
                                            default:
                                                return false;
                                        }
                                }
                        }
                }
        }
        parcel2.writeNoException();
        return true;
    }
}
