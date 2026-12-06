package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCommitEncodingTest extends AbstractClosedStringEnumTest<GitLabCommitEncoding> {

    GitLabCommitEncodingTest() {
        super(GitLabCommitEncoding.class, GitLabCommitEncoding::of, GitLabCommitEncoding::value, "unknown-value");
    }
}
