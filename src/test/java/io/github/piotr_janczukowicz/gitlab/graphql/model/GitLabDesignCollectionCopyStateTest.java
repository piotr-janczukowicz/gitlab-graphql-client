package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDesignCollectionCopyStateTest extends AbstractOpenStringEnumTest<GitLabDesignCollectionCopyState> {

    GitLabDesignCollectionCopyStateTest() {
        super(
                GitLabDesignCollectionCopyState.class,
                GitLabDesignCollectionCopyState::of,
                GitLabDesignCollectionCopyState::value,
                "unknown-value",
                GitLabDesignCollectionCopyState.UNRECOGNIZED);
    }
}
