package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabBlobViewersTypeTest extends AbstractOpenStringEnumTest<GitLabBlobViewersType> {

    GitLabBlobViewersTypeTest() {
        super(
                GitLabBlobViewersType.class,
                GitLabBlobViewersType::of,
                GitLabBlobViewersType::value,
                "unknown-value",
                GitLabBlobViewersType.UNRECOGNIZED);
    }
}
