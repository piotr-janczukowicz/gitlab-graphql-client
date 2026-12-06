package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitParentNamesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitReferencesContainingBranchesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitReferencesContainingTagsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitReferencesTippingBranchesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitReferencesTippingTagsFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCommitReferencesSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"containingBranches\":{\"names\": [\"x\"]}" + "," + "\"containingTags\":{\"names\": [\"x\"]}" + ","
                    + "\"tippingBranches\":{\"names\": [\"x\"]}" + "," + "\"tippingTags\":{\"names\": [\"x\"]}" + "}";

    private static List<Object> readWithArguments(final GitLabCommitReferencesSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.containingBranches(
                GitLabCommitReferencesContainingBranchesFilterBuilder.builder()
                        .excludeTipped(true)
                        .limit(1)
                        .build(),
                GitLabCommitParentNamesSelector::names));
        values.add(selector.containingTags(
                GitLabCommitReferencesContainingTagsFilterBuilder.builder()
                        .excludeTipped(true)
                        .limit(1)
                        .build(),
                GitLabCommitParentNamesSelector::names));
        values.add(selector.tippingBranches(
                GitLabCommitReferencesTippingBranchesFilterBuilder.builder()
                        .limit(1)
                        .build(),
                GitLabCommitParentNamesSelector::names));
        values.add(selector.tippingTags(
                GitLabCommitReferencesTippingTagsFilterBuilder.builder()
                        .limit(1)
                        .build(),
                GitLabCommitParentNamesSelector::names));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabCommitReferencesSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.containingBranches(GitLabCommitParentNamesSelector::names));
        values.add(selector.containingTags(GitLabCommitParentNamesSelector::names));
        values.add(selector.tippingBranches(GitLabCommitParentNamesSelector::names));
        values.add(selector.tippingTags(GitLabCommitParentNamesSelector::names));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCommitReferencesSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCommitReferencesSelectorImpl::new,
                GitLabCommitReferencesSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), List.of("x"), List.of("x"), List.of("x"));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabCommitReferencesSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCommitReferencesSelectorImpl::new,
                GitLabCommitReferencesSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(List.of("x"), List.of("x"), List.of("x"), List.of("x"));
    }
}
