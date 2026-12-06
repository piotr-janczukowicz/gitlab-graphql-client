package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastScanMethodType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteProfileAuthSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteProfilePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteProfileValidationStatusEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastTargetTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDastSiteProfileSelectorImplTest {

    private static final String RESPONSE = "{" + "\"auth\":{\"enabled\": true}" + "," + "\"editPath\":\"x\"" + ","
            + "\"excludedUrls\":[\"x\"]" + "," + "\"id\":\"x\"" + "," + "\"normalizedTargetUrl\":\"x\"" + ","
            + "\"optionalVariables\":[\"text\"]" + "," + "\"profileName\":\"x\"" + ","
            + "\"referencedInSecurityPolicies\":[\"x\"]" + "," + "\"requestHeaders\":\"x\"" + ","
            + "\"scanFilePath\":\"x\"" + "," + "\"scanMethod\":\"WEBSITE\"" + "," + "\"targetType\":\"WEBSITE\"" + ","
            + "\"targetUrl\":\"x\"" + "," + "\"userPermissions\":{\"createOnDemandDastScan\": true}" + ","
            + "\"validationStartedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"validationStatus\":\"NONE\"" + "}";

    private static List<Object> readWithArguments(final GitLabDastSiteProfileSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.auth(GitLabDastSiteProfileAuthSelector::enabled));
        values.add(selector.editPath());
        values.add(selector.excludedUrls());
        values.add(selector.id());
        values.add(selector.normalizedTargetUrl());
        values.add(selector.optionalVariables());
        values.add(selector.profileName());
        values.add(selector.referencedInSecurityPolicies());
        values.add(selector.requestHeaders());
        values.add(selector.scanFilePath());
        values.add(selector.scanMethod());
        values.add(selector.targetType());
        values.add(selector.targetUrl());
        values.add(selector.userPermissions(GitLabDastSiteProfilePermissionsSelector::createOnDemandDastScan));
        values.add(selector.validationStartedAt());
        values.add(selector.validationStatus());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDastSiteProfileSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDastSiteProfileSelectorImpl::new,
                GitLabDastSiteProfileSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        "x",
                        List.of("x"),
                        "x",
                        "x",
                        List.of(GitLabJson.of("text")),
                        "x",
                        List.of("x"),
                        "x",
                        "x",
                        GitLabDastScanMethodType.WEBSITE,
                        GitLabDastTargetTypeEnum.WEBSITE,
                        "x",
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabDastSiteProfileValidationStatusEnum.NONE);
    }
}
