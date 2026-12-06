package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDesignSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEventAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPushEventPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEventSelectorImplTest {

    private static final String RESPONSE = "{" + "\"action\":\"CREATED\"" + "," + "\"author\":{\"active\": true}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"pushEventPayload\":{\"action\": \"x\"}"
            + "," + "\"target\":{\"__typename\": \"Design\", \"description\": \"x\"}" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.action());
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.pushEventPayload(GitLabPushEventPayloadSelector::action));
        values.add(selector.target(child -> child.on(GitLabDesignSelector.class, GitLabDesignSelector::description)));
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabEventSelectorImpl::new, GitLabEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabEventAction.CREATED,
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        1.5,
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
