package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEgressNodeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;

final class GitLabEgressNodeSelectorImpl implements GitLabEgressNodeSelector {

    private final Cursor cursor;

    GitLabEgressNodeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public BigInteger artifactsEgress() {
        return cursor.requiredScalar("artifactsEgress", LeafType.BIG_INTEGER);
    }

    @Override
    public String date() {
        return cursor.requiredScalar("date", LeafType.STRING);
    }

    @Override
    public BigInteger packagesEgress() {
        return cursor.requiredScalar("packagesEgress", LeafType.BIG_INTEGER);
    }

    @Override
    public BigInteger registryEgress() {
        return cursor.requiredScalar("registryEgress", LeafType.BIG_INTEGER);
    }

    @Override
    public BigInteger repositoryEgress() {
        return cursor.requiredScalar("repositoryEgress", LeafType.BIG_INTEGER);
    }

    @Override
    public BigInteger totalEgress() {
        return cursor.requiredScalar("totalEgress", LeafType.BIG_INTEGER);
    }
}
