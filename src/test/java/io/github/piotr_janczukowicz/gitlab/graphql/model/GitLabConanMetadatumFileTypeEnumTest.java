package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabConanMetadatumFileTypeEnumTest extends AbstractOpenStringEnumTest<GitLabConanMetadatumFileTypeEnum> {

    GitLabConanMetadatumFileTypeEnumTest() {
        super(
                GitLabConanMetadatumFileTypeEnum.class,
                GitLabConanMetadatumFileTypeEnum::of,
                GitLabConanMetadatumFileTypeEnum::value,
                "unknown-value",
                GitLabConanMetadatumFileTypeEnum.UNRECOGNIZED);
    }
}
