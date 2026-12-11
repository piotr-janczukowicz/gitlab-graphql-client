package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceHierarchyUnitsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceUnitSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkforceHierarchySelectorImplTest {

    private static final String RESPONSE = "{" + "\"group\":{\"achievementsPath\": \"x\"}" + "," + "\"id\":\"x\"" + ","
            + "\"units\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabWorkforceHierarchySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.id());
        values.add(selector.units(
                "x",
                Paging.first(1),
                GitLabWorkforceHierarchyUnitsFilterBuilder.builder()
                        .ids(List.of("x"))
                        .build(),
                GitLabWorkforceUnitSelector::id));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabWorkforceHierarchySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.units("x", Paging.first(1), GitLabWorkforceUnitSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkforceHierarchySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkforceHierarchySelectorImpl::new,
                GitLabWorkforceHierarchySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", new Connection<>(List.of("x"), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabWorkforceHierarchySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkforceHierarchySelectorImpl::new,
                GitLabWorkforceHierarchySelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
