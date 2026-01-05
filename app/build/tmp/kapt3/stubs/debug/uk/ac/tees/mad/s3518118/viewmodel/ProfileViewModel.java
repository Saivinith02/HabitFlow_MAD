package uk.ac.tees.mad.s3518118.viewmodel;

import androidx.lifecycle.ViewModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import uk.ac.tees.mad.s3518118.data.repository.AuthRepository;
import uk.ac.tees.mad.s3518118.data.repository.HabitRepository;
import uk.ac.tees.mad.s3518118.ui.screens.sprint5.Achievement;
import java.text.SimpleDateFormat;
import java.util.*;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\b\u0010\u0011\u001a\u00020\u000fH\u0002J\u0006\u0010\u0012\u001a\u00020\u000fR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0013"}, d2 = {"Luk/ac/tees/mad/s3518118/viewmodel/ProfileViewModel;", "Landroidx/lifecycle/ViewModel;", "authRepository", "Luk/ac/tees/mad/s3518118/data/repository/AuthRepository;", "habitRepository", "Luk/ac/tees/mad/s3518118/data/repository/HabitRepository;", "(Luk/ac/tees/mad/s3518118/data/repository/AuthRepository;Luk/ac/tees/mad/s3518118/data/repository/HabitRepository;)V", "_profileState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Luk/ac/tees/mad/s3518118/viewmodel/ProfileState;", "profileState", "Lkotlinx/coroutines/flow/StateFlow;", "getProfileState", "()Lkotlinx/coroutines/flow/StateFlow;", "editProfile", "", "exportData", "loadProfile", "shareProgress", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class ProfileViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final uk.ac.tees.mad.s3518118.data.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull
    private final uk.ac.tees.mad.s3518118.data.repository.HabitRepository habitRepository = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<uk.ac.tees.mad.s3518118.viewmodel.ProfileState> _profileState = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<uk.ac.tees.mad.s3518118.viewmodel.ProfileState> profileState = null;
    
    @javax.inject.Inject
    public ProfileViewModel(@org.jetbrains.annotations.NotNull
    uk.ac.tees.mad.s3518118.data.repository.AuthRepository authRepository, @org.jetbrains.annotations.NotNull
    uk.ac.tees.mad.s3518118.data.repository.HabitRepository habitRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<uk.ac.tees.mad.s3518118.viewmodel.ProfileState> getProfileState() {
        return null;
    }
    
    private final void loadProfile() {
    }
    
    public final void editProfile() {
    }
    
    public final void shareProgress() {
    }
    
    public final void exportData() {
    }
}