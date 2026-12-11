package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisoryIdentifierSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisorySource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAffectedPackageSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPackageMetadataAdvisorySelectorImplTest {

    private static final String RESPONSE = "{" + "\"advisoryXid\":\"x\"" + ","
            + "\"affectedPackages\":[{\"affectedRange\": \"x\"}]" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"cve\":\"x\"" + "," + "\"cvssV2\":\"x\"" + "," + "\"cvssV3\":\"x\"" + "," + "\"cvssV4\":\"x\"" + ","
            + "\"description\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"identifiers\":[{\"name\": \"x\"}]" + ","
            + "\"publishedDate\":\"2024-05-01\"" + "," + "\"sourceXid\":\"GLAD\"" + "," + "\"title\":\"x\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"urls\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabPackageMetadataAdvisorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.advisoryXid());
        values.add(selector.affectedPackages(GitLabPackageMetadataAffectedPackageSelector::affectedRange));
        values.add(selector.createdAt());
        values.add(selector.cve());
        values.add(selector.cvssV2());
        values.add(selector.cvssV3());
        values.add(selector.cvssV4());
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.identifiers(GitLabPackageMetadataAdvisoryIdentifierSelector::name));
        values.add(selector.publishedDate());
        values.add(selector.sourceXid());
        values.add(selector.title());
        values.add(selector.updatedAt());
        values.add(selector.urls());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPackageMetadataAdvisorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPackageMetadataAdvisorySelectorImpl::new,
                GitLabPackageMetadataAdvisorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        List.of("x"),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        List.of("x"),
                        LocalDate.of(2024, 5, 1),
                        GitLabPackageMetadataAdvisorySource.GLAD,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        List.of("x"));
    }
}
