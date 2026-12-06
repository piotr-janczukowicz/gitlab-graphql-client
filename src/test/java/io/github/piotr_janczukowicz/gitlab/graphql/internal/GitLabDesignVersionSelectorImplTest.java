package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignAtVersionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionDesignAtVersionFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionDesignsAtVersionFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignVersionEvent;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDesignVersionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"author\":{\"active\": true}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"designAtVersion\":{\"event\": \"NONE\"}" + ","
            + "\"designs\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"designsAtVersion\":{\"nodes\": [{\"event\": \"NONE\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"sha\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDesignVersionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.createdAt());
        values.add(selector.designAtVersion(
                GitLabDesignVersionDesignAtVersionFilterBuilder.builder()
                        .designId("x")
                        .filename("x")
                        .id("x")
                        .build(),
                GitLabDesignAtVersionSelector::event));
        values.add(selector.designs(Paging.first(1), GitLabDesignSelector::description));
        values.add(selector.designsAtVersion(
                Paging.first(1),
                GitLabDesignVersionDesignsAtVersionFilterBuilder.builder()
                        .filenames(List.of("x"))
                        .ids(List.of("x"))
                        .build(),
                GitLabDesignAtVersionSelector::event));
        values.add(selector.id());
        values.add(selector.sha());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabDesignVersionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.designAtVersion(GitLabDesignAtVersionSelector::event));
        values.add(selector.designsAtVersion(Paging.first(1), GitLabDesignAtVersionSelector::event));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDesignVersionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDesignVersionSelectorImpl::new, GitLabDesignVersionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabDesignVersionEvent.NONE,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(GitLabDesignVersionEvent.NONE), false, null),
                        "x",
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDesignVersionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDesignVersionSelectorImpl::new,
                GitLabDesignVersionSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabDesignVersionEvent.NONE,
                        new Connection<>(List.of(GitLabDesignVersionEvent.NONE), false, null));
    }
}
