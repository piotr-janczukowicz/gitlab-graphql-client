package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSnippetBlobActionEnumTest extends AbstractClosedStringEnumTest<GitLabSnippetBlobActionEnum> {

    GitLabSnippetBlobActionEnumTest() {
        super(
                GitLabSnippetBlobActionEnum.class,
                GitLabSnippetBlobActionEnum::of,
                GitLabSnippetBlobActionEnum::value,
                "unknown-value");
    }
}
