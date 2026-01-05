package uk.ac.tees.mad.s3518118.ui.screens.sprint2;

import androidx.compose.foundation.layout.*;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import uk.ac.tees.mad.s3518118.data.model.Habit;
import uk.ac.tees.mad.s3518118.utils.LocationTracker;
import uk.ac.tees.mad.s3518118.utils.MotionTracker;
import uk.ac.tees.mad.s3518118.viewmodel.HabitViewModel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u001aF\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007\u001a2\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0015\u0010\u0016\u001a\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u001a"}, d2 = {"ActivityTrackingScreen", "", "habit", "Luk/ac/tees/mad/s3518118/data/model/Habit;", "onComplete", "Lkotlin/Function0;", "onCancel", "locationTracker", "Luk/ac/tees/mad/s3518118/utils/LocationTracker;", "motionTracker", "Luk/ac/tees/mad/s3518118/utils/MotionTracker;", "viewModel", "Luk/ac/tees/mad/s3518118/viewmodel/HabitViewModel;", "StatCard", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "value", "", "label", "color", "Landroidx/compose/ui/graphics/Color;", "StatCard-g2O1Hgs", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;J)V", "formatTime", "seconds", "", "app_debug"})
public final class ActivityTrackingScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable
    public static final void ActivityTrackingScreen(@org.jetbrains.annotations.NotNull
    uk.ac.tees.mad.s3518118.data.model.Habit habit, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onComplete, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onCancel, @org.jetbrains.annotations.NotNull
    uk.ac.tees.mad.s3518118.utils.LocationTracker locationTracker, @org.jetbrains.annotations.NotNull
    uk.ac.tees.mad.s3518118.utils.MotionTracker motionTracker, @org.jetbrains.annotations.NotNull
    uk.ac.tees.mad.s3518118.viewmodel.HabitViewModel viewModel) {
    }
    
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String formatTime(int seconds) {
        return null;
    }
}