package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabMergeabilityCheckIdentifierTest extends AbstractOpenStringEnumTest<GitLabMergeabilityCheckIdentifier> {

    GitLabMergeabilityCheckIdentifierTest() {
        super(
                GitLabMergeabilityCheckIdentifier.class,
                GitLabMergeabilityCheckIdentifier::of,
                GitLabMergeabilityCheckIdentifier::value,
                "unknown-value",
                GitLabMergeabilityCheckIdentifier.UNRECOGNIZED);
    }
}
