package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIncidentManagementOncallRotationSelector;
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
class GitLabIncidentManagementOncallScheduleSelectorImplTest {

    private static final String RESPONSE = "{" + "\"description\":\"x\"" + "," + "\"iid\":\"x\"" + ","
            + "\"name\":\"x\"" + "," + "\"oncallUsers\":[{\"active\": true}]" + ","
            + "\"rotation\":{\"endsAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"rotations\":{\"nodes\": [{\"endsAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"timezone\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabIncidentManagementOncallScheduleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.iid());
        values.add(selector.name());
        values.add(selector.oncallUsers(GitLabUserCoreSelector::active));
        values.add(selector.rotation("x", GitLabIncidentManagementOncallRotationSelector::endsAt));
        values.add(selector.rotations(Paging.first(1), GitLabIncidentManagementOncallRotationSelector::endsAt));
        values.add(selector.timezone());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabIncidentManagementOncallScheduleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabIncidentManagementOncallScheduleSelectorImpl::new,
                GitLabIncidentManagementOncallScheduleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        List.of(true),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null),
                        "x");
    }
}
