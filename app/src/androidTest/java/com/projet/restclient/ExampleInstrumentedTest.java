package com.projet.restclient;

import android.content.Context;

import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;

/**
 * Test instrumenté pour vérifier le contexte de l'application.
 * S'exécute sur un appareil Android physique ou virtuel.
 *
 * @see <a href="http://d.android.com/tools/testing">Documentation des tests</a>
 */
@RunWith(AndroidJUnit4.class)
public class TestInstrumenteApplication {

    @Test
    public void verificationContexteApplication() {
        // Obtention du contexte de l'application testée
        Context contexteApp = InstrumentationRegistry.getInstrumentation().getTargetContext();

        // Vérification que le nom du package correspond à celui attendu
        assertEquals("com.projet.restclient", contexteApp.getPackageName());
    }
}