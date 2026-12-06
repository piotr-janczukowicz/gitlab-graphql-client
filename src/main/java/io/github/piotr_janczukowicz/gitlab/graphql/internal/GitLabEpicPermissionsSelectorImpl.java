package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabEpicPermissionsSelectorImpl implements GitLabEpicPermissionsSelector {

    private final Cursor cursor;

    GitLabEpicPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean adminEpic() {
        return cursor.requiredScalar("adminEpic", LeafType.BOOLEAN);
    }

    @Override
    public boolean adminEpicRelation() {
        return cursor.requiredScalar("adminEpicRelation", LeafType.BOOLEAN);
    }

    @Override
    public boolean awardEmoji() {
        return cursor.requiredScalar("awardEmoji", LeafType.BOOLEAN);
    }

    @Override
    public boolean createEpic() {
        return cursor.requiredScalar("createEpic", LeafType.BOOLEAN);
    }

    @Override
    public boolean createNote() {
        return cursor.requiredScalar("createNote", LeafType.BOOLEAN);
    }

    @Override
    public boolean destroyEpic() {
        return cursor.requiredScalar("destroyEpic", LeafType.BOOLEAN);
    }

    @Override
    public boolean readEpic() {
        return cursor.requiredScalar("readEpic", LeafType.BOOLEAN);
    }

    @Override
    public boolean readEpicIid() {
        return cursor.requiredScalar("readEpicIid", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateEpic() {
        return cursor.requiredScalar("updateEpic", LeafType.BOOLEAN);
    }
}
