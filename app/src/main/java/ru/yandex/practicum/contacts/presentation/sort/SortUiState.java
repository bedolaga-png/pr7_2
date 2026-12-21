package ru.yandex.practicum.contacts.presentation.sort;

import androidx.annotation.Nullable;
import ru.yandex.practicum.contacts.presentation.sort.model.SortType;

class SortUiState {

    private boolean isApplyEnable = false;
    @Nullable
    private SortType newSelectedSortType = null;

    public boolean isApplyEnable() {
        return isApplyEnable;
    }

    public void setApplyEnable(boolean applyEnable) {
        isApplyEnable = applyEnable;
    }

    @Nullable
    public SortType getNewSelectedSortType() {
        return newSelectedSortType;
    }

    public void setNewSelectedSortType(@Nullable SortType newSelectedSortType) {
        this.newSelectedSortType = newSelectedSortType;
    }
}
