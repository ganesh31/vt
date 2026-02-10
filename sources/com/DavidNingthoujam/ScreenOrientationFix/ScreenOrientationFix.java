package com.DavidNingthoujam.ScreenOrientationFix;

import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.UsesContentProviders;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.androidmanifest.ProviderElement;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.AndroidNonvisibleComponent;
import com.google.appinventor.components.runtime.ComponentContainer;

@SimpleObject(external = true)
@DesignerComponent(category = ComponentCategory.EXTENSION, description = "", iconName = "", nonVisible = true, version = 1)
@UsesLibraries(libraries = "")
@UsesContentProviders(providers = {@ProviderElement(authorities = "%packageName%", exported = "false", name = "com.DavidNingthoujam.ScreenOrientationFix.Ori")})
/* loaded from: classes.dex */
public class ScreenOrientationFix extends AndroidNonvisibleComponent {
    public ScreenOrientationFix(ComponentContainer componentContainer) throws IllegalAccessException, IllegalArgumentException {
        super(componentContainer.$form());
        fixer.OriFix(componentContainer.$form());
    }
}
